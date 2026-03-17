package com.illia.admin.model.request.users;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.constraints.DecimalMin;

import java.math.BigDecimal;

public record UpdateUserRequest(String name,
                                String description,
                                @DecimalMin("0.0") BigDecimal price,
                                Long sellerId,
                                JsonNode characteristics,
                                Long stock,
                                String currency,
                                Long version) {
}