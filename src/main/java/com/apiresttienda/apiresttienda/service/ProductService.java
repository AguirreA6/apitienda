package com.apiresttienda.apiresttienda.service;

import com.apiresttienda.apiresttienda.dto.CreateProductRequest;
import com.apiresttienda.apiresttienda.dto.ProductResponse;
import com.apiresttienda.apiresttienda.dto.UpdateProductRequest;

import java.util.List;

public interface ProductService {
    ProductResponse create(CreateProductRequest request);
    List<ProductResponse> findAll();
    ProductResponse findById(Long id);
    ProductResponse update(Long id, UpdateProductRequest request);
    void delete(Long id);
}
