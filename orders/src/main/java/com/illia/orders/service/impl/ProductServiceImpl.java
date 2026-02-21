package com.illia.orders.service.impl;

import com.illia.orders.data.repository.ProductRepository;
import com.illia.orders.model.entity.Product;
import com.illia.orders.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public List<Product> findAllById(List<Long> itemIds) {
        return productRepository.findAllById(itemIds);
    }
}
