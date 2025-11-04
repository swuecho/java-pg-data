package com.example.datastore.service;

import com.example.datastore.entity.Customer;
import com.example.datastore.repository.CustomerRepository;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional
    public Customer createCustomer(String firstName, String lastName, String email, Map<String, Object> address) {
        return customerRepository
            .findByEmail(email)
            .orElseGet(() -> customerRepository.save(new Customer(firstName, lastName, email, address)));
    }

    @Transactional
    public void deleteAllCustomers() {
        customerRepository.deleteAll();
    }

    @Transactional(readOnly = true)
    public Optional<Customer> findByEmail(String email) {
        return customerRepository.findByEmail(email);
    }
}
