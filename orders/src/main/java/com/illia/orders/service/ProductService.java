package com.illia.orders.service;

import com.illia.orders.model.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> findAllById(List<Long> itemIds);
}
