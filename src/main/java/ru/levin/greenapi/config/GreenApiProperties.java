package ru.levin.greenapi.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "green-api")
public record GreenApiProperties(String url) {
}
