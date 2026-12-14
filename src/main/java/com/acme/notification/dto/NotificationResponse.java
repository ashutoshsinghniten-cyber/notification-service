package com.acme.notification.dto;

import java.time.Instant;

public record NotificationResponse(
        Long id,
        Long customerId,
        String recipientEmail,
        String channel,
        String subject,
        String status,
        Instant createdAt
) {
}
