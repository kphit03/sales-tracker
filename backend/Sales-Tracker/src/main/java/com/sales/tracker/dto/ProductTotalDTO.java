package com.sales.tracker.dto;


import java.math.BigDecimal;

//tiny class to represent one bar on the sales by month chart (DTO is the json shape the FE will receive)
// will be used in metricsservice to convert raw sql data and format it
public class ProductTotalDTO {
    private String product;
    private BigDecimal total;

    public ProductTotalDTO() {}
    public ProductTotalDTO(String product, BigDecimal total) {
        this.product = product;
        this.total = total;
    }

    public String getProduct() {
        return product;
    }
    public void setProduct(String product) {
        this.product = product;
    }
    public BigDecimal getTotal() {
        return total;
    }
    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}
