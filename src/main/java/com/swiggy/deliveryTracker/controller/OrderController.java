package com.swiggy.deliveryTracker.controller;

import com.swiggy.deliveryTracker.model.Order;
import com.swiggy.deliveryTracker.service.OrderService;

import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        log.info("Order Creation In Progress");
        return service.createOrder(order);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return service.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        return service.getOrderById(id);
    }

    @PutMapping("/{id}")
    public Order updatOrder(@PathVariable Long id, @RequestBody Order order) {
        log.info("Order Updation In Progress");
        return service.updateOrder(id, order);
    }
}