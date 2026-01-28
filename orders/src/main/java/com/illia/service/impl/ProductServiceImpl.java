package com.illia.service.impl;

import com.illia.data.repository.ProductRepository;
import com.illia.model.entity.Product;
import com.illia.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public List<Product> findAllById(ArrayList<Long> itemIds) {
        return productRepository.findAllById(itemIds);
    }
}
