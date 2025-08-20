package com.sales.tracker.controllers;

import com.sales.tracker.dto.CustomerTotalDTO;
import com.sales.tracker.dto.MonthTotalDTO;
import com.sales.tracker.dto.ProductTotalDTO;
import com.sales.tracker.services.MetricsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/metrics")
@CrossOrigin(origins = "http://localhost:5173") // allow client (vite dev server)
public class MetricsController {
    private final MetricsService metrics;

    public MetricsController(MetricsService metrics) {
        this.metrics = metrics;
    }

    //data flow is as follows DB -> Repository (salesByMonthRaw) -> MetricsService (transforms our rows into DTOs) -> Controller(return JSON)
    @GetMapping("/sales-by-month") //get sales by month endpoint
    public List<MonthTotalDTO> salesByMonth() {
        return metrics.getSalesByMonth();
    }
    //return sales by product
    @GetMapping("/sales-by-product")
    public List<ProductTotalDTO> salesByProduct() {
        return metrics.getSalesByProduct();
    }
    //return the top 5 customers
    @GetMapping("/top-customers")
    public List<CustomerTotalDTO> topCustomers(@RequestParam(defaultValue="5") int limit) {
        return metrics.getTopCustomers(limit);
    }
    //return open orders count
    @GetMapping("/open-orders-count")
    public long openOrdersCount() {
        return metrics.getOpenOrdersCount();
    }
}
