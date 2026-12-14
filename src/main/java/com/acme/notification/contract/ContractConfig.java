package com.acme.notification.contract;

import com.acme.notification.contract.ProviderContract.Expectation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * Everything notification-service relies on from other services. Keep in step with CustomerClient,
 * which reads id and email from the contact endpoint. Health key: customerServiceContract.
 */
@Configuration
public class ContractConfig {

    public static final String CUSTOMER_CONTACT = "GET /api/v1/customers/{id}/contact";

    @Bean
    public ProviderContract customerServiceContract(RestTemplate restTemplate,
                                                    @Value("${clients.customer-service.base-url}") String baseUrl) {
        return new ProviderContract("customer-service", baseUrl, restTemplate, Map.of(
                CUSTOMER_CONTACT, Expectation.reads("id", "email")));
    }
}
