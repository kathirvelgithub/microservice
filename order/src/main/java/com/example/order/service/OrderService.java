package com.example.order.service;

import com.example.order.model.Order;
import com.example.order.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<Order> findAll() {
        return repository.findAll();
    }

    public Optional<Order> findById(Long id) {
        return repository.findById(id);
    }

    public Order create(Order order) {
        order.setId(null);
        return repository.save(order);
    }

    public Optional<Order> update(Long id, Order incoming) {
        return repository.findById(id).map(existing -> {
            existing.setCustomerId(incoming.getCustomerId());
            existing.setTotal(incoming.getTotal());
            existing.setStatus(incoming.getStatus());
            return repository.save(existing);
        });
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
