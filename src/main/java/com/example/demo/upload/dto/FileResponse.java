package com.example.demo.upload.dto;

public class FileResponse {

    private String fileName;
    private String fileType;
    private long fileSize;
    private String downloadUrl;

    public FileResponse(
        String fileName,
        String fileType,
        long fileSize,
        String downloadUrl) {

        this.fileName = fileName;
        this.fileType = fileType;
        this.fileSize = fileSize;
        this.downloadUrl = downloadUrl;
    }

    public String getFileName() {
        return fileName;
    }

    public String getFileType() {
        return fileType;
    }

    public long getFileSize() {
        return fileSize;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }
}
