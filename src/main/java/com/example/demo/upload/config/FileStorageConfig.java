package com.example.demo.upload.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class FileStorageConfig {

    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    public Path getUploadPath() {
        return Paths.get(uploadDir)
            .toAbsolutePath()
            .normalize();
    }
}
