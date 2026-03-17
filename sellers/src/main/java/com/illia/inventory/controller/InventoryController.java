package com.illia.inventory.controller;

import com.illia.inventory.model.ProductDTO;
import com.illia.inventory.model.request.AddProductRequest;
import com.illia.inventory.model.request.UpdateProductRequest;
import com.illia.inventory.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/orders")
@RequiredArgsConstructor
public class InventoryController {

    private final ProductService productService;

    // CREATE
    @PostMapping("")
    public ResponseEntity<ProductDTO> addProduct(@RequestHeader("user-id") Long userId,
                                                 @RequestBody AddProductRequest request) {
        return ResponseEntity.ok(productService.addProduct(userId, request));
    }

    // UPDATE
    @PutMapping("/{productId}")
    public ResponseEntity<ProductDTO> updateProduct(@RequestHeader("user-id") Long userId,
                                                    @PathVariable Long productId,
                                                    @RequestBody UpdateProductRequest request) {
        return ResponseEntity.ok(productService.updateProduct(userId, productId, request));
    }

    // GET BY ID
    @GetMapping("/{productId}")
    public ResponseEntity<ProductDTO> getProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(productService.getProductById(productId));
    }

    // GET ALL
    @GetMapping("")
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // DELETE
    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@RequestHeader("user-id") Long userId,
                                              @PathVariable Long productId) {
        productService.deleteProduct(userId, productId);
        return ResponseEntity.noContent().build();
    }
}