package com.acme.notification.dto;

import java.util.List;

public record CustomerHistoryResponse(
        Long customerId,
        String currentEmail,
        int totalNotifications,
        List<NotificationResponse> notifications
        String user_name
) {
}
