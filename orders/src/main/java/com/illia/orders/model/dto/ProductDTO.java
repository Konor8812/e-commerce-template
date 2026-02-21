package com.illia.orders.model.dto;

import java.math.BigDecimal;

public record ProductDTO(String name,
                         String description,
                         String imageUrl,
                         String distributor,
                         BigDecimal price) {
}
