package com.illia.inventory.model.request;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.constraints.DecimalMin;

import java.math.BigDecimal;

public record UpdateProductRequest(String name,
                                   String description,
                                   @DecimalMin("0.0") BigDecimal price,
                                   Long sellerId,
                                   JsonNode characteristics,
                                   Long stock,
                                   String currency,
                                   Long version) {
}