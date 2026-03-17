package com.illia.inventory.service.impl;

import com.illia.inventory.data.ProductRepository;
import com.illia.inventory.enums.ProductStatus;
import com.illia.inventory.mapper.ProductMapper;
import com.illia.inventory.model.ProductDTO;
import com.illia.inventory.model.entity.Product;
import com.illia.inventory.model.request.AddProductRequest;
import com.illia.inventory.model.request.UpdateProductRequest;
import com.illia.inventory.service.ProductService;
import com.illia.inventory.service.SellerService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final SellerService sellerService;
    private final ProductMapper productMapper;

    @Override
    public ProductDTO addProduct(Long userId, AddProductRequest request) {

        if (!sellerService.existsById(request.sellerId())) {
            throw new IllegalArgumentException("Seller does not exist");
        }

        Product product = productMapper.toEntity(request);

        product.setCreatedBy(userId);
        product.setUpdatedBy(userId);
        product.setAddedOn(Instant.now());
        product.setUpdatedOn(Instant.now());
        product.setStatus(ProductStatus.AVAILABLE);

        Product saved = productRepository.save(product);

        return productMapper.toDto(saved);
    }

    @Override
    public ProductDTO updateProduct(Long userId, Long productId, UpdateProductRequest request) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));

        if (request.version() == null) {
            throw new IllegalArgumentException("Version must be provided for update");
        }

        if (!product.getVersion().equals(request.version())) {
            throw new ObjectOptimisticLockingFailureException(Product.class, productId);
        }

        if (request.sellerId() != null &&
                !request.sellerId().equals(product.getSellerId())) {

            if (!sellerService.existsById(request.sellerId())) {
                throw new IllegalArgumentException("Seller does not exist");
            }
        }

        productMapper.updateEntityFromRequest(request, product);

        product.setUpdatedBy(userId);
        product.setUpdatedOn(Instant.now());

        Product updated = productRepository.save(product);

        return productMapper.toDto(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductDTO getProductById(Long productId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));

        return productMapper.toDto(product);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toDto)
                .toList();
    }

    @Override
    public void deleteProduct(Long userId, Long productId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));

        // Soft delete (recommended)
        product.setStatus(ProductStatus.DELETED);
        product.setUpdatedBy(userId);
        product.setUpdatedOn(Instant.now());

        productRepository.save(product);
    }
}