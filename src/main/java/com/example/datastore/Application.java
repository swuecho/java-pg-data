package com.example.datastore;

import java.util.Map;

import com.example.datastore.config.PersistenceConfig;
import com.example.datastore.entity.Customer;
import com.example.datastore.service.CustomerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
public class Application {

    private static final Logger LOGGER = LoggerFactory.getLogger(Application.class);

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(PersistenceConfig.class);
        try {
            CustomerService customerService = context.getBean(CustomerService.class);

            customerService.deleteAllCustomers();
            LOGGER.info("Cleared existing customer records.");

            Map<String, Object> address = Map.of(
                "street", "12 Analytical Engine Way",
                "city", "London",
                "postalCode", "NW1 5DB",
                "country", "UK"
            );

            Customer saved = customerService.createCustomer("Ada", "Lovelace", "ada.lovelace@example.com", address);
            LOGGER.info("Stored customer: {}", saved);

            customerService
                .findByEmail("ada.lovelace@example.com")
                .ifPresent(customer -> LOGGER.info("Lookup result: {}", customer));
        } finally {
            context.close();
        }
    }
}
