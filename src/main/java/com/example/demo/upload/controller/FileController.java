package com.example.demo.upload.controller;

import com.example.demo.upload.dto.FileResponse;
import com.example.demo.upload.service.FileService;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestController("fileUploadController")
@RequestMapping("/api/multipart/files")
public class FileController {

    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }


    // 1. Upload single file
    @PostMapping("/upload")
    public ResponseEntity<FileResponse> uploadFile(
        @RequestParam("file") MultipartFile file) {

        FileResponse response = fileService.uploadFile(file);

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
    }


    // 2. Upload multiple files
    @PostMapping("/upload/multiple")
    public ResponseEntity<List<FileResponse>> uploadMultipleFiles(
        @RequestParam(value = "files", required = false)
        MultipartFile[] files,
        @RequestParam(value = "files[]", required = false)
        MultipartFile[] bracketedFiles) {

        List<MultipartFile> selectedFiles = new ArrayList<>();
        if (files != null) {
            Collections.addAll(selectedFiles, files);
        }
        if (bracketedFiles != null) {
            Collections.addAll(selectedFiles, bracketedFiles);
        }

        List<FileResponse> responses =
            fileService.uploadMultipleFiles(
                selectedFiles.toArray(MultipartFile[]::new)
            );

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(responses);
    }


    // 3. Download file
    @GetMapping("/{fileName}")
    public ResponseEntity<Resource> downloadFile(
        @PathVariable String fileName) {

        Resource resource = fileService.downloadFile(fileName);

        return ResponseEntity.ok()
            .contentType(MediaType.APPLICATION_OCTET_STREAM)
            .header(
                HttpHeaders.CONTENT_DISPOSITION,
                ContentDisposition.attachment()
                    .filename(fileName)
                    .build()
                    .toString()
            )
            .body(resource);
    }


    // 4. Get file information
    @GetMapping("/{fileName}/info")
    public ResponseEntity<FileResponse> getFileInfo(
        @PathVariable String fileName) {

        return ResponseEntity.ok(
            fileService.getFileInfo(fileName)
        );
    }


    // 5. Get all files
    @GetMapping
    public ResponseEntity<List<FileResponse>> getAllFiles() {

        return ResponseEntity.ok(
            fileService.getAllFiles()
        );
    }


    // 6. Delete file
    @DeleteMapping("/{fileName}")
    public ResponseEntity<String> deleteFile(
        @PathVariable String fileName) {

        fileService.deleteFile(fileName);

        return ResponseEntity.ok(
            "File deleted successfully"
        );
    }
}
