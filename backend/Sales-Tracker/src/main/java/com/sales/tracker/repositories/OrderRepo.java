package com.sales.tracker.repositories;

import com.sales.tracker.entities.Customer;
import com.sales.tracker.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepo extends JpaRepository<Order, Long> {
}
