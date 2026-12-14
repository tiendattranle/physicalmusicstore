package com.example.physicalmusicstore.shared.service;

import java.nio.file.Paths;

import com.example.physicalmusicstore.shared.config.FileUploadProperties;

public class FileUploadService {
    
    private final FileUploadProperties properties;

    public FileUploadService(FileUploadProperties properties) {
        this.properties = properties;
    }

    public String save(String fileName) {
        return Paths.get(
            properties.root(),
            properties.productImage(),
            fileName
        ).toString();
    }
}
