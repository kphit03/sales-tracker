package com.sales.tracker.services;

import com.sales.tracker.dto.MonthTotalDTO;
import com.sales.tracker.repositories.OrderItemRepo;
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
    //OrderItemRepo is my data access piece
    private final OrderItemRepo orderItemRepo;

    public MetricsService(OrderItemRepo orderItemRepo) {
        this.orderItemRepo = orderItemRepo;
    }

    //the main method that the controller will call to get sales by month
    public List<MonthTotalDTO> getSalesByMonth() {
        var rows = orderItemRepo.salesByMonthRaw(); // each row :[String month, BigDecimal/Number total] r[0] == month label from DATE_FORMAT in the repo

        List<MonthTotalDTO> out = new ArrayList<>(rows.size()); //output list object returned that was the same size as prev
        for (Object[] r : rows) { //go thru each database row in rows (from the orderItemRepo)
            String month =  (String)r[0]; // cast first column to a String (first column is month from the query)
            BigDecimal total =  toBigDecimal((String)r[1]); //convert second column(r[1]) into a BigDecimal (r[1] was the total sum of the order_items [SEE OrderItemRepo for the query]
            out.add(new MonthTotalDTO(month, total)); //Wrap this info inside the DTO that matches the JSON the frontend wants.
        }
        return out; //returns a typed list: "[{ "month": "2025-08", "total": 12345.67 }, ...]"
    }

    //Helper to normalize number types
    private static BigDecimal toBigDecimal(Object o) {
        if (o == null) return BigDecimal.ZERO;
        if (o instanceof BigDecimal bd) return bd;
        if (o instanceof Number) return new BigDecimal(o.toString()); //any other number, convert via a double
        return new BigDecimal(o.toString()); //fallback
    }
}
