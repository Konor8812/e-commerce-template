package com.illia.inventory.service;

import com.illia.inventory.model.ProductDTO;
import com.illia.inventory.model.request.AddProductRequest;
import com.illia.inventory.model.request.UpdateProductRequest;

import java.util.List;

public interface ProductService {

    ProductDTO addProduct(Long userId, AddProductRequest request);
    ProductDTO updateProduct(Long userId, Long productId, UpdateProductRequest request);
    ProductDTO getProductById(Long productId);
    List<ProductDTO> getAllProducts();
    void deleteProduct(Long userId, Long productId);
}
