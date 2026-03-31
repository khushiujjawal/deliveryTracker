package com.swiggy.deliveryTracker.repository;

import com.swiggy.deliveryTracker.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}