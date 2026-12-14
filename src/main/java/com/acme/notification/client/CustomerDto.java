package com.acme.notification.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Local view of the customer-service contact contract (API v1).
 * Field names must match the JSON returned by customer-service.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CustomerDto {

    private Long id;
    private String fullName;
    private String email;
    private String phone;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
