package com.sales.tracker.repositories;

import com.sales.tracker.entities.Order;
import com.sales.tracker.enumerated.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepo extends JpaRepository<Order, Long> {
    //Note: the naming scheme must be the same as Order.java since JPA method names MUST match the entity fields
    long countByOrderStatus(OrderStatus orderStatus); //used for open order KPI
}
