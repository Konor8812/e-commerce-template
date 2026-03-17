package com.illia.inventory.model;

import com.fasterxml.jackson.databind.JsonNode;
import com.illia.inventory.enums.ProductStatus;

import java.math.BigDecimal;
import java.time.Instant;

public record ProductDTO(Long id,
                         Long version,
                         String name,
                         String description,
                         BigDecimal price,
                         Long sellerId,
                         JsonNode characteristics,
                         ProductStatus status,
                         Long stock,
                         String currency,
                         Instant addedOn,
                         Instant updatedOn) {
}
