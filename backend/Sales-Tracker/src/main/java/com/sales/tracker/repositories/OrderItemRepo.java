package com.sales.tracker.repositories;

import com.sales.tracker.entities.Customer;
import com.sales.tracker.entities.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepo extends JpaRepository<OrderItem, Long> {
    //sales by items
    @Query(value = """
        SELECT DATE_FORMAT(o.order_date, '%Y-%m') AS month_label, /* format the date when selecting*/
               COALESCE(SUM(oi.quantity * oi.unit_price), 0) AS total_amount /* calculated sales */
        FROM orders o
        JOIN order_items oi ON oi.order_id = o.id
        GROUP BY DATE_FORMAT(o.order_date, '%Y-%m')
        ORDER BY month_label
        """, nativeQuery = true)
    List<Object[]> salesByMonthRaw(); // return each row [month_label, total_amount] and map it in the service

    //Sales by product (all-time totals)
    @Query(value = """
        SELECT p.name AS product_name,
               COALESCE(SUM(oi.quantity * oi.unit_price), 0) AS total_amount
        FROM order_items oi
        JOIN products p ON p.id = oi.product_id
        GROUP BY p.name
        ORDER BY total_amount DESC
        """, nativeQuery = true)
    List<Object[]> salesByProductRaw();

    //Sales by customer (all-time-totals)
    @Query(value = """
        SELECT c.name AS customer_name,
               COALESCE(SUM(oi.quantity * oi.unit_price), 0) AS total_amount
        FROM orders o
        JOIN customers c ON c.id = o.customer_id
        JOIN order_items oi ON oi.order_id = o.id
        GROUP BY c.name
        ORDER BY total_amount DESC
        """, nativeQuery = true)
    List<Object[]> salesByCustomerRaw();
}
