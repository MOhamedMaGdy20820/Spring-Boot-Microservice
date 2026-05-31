package com.service.product_service.service;

import com.service.product_service.dto.ProductRequest;
import com.service.product_service.dto.ProductResponse;
import com.service.product_service.mapper.ProductMapper;
import com.service.product_service.model.Product;
import com.service.product_service.repository.ProductReps;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductReps productReps;

    public ProductResponse createProduct(ProductRequest productRequest) {
        Product product = ProductMapper.unMap(productRequest);
        Product saved = productReps.save(product);
        log.info("product is created " + saved.getId());
        return ProductMapper.mapResponse(saved);
    }

    public List<ProductResponse> getAllProducts() {
        return productReps.findAll().stream()
                .map(ProductMapper::mapResponse)
                .collect(Collectors.toList());
    }

    public ProductResponse getProductById(String id) {
        Product product = productReps.findById(id).orElse(null);
        return ProductMapper.mapResponse(product);
    }

    public ProductResponse updateProduct(String id, ProductRequest productRequest) {
        Product product = productReps.findById(id).orElse(null);
        if (product != null) {
            product.setName(productRequest.getName());
            product.setPrice(productRequest.getPrice());
            product.setDescription(productRequest.getDescription());
            Product updated = productReps.save(product);
            return ProductMapper.mapResponse(updated);
        }
        return null;
    }

    public boolean deleteProduct(String id) {
        if (productReps.existsById(id)) {
            productReps.deleteById(id);
            return true;
        }
        return false;
    }
}
