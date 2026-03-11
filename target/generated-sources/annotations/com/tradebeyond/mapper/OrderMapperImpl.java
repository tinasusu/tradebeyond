package com.tradebeyond.mapper;

import com.tradebeyond.dto.OrderRequest;
import com.tradebeyond.dto.OrderResponse;
import com.tradebeyond.entity.Order;
import com.tradebeyond.entity.Product;
import com.tradebeyond.entity.ProductCategory;
import com.tradebeyond.entity.User;
import java.math.BigDecimal;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-11T20:23:37+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 25.0.2 (Oracle Corporation)"
)
@Component
public class OrderMapperImpl implements OrderMapper {

    @Override
    public Order toEntity(OrderRequest request) {
        if ( request == null ) {
            return null;
        }

        Order order = new Order();

        order.setUser( orderRequestToUser( request ) );
        order.setProduct( orderRequestToProduct( request ) );
        order.setOrderAmount( request.getOrderAmount() );

        return order;
    }

    @Override
    public OrderResponse toResponse(Order order, BigDecimal totalCost) {
        if ( order == null && totalCost == null ) {
            return null;
        }

        OrderResponse orderResponse = new OrderResponse();

        if ( order != null ) {
            orderResponse.setProductId( orderProductProductId( order ) );
            orderResponse.setUnitPrice( orderProductUnitPrice( order ) );
            orderResponse.setTaxRate( orderProductProductCategoryTaxRate( order ) );
            orderResponse.setOrderId( order.getOrderId() );
            orderResponse.setOrderAmount( order.getOrderAmount() );
        }
        orderResponse.setTotalCost( totalCost );

        return orderResponse;
    }

    protected User orderRequestToUser(OrderRequest orderRequest) {
        if ( orderRequest == null ) {
            return null;
        }

        User user = new User();

        user.setUserId( orderRequest.getUserId() );

        return user;
    }

    protected Product orderRequestToProduct(OrderRequest orderRequest) {
        if ( orderRequest == null ) {
            return null;
        }

        Product product = new Product();

        product.setProductId( orderRequest.getProductId() );

        return product;
    }

    private Long orderProductProductId(Order order) {
        if ( order == null ) {
            return null;
        }
        Product product = order.getProduct();
        if ( product == null ) {
            return null;
        }
        Long productId = product.getProductId();
        if ( productId == null ) {
            return null;
        }
        return productId;
    }

    private BigDecimal orderProductUnitPrice(Order order) {
        if ( order == null ) {
            return null;
        }
        Product product = order.getProduct();
        if ( product == null ) {
            return null;
        }
        BigDecimal unitPrice = product.getUnitPrice();
        if ( unitPrice == null ) {
            return null;
        }
        return unitPrice;
    }

    private BigDecimal orderProductProductCategoryTaxRate(Order order) {
        if ( order == null ) {
            return null;
        }
        Product product = order.getProduct();
        if ( product == null ) {
            return null;
        }
        ProductCategory productCategory = product.getProductCategory();
        if ( productCategory == null ) {
            return null;
        }
        BigDecimal taxRate = productCategory.getTaxRate();
        if ( taxRate == null ) {
            return null;
        }
        return taxRate;
    }
}
