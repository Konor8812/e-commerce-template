package com.illia.model.dto;

import java.math.BigDecimal;
import java.util.List;

public record OrderItemDTO(ProductDTO product,
                           Integer quantity,
                           BigDecimal total) {
}
