package com.sales.tracker.repositories;

import com.sales.tracker.entities.Customer;
import com.sales.tracker.entities.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemRepo extends JpaRepository<OrderItem, Long> {
}
