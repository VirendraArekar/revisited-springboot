package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import com.example.demo.validation.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.demo.idempotency.repository.PaymentRepository;
import com.example.demo.security.dto.AuthResponse;
import com.example.demo.upload.dto.FileResponse;
import com.example.demo.upload.service.FileService;
import tools.jackson.databind.ObjectMapper;

import java.util.Set;
import java.util.stream.Collectors;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class DemoApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private FileService fileService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void contextLoads() {
    }

    @Test
    void paymentRequestIsProcessedOnlyOnceForAnIdempotencyKey()
            throws Exception {
        long paymentsBefore = paymentRepository.count();
        String request = """
                {
                  "userId": 1,
                  "amount": 25.50,
                  "currency": "USD"
                }
                """;

        MvcResult firstResponse = mockMvc.perform(post("/api/idempotency/payments")
                        .header("Idempotency-Key", "payment-test-key")
                        .contentType(APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status", is("SUCCESS")))
                .andReturn();

        MvcResult retryResponse = mockMvc.perform(post("/api/idempotency/payments")
                        .header("Idempotency-Key", "payment-test-key")
                        .contentType(APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isCreated())
                .andReturn();

        assertEquals(
                firstResponse.getResponse().getContentAsString(),
                retryResponse.getResponse().getContentAsString()
        );
        assertEquals(paymentsBefore + 1, paymentRepository.count());

        mockMvc.perform(post("/api/idempotency/payments")
                        .header("Idempotency-Key", "payment-test-key")
                        .contentType(APPLICATION_JSON)
                        .content(request.replace("25.50", "30.00")))
                .andExpect(status().isConflict());
        assertEquals(paymentsBefore + 1, paymentRepository.count());
    }

    @Test
    void openApiDefinitionLoads() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.openapi").exists())
                .andExpect(jsonPath("$.paths").exists());
    }

    @Test
    void securityRegistrationIssuesJwtAndProtectsOnlySecurityEndpoints()
            throws Exception {
        String registerRequest = """
                {
                  "email": "security-test@example.com",
                  "password": "test-password-123"
                }
                """;

        MvcResult registration = mockMvc.perform(
                        post("/api/security/auth/register")
                                .contentType(APPLICATION_JSON)
                                .content(registerRequest))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.tokenType", is("Bearer")))
                .andReturn();

        AuthResponse authResponse = objectMapper.readValue(
                registration.getResponse().getContentAsString(),
                AuthResponse.class
        );
        String token = authResponse.getAccessToken();

        mockMvc.perform(get("/api/security/user/profile")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email", is("security-test@example.com")));

        mockMvc.perform(get("/api/security/admin/dashboard")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());

        mockMvc.perform(get("/api/security/user/profile"))
                .andExpect(status().isUnauthorized());

        mockMvc.perform(get("/api/scope/applicationScope/count"))
                .andExpect(status().isOk());
    }

    @Test
    void rateLimiterRejectsRequestsOverTheLimitOnlyOnItsRoutes()
            throws Exception {
        for (int attempt = 0; attempt < 5; attempt++) {
            mockMvc.perform(get("/api/rate-limiter/products")
                            .with(request -> {
                                request.setRemoteAddr("198.51.100.27");
                                return request;
                            }))
                    .andExpect(status().isOk())
                    .andExpect(header().exists("X-Rate-Limit-Remaining"));
        }

        mockMvc.perform(get("/api/rate-limiter/products")
                        .with(request -> {
                            request.setRemoteAddr("198.51.100.27");
                            return request;
                        }))
                .andExpect(status().isTooManyRequests())
                .andExpect(header().exists("Retry-After"));

        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(header().doesNotExist("X-Rate-Limit-Remaining"));
    }

    @Test
    void addProductPersistsInTheSessionCart() throws Exception {
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(post("/api/scope/sessionScope/add")
                        .param("product", "Book")
                        .session(session))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]", is("Book")));

        mockMvc.perform(get("/api/scope/sessionScope").session(session))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]", is("Book")));
    }

    @Test
    void createUserPersistsUserAndAddress() throws Exception {
        long usersBefore = userRepository.count();
        String request = """
                {
                  "name": "Test User",
                  "email": "test@example.com",
                  "age": 25,
                  "password": "not-returned",
                  "mobile": "9876543210",
                  "address": {
                    "city": "Mumbai",
                    "state": "Maharashtra",
                    "pincode": "400001"
                  }
                }
                """;

        mockMvc.perform(post("/api/validation/users")
                        .contentType(APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.address.city", is("Mumbai")))
                .andExpect(jsonPath("$.passwordHash").doesNotExist());

        assertEquals(usersBefore + 1, userRepository.count());
        var savedUser = userRepository.findByEmail("test@example.com")
                .orElseThrow();
        assertEquals("Mumbai", savedUser.getAddress().getCity());
        org.junit.jupiter.api.Assertions.assertTrue(
                passwordEncoder.matches(
                        "not-returned",
                        savedUser.getPasswordHash()
                )
        );
    }

    @Test
    void groupValidationRequiresCreateFieldsOnlyOnCreate() throws Exception {
        String createRequest = """
                {
                  "name": "Test User",
                  "mobile": "9876543210"
                }
                """;

        mockMvc.perform(post("/api/group-validation/users")
                        .contentType(APPLICATION_JSON)
                        .content(createRequest))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.email").exists())
                .andExpect(jsonPath("$.password").exists());
    }

    @Test
    void groupValidationAllowsCreateOnlyFieldsToBeOmittedOnUpdate()
            throws Exception {
        String updateRequest = """
                {
                  "name": "Updated User",
                  "mobile": "9876543210",
                  "age": 25
                }
                """;

        mockMvc.perform(put("/api/group-validation/users/1")
                                .contentType(APPLICATION_JSON)
                                .content(updateRequest))
                .andExpect(status().isOk());
    }

    @Test
    void uploadMultipleFilesAcceptsRepeatedAndBracketedFileFields()
            throws Exception {
        Set<String> existingFileNames = fileService.getAllFiles().stream()
                .map(FileResponse::getFileName)
                .collect(Collectors.toSet());

        try {
            mockMvc.perform(multipart("/api/multipart/files/upload/multiple")
                            .file(new MockMultipartFile(
                                    "files", "one.txt", "text/plain",
                                    "first".getBytes()))
                            .file(new MockMultipartFile(
                                    "files", "two.txt", "text/plain",
                                    "second".getBytes()))
                            .file(new MockMultipartFile(
                                    "files[]", "three.txt", "text/plain",
                                    "third".getBytes())))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$", hasSize(3)));
        } finally {
            fileService.getAllFiles().stream()
                    .map(FileResponse::getFileName)
                    .filter(fileName -> !existingFileNames.contains(fileName))
                    .forEach(fileService::deleteFile);
        }
    }

}
