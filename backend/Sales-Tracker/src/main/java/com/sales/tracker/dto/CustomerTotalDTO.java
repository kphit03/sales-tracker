package com.sales.tracker.dto;

import java.math.BigDecimal;

//tiny class to represent one bar on the sales by month chart (DTO is the json shape the FE will receive)
// will be used in MetricsService to convert raw sql data and format it
public class CustomerTotalDTO {
    private String customer;
    private BigDecimal total;

    public CustomerTotalDTO() {
    }
    public CustomerTotalDTO(String customer, BigDecimal total) {
        this.customer = customer;
        this.total = total;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}