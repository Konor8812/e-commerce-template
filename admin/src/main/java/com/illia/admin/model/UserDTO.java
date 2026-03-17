package com.illia.admin.model;

import com.fasterxml.jackson.databind.JsonNode;
import com.illia.admin.enums.UserStatus;

import java.math.BigDecimal;
import java.time.Instant;

public record UserDTO(Long id,
                      Long version,
                      String name,
                      String description,
                      BigDecimal price,
                      Long sellerId,
                      JsonNode characteristics,
                      UserStatus status,
                      Long stock,
                      String currency,
                      Instant addedOn,
                      Instant updatedOn) {
}
