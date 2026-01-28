package com.illia.model.dto;

import java.math.BigDecimal;
import java.util.List;

public record OrderItemDTO(Long productId,
                           Integer quantity) {
}
