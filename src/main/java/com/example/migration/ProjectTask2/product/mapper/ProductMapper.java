package com.example.migration.ProjectTask2.product.mapper;

import com.example.migration.ProjectTask2.product.domain.Product;
import com.example.migration.ProjectTask2.product.dto.ProductRequest;
import com.example.migration.ProjectTask2.product.dto.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toDomain(ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        return product;
    }

    public ProductResponse toResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setPrice(product.getPrice());
        return response;
    }

    public void updateDomain(Product product, ProductRequest request) {
        product.setName(request.getName());
        product.setPrice(request.getPrice());
    }
}
