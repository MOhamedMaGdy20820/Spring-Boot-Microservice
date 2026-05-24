package com.service.product_service.mapper;

import com.service.product_service.dto.ProductRequest;
import com.service.product_service.dto.ProductResponse;
import com.service.product_service.model.Product;

public class ProductMapper {
    public static ProductRequest mapRequest(Product product) {
        if (product == null) return null;
        return ProductRequest.builder()
                .name(product.getName())
                .price(product.getPrice())
                .description(product.getDescription())
                .build();
    }

    public static Product unMap(ProductRequest dto) {
        if (dto == null) return null;
        return Product.builder()
                .name(dto.getName())
                .price(dto.getPrice())
                .description(dto.getDescription())
                .build();
    }

    public static ProductResponse mapResponse(Product product) {
        if (product == null) return null;
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .description(product.getDescription())
                .build();
    }

    public static Product unMap(ProductResponse response) {
        if (response == null) return null;
        return Product.builder()
                .id(response.getId())
                .name(response.getName())
                .price(response.getPrice())
                .description(response.getDescription())
                .build();
    }
}
