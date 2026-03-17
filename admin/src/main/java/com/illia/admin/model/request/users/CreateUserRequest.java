package com.illia.admin.model.request.users;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateUserRequest(@NotBlank String name,
                                String description,
                                @NotNull @DecimalMin("0.0") BigDecimal price,
                                @NotNull Long sellerId,
                                JsonNode characteristics,
                                @NotNull @Min(0) Long stock,
                                @NotBlank String currency) {
}