package com.example.customer.service;

import com.example.customer.model.Customer;
import com.example.customer.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public List<Customer> findAll() {
        return repository.findAll();
    }

    public Optional<Customer> findById(Long id) {
        return repository.findById(id);
    }

    public Customer create(Customer customer) {
        // ensure id is null so JPA will create
        customer.setId(null);
        return repository.save(customer);
    }

    public Optional<Customer> update(Long id, Customer incoming) {
        return repository.findById(id).map(existing -> {
            existing.setName(incoming.getName());
            existing.setEmail(incoming.getEmail());
            return repository.save(existing);
        });
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
