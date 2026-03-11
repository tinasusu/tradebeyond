package com.tradebeyond.dto;

import javax.validation.constraints.Min;

public class PatchOrderRequest {

    private Long productId;

    @Min(1)
    private Integer orderAmount;

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public Integer getOrderAmount() { return orderAmount; }
    public void setOrderAmount(Integer orderAmount) { this.orderAmount = orderAmount; }
}
