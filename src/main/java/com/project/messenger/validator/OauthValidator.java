package com.project.messenger.validator;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class OauthValidator {

    @Value("${CLIENT_ID}")
    private String clientId;

    @Value("${CLIENT_SECRET}")
    private String clientSecret;

    @PostConstruct
    public void validate() {
        if (clientId == null || clientId.isEmpty()) {
            throw new IllegalStateException("CLIENT_ID не настроен");
        }
        if (clientSecret == null || clientSecret.isEmpty()) {
            throw new IllegalStateException("CLIENT_SECRET не настроен");
        }
    }
}
