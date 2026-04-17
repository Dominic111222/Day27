package com.example.demo.services;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Order;
import com.example.demo.entity.OrderLine;
import com.example.demo.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    OrderRepository repo;

    public Optional<Order> getOrderById(Long id) {
        return repo.findById(id);
    }

    public Iterable<Order> getOrder() {
        return repo.findAll();
    }

    public Long addOrder(Order order) {

        if (order.getOrderLines() == null || order.getOrderLines().isEmpty())
            throw new RuntimeException("No items");

        if (order.getAddress() == null || order.getAddress().isEmpty())
            throw new RuntimeException("Invalid address");

        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(Order.Status.CREATED);

        for (OrderLine line : order.getOrderLines()) {

            if (line.getItem() == null || line.getItem().isEmpty())
                throw new RuntimeException("Missing item");

            if (line.getPrice() < 0)
                throw new RuntimeException("Invalid price");

            if (line.getQuantity() < 1)
                throw new RuntimeException("Invalid quantity");

            line.setOrder(order);
        }

        repo.save(order);
        return order.getId();
    }
}