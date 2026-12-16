package com.acme.notification.service;

import com.acme.notification.client.CustomerClient;
import com.acme.notification.client.CustomerDto;
import com.acme.notification.domain.Notification;
import com.acme.notification.dto.CustomerHistoryResponse;
import com.acme.notification.dto.NotificationResponse;
import com.acme.notification.dto.SendNotificationRequest;
import com.acme.notification.exception.ResourceNotFoundException;
import com.acme.notification.repository.NotificationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    private final NotificationRepository repository;
    private final CustomerClient customerClient;

    public NotificationService(NotificationRepository repository, CustomerClient customerClient) {
        this.repository = repository;
        this.customerClient = customerClient;
    }

    @Transactional
    public NotificationResponse send(SendNotificationRequest request) {
        log.info("Dispatching notification to {} (customerId={})", request.email(), request.customerId());

        Notification notification = new Notification();
        notification.setCustomerId(request.customerId());
        notification.setRecipientEmail(request.email());
        notification.setChannel("EMAIL");
        notification.setSubject(request.subject());
        notification.setBody(request.body());
        notification.setStatus("SENT");

        Notification saved = repository.save(notification);
        log.info("Notification id={} recorded for customerId={}", saved.getId(), request.customerId());
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public NotificationResponse getById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<NotificationResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    /**
     * Returns a customer's notification history enriched with their current email,
     * fetched live from customer-service (API v1 contract).
     */
    @Transactional(readOnly = true)
    public CustomerHistoryResponse getCustomerHistory(Long customerId) {
        log.info("Building notification history for customerId={}", customerId);
        CustomerDto customer = customerClient.getCustomerContact(customerId);
        List<NotificationResponse> history = repository.findByCustomerIdOrderByCreatedAtDesc(customerId)
                .stream().map(this::toResponse).toList();
        return new CustomerHistoryResponse(customerId, customer.getEmail(), history.size(), history);
    }

    private NotificationResponse toResponse(Notification n) {
        return new NotificationResponse(
                n.getId(),
                n.getCustomerId(),
                n.getRecipientEmail(),
                n.getChannel(),
                n.getSubject(),
                n.getStatus(),
                n.getCreatedAt()
        );
    }
}
