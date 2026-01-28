package com.illia.service;

import com.illia.model.entity.Product;

import java.util.ArrayList;
import java.util.List;

public interface ProductService {
    List<Product> findAllById(ArrayList<Long> itemIds);
}
