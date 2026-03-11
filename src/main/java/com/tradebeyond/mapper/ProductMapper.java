package com.tradebeyond.mapper;

import com.tradebeyond.dto.ProductResponse;
import com.tradebeyond.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(source = "productCategory.categoryId",   target = "categoryId")
    @Mapping(source = "productCategory.categoryName", target = "categoryName")
    @Mapping(source = "productCategory.taxRate",      target = "taxRate")
    ProductResponse toResponse(Product product);
}
