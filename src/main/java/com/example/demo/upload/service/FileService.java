package com.example.demo.upload.service;

import com.example.demo.upload.config.FileStorageConfig;
import com.example.demo.upload.dto.FileResponse;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Stream;

@Service("fileUploadService")
public class FileService {

    private final Path uploadPath;

    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024;

    private static final Set<String> ALLOWED_EXTENSIONS =
        Set.of("pdf", "jpg", "jpeg", "png", "txt");

    public FileService(FileStorageConfig config) {

        this.uploadPath = config.getUploadPath();

        try {
            Files.createDirectories(uploadPath);
        } catch (IOException ex) {
            throw new RuntimeException(
                "Could not create upload directory", ex
            );
        }
    }

    // 1. Upload single file
    public FileResponse uploadFile(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }

        if (file.getSize() > MAX_FILE_SIZE) {
            throw new IllegalArgumentException(
                "File size must not exceed 10 MB"
            );
        }

        String originalName = file.getOriginalFilename();

        if (originalName == null || originalName.isBlank()) {
            throw new IllegalArgumentException(
                "Invalid file name"
            );
        }

        // Extract extension
        String extension = getExtension(originalName);

        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            throw new IllegalArgumentException(
                "File type not allowed"
            );
        }

        // Generate unique file name
        String storedFileName =
            UUID.randomUUID() + "." + extension;

        try {

            Path destination = uploadPath
                .resolve(storedFileName)
                .normalize();

            // Prevent path traversal
            if (!destination.startsWith(uploadPath)) {
                throw new IllegalArgumentException(
                    "Invalid file path"
                );
            }

            Files.copy(
                file.getInputStream(),
                destination,
                StandardCopyOption.REPLACE_EXISTING
            );

            return new FileResponse(
                storedFileName,
                file.getContentType(),
                Files.size(destination),
                "/api/multipart/files/" + storedFileName
            );

        } catch (IOException ex) {
            throw new RuntimeException(
                "File upload failed", ex
            );
        }
    }


    // 2. Upload multiple files
    public List<FileResponse> uploadMultipleFiles(
        MultipartFile[] files) {

        if (files == null || files.length == 0) {
            throw new IllegalArgumentException(
                "Please select at least one file"
            );
        }

        List<FileResponse> responses = new ArrayList<>();

        for (MultipartFile file : files) {
            responses.add(uploadFile(file));
        }

        return responses;
    }


    // 3. Download file
    public Resource downloadFile(String fileName) {

        Path filePath = resolveFile(fileName);

        try {

            Resource resource = new UrlResource(
                filePath.toUri()
            );

            if (resource.exists() && resource.isReadable()) {
                return resource;
            }

            throw new RuntimeException("File not found");

        } catch (IOException ex) {
            throw new RuntimeException(
                "Could not read file", ex
            );
        }
    }


    // 4. Get file information
    public FileResponse getFileInfo(String fileName) {

        Path filePath = resolveFile(fileName);

        try {

            if (!Files.isRegularFile(filePath)) {
                throw new RuntimeException("File not found");
            }

            return new FileResponse(
                fileName,
                Files.probeContentType(filePath),
                Files.size(filePath),
                "/api/multipart/files/" + fileName
            );

        } catch (IOException ex) {
            throw new RuntimeException(
                "Could not retrieve file information", ex
            );
        }
    }


    // 5. Get all uploaded files
    public List<FileResponse> getAllFiles() {

        try (Stream<Path> paths = Files.list(uploadPath)) {

            return paths
                .filter(Files::isRegularFile)
                .map(path -> {
                    try {
                        String name = path.getFileName().toString();

                        return new FileResponse(
                            name,
                            Files.probeContentType(path),
                            Files.size(path),
                            "/api/multipart/files/" + name
                        );

                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                })
                .toList();

        } catch (IOException ex) {
            throw new RuntimeException(
                "Could not list files", ex
            );
        }
    }


    // 6. Delete file
    public void deleteFile(String fileName) {

        Path filePath = resolveFile(fileName);

        try {

            boolean deleted = Files.deleteIfExists(filePath);

            if (!deleted) {
                throw new RuntimeException("File not found");
            }

        } catch (IOException ex) {
            throw new RuntimeException(
                "Could not delete file", ex
            );
        }
    }


    // Extract extension
    private String getExtension(String fileName) {

        int index = fileName.lastIndexOf('.');

        if (index < 0 || index == fileName.length() - 1) {
            throw new IllegalArgumentException(
                "File extension is missing"
            );
        }

        return fileName.substring(index + 1)
            .toLowerCase(Locale.ROOT);
    }


    // Resolve and validate path
    private Path resolveFile(String fileName) {

        if (fileName == null ||
            fileName.isBlank() ||
            !fileName.matches(
                "^[a-fA-F0-9-]{36}\\.[a-zA-Z0-9]{1,10}$"
            )) {

            throw new IllegalArgumentException(
                "Invalid file name"
            );
        }

        Path filePath = uploadPath
            .resolve(fileName)
            .normalize();

        if (!filePath.startsWith(uploadPath)) {
            throw new IllegalArgumentException(
                "Invalid file path"
            );
        }

        return filePath;
    }
}
