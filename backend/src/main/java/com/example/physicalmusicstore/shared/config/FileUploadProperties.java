package com.example.physicalmusicstore.shared.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "file.upload")
public record FileUploadProperties (
    String root,
    String productImage
) {}
