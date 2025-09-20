package com.example.banking.service;

import com.example.banking.model.Customer;
import com.example.banking.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public Customer addCustomer(Customer customer) {
        return repository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer getCustomer(Long id) {
        Customer c = repository.findById(id);
        if (c == null) throw new RuntimeException("Customer not found");
        return c;
    }
}
