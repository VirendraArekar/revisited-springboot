package com.example.demo.validation.service;

import com.example.demo.validation.dto.UserRequest;
import com.example.demo.validation.model.Address;
import com.example.demo.validation.model.User;
import com.example.demo.validation.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service("validationUserService")
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
        UserRepository userRepository,
        PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User createUser(UserRequest request) {
        User user = new User(
            request.getName(),
            request.getEmail(),
            request.getAge(),
            request.getMobile(),
            passwordEncoder.encode(request.getPassword()),
            new Address(
                request.getAddress().getCity(),
                request.getAddress().getState(),
                request.getAddress().getPincode()
            )
        );

        return userRepository.save(user);
    }
}
