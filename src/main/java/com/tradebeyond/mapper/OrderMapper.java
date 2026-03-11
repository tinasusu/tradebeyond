package com.tradebeyond.mapper;

import com.tradebeyond.dto.OrderRequest;
import com.tradebeyond.dto.OrderResponse;
import com.tradebeyond.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.math.BigDecimal;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "orderId", ignore = true)
    @Mapping(target = "user.userId", source = "userId")
    @Mapping(target = "product.productId", source = "productId")
    Order toEntity(OrderRequest request);

    @Mapping(target = "productId", source = "order.product.productId")
    @Mapping(target = "unitPrice", source = "order.product.unitPrice")
    @Mapping(target = "taxRate", source = "order.product.productCategory.taxRate")
    @Mapping(target = "totalCost", source = "totalCost")
    OrderResponse toResponse(Order order, BigDecimal totalCost);
}
