package com.illia.inventory.model.entity;


import com.fasterxml.jackson.databind.JsonNode;
import com.illia.inventory.enums.ProductStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "products")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_seq")
    @SequenceGenerator(
            name = "product_seq",
            sequenceName = "product_sequence",
            allocationSize = 1
    )
    private Long id;

    @Version
    private Long version;

    @Column(nullable = false)
    private String name;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal price;

    @Column(nullable = false)
    private Long sellerId;

    @Column(nullable = false)
    private Long createdBy;
    private Long updatedBy;

    @Column(nullable = false)
    private Instant addedOn;
    private Instant updatedOn;

    @Column(columnDefinition = "jsonb")
    private JsonNode characteristics;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductStatus status;

    @Column(nullable = false)
    private Long stock;

    @Column(nullable = false, length = 10)
    private String currency;

}
