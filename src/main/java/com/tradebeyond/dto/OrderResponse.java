package com.tradebeyond.dto;

import java.math.BigDecimal;

public class OrderResponse {

    private Long orderId;
    private Long productId;
    private Integer orderAmount;
    private BigDecimal unitPrice;
    private BigDecimal taxRate;
    private BigDecimal totalCost;

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public Integer getOrderAmount() { return orderAmount; }
    public void setOrderAmount(Integer orderAmount) { this.orderAmount = orderAmount; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }

    public BigDecimal getTaxRate() { return taxRate; }
    public void setTaxRate(BigDecimal taxRate) { this.taxRate = taxRate; }

    public BigDecimal getTotalCost() { return totalCost; }
    public void setTotalCost(BigDecimal totalCost) { this.totalCost = totalCost; }
}
