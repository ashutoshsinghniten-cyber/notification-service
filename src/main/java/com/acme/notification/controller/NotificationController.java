package com.acme.notification.controller;

import com.acme.notification.dto.CustomerHistoryResponse;
import com.acme.notification.dto.NotificationResponse;
import com.acme.notification.dto.SendNotificationRequest;
import com.acme.notification.service.NotificationService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private static final Logger log = LoggerFactory.getLogger(NotificationController.class);

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping("/send")
    @ResponseStatus(HttpStatus.CREATED)
    public NotificationResponse send(@Valid @RequestBody SendNotificationRequest request) {
        log.info("POST /api/v1/notifications/send");
        return service.send(request);
    }

    @GetMapping("/{id}")
    public NotificationResponse getById(@PathVariable Long id) {
        log.info("GET /api/v1/notifications/{}", id);
        return service.getById(id);
    }

    @GetMapping
    public List<NotificationResponse> getAll() {
        log.info("GET /api/v1/notifications");
        return service.getAll();
    }

    @GetMapping("/customer/{customerId}")
    public CustomerHistoryResponse getCustomerHistory(@PathVariable Long customerId) {
        log.info("GET /api/v1/notifications/customer/{}", customerId);
        return service.getCustomerHistory(customerId);
    }
}
