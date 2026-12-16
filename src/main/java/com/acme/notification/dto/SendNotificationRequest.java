package com.acme.notification.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Inbound payload from order-service.
 * The caller must provide a valid 'email' (API v1 contract).
 */
public record SendNotificationRequest(
        @NotNull Long customerId,
        @NotBlank @Email String email,
        @NotBlank String subject,
        String body
) {
}
