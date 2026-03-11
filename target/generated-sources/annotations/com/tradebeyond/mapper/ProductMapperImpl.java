package com.tradebeyond.mapper;

import com.tradebeyond.dto.ProductResponse;
import com.tradebeyond.entity.Product;
import com.tradebeyond.entity.ProductCategory;
import java.math.BigDecimal;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-11T19:38:06+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 25.0.2 (Oracle Corporation)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public ProductResponse toResponse(Product product) {
        if ( product == null ) {
            return null;
        }

        ProductResponse productResponse = new ProductResponse();

        productResponse.setCategoryId( productProductCategoryCategoryId( product ) );
        productResponse.setCategoryName( productProductCategoryCategoryName( product ) );
        productResponse.setTaxRate( productProductCategoryTaxRate( product ) );
        productResponse.setProductId( product.getProductId() );
        productResponse.setUnitPrice( product.getUnitPrice() );

        return productResponse;
    }

    private Long productProductCategoryCategoryId(Product product) {
        if ( product == null ) {
            return null;
        }
        ProductCategory productCategory = product.getProductCategory();
        if ( productCategory == null ) {
            return null;
        }
        Long categoryId = productCategory.getCategoryId();
        if ( categoryId == null ) {
            return null;
        }
        return categoryId;
    }

    private String productProductCategoryCategoryName(Product product) {
        if ( product == null ) {
            return null;
        }
        ProductCategory productCategory = product.getProductCategory();
        if ( productCategory == null ) {
            return null;
        }
        String categoryName = productCategory.getCategoryName();
        if ( categoryName == null ) {
            return null;
        }
        return categoryName;
    }

    private BigDecimal productProductCategoryTaxRate(Product product) {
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
