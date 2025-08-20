package com.sales.tracker.services;

import com.sales.tracker.dto.CustomerTotalDTO;
import com.sales.tracker.dto.MonthTotalDTO;
import com.sales.tracker.dto.ProductTotalDTO;
import com.sales.tracker.enumerated.OrderStatus;
import com.sales.tracker.repositories.OrderItemRepo;
import com.sales.tracker.repositories.OrderRepo;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 *  This class holds the business logic for metrics (between controller and repo)
 *
 *
 */

@Service
public class MetricsService {
    // data access piece
    private final OrderItemRepo orderItemRepo;
    private final OrderRepo orderRepo;

    public MetricsService(OrderItemRepo orderItemRepo, OrderRepo orderRepo) {
        this.orderItemRepo = orderItemRepo;
        this.orderRepo = orderRepo;
    }

    //the main method that the controller will call to get sales by month
    public List<MonthTotalDTO> getSalesByMonth() {
        var rows = orderItemRepo.salesByMonthRaw(); // each row :[String month, BigDecimal/Number total] r[0] == month label from DATE_FORMAT in the repo

        List<MonthTotalDTO> out = new ArrayList<>(rows.size()); //output list object returned that was the same size as prev
        for (Object[] r : rows) { //go thru each database row in rows (from the orderItemRepo)
            String month =  String.valueOf(r[0]); // cast first column to a String (first column is month from the query)
            BigDecimal total =  toBigDecimal(r[1]); //convert second column(r[1]) into a BigDecimal (r[1] was the total sum of the order_items [SEE OrderItemRepo for the query]
            out.add(new MonthTotalDTO(month, total)); //Wrap this info inside the DTO that matches the JSON the frontend wants.
        }
        return out; //returns a typed list: "[{ "month": "2025-08", "total": 12345.67 }, ...]"
    }

    //Sales by product, return a new producttotaldto
    public List<ProductTotalDTO> getSalesByProduct() {
        var rows = orderItemRepo.salesByProductRaw();
        var out = new ArrayList<ProductTotalDTO>(rows.size());
        for (Object[] r : rows) {
            String product = String.valueOf(r[0]);
            BigDecimal total = toBigDecimal(r[1]);
            out.add(new ProductTotalDTO(product, total));
        }
        return out;
    }
    // Sales by customers
    public List<CustomerTotalDTO> getTopCustomers(int limit) {
        var rows = orderItemRepo.salesByCustomerRaw();
        var out = new ArrayList<CustomerTotalDTO>(Math.min(limit, rows.size()));
        for (int i = 0; i < rows.size() && i < limit; i++) {
            Object[] r = rows.get(i);
            String customer = String.valueOf(r[0]);
            BigDecimal total = toBigDecimal(r[1]);
            out.add(new CustomerTotalDTO(customer, total));
        }
        return out;
    }

    // open orders KPI
    public long getOpenOrdersCount() {
        return orderRepo.countByOrderStatus(OrderStatus.OPEN);
    }

    //Helper to normalize number types
    private static BigDecimal toBigDecimal(Object o) {
        if (o == null) return BigDecimal.ZERO;
        if (o instanceof BigDecimal bd) return bd;
        if (o instanceof Number) return new BigDecimal(o.toString()); //any other number, convert via a double
        return new BigDecimal(o.toString()); //fallback
    }
}
