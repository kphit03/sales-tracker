package com.sales.tracker.dto;

import java.math.BigDecimal;

//tiny class to represent one bar on the sales by month chart (DTO is the json shape the FE will receive)
public class MonthTotalDTO {
    private String month;
    private BigDecimal total;

    public MonthTotalDTO() {}
    public MonthTotalDTO(String month, BigDecimal total) {
        this.month = month;
        this.total = total;
    }
    public String getMonth() {
        return month;
    }
    public void setMonth(String month) {
        this.month = month;
    }
    public BigDecimal getTotal() {
        return total;
    }
    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}
