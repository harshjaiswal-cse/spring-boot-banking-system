package com.example.banking.repository;

import com.example.banking.model.Customer;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class CustomerRepository {
    private final Map<Long, Customer> customerMap = new HashMap<>();
    private long currentId = 1;

    public Customer save(Customer customer) {
        if (customer.getId() == null) customer.setId(currentId++);
        customerMap.put(customer.getId(), customer);
        return customer;
    }

    public Customer findById(Long id) {
        return customerMap.get(id);
    }

    public List<Customer> findAll() {
        return new ArrayList<>(customerMap.values());
    }
}
