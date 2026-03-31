package com.swiggy.deliveryTracker.service;

import com.swiggy.deliveryTracker.model.Order;
import com.swiggy.deliveryTracker.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public Order createOrder(Order order) {
        order.setStatus("CREATED");
        return repository.save(order);
    }

    public Order updateOrder(Long id, Order order) {
        Order updatedOrder = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        updatedOrder.setItemName(order.getItemName());
        updatedOrder.setQuantity(order.getQuantity());
        updatedOrder.setStatus("UPDATED");
        return repository.save(updatedOrder);
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    public Order getOrderById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
}
