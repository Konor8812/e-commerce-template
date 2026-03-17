package com.illia.auth.service.impl;

import com.illia.auth.data.ProductRepository;
import com.illia.auth.enums.ProductStatus;
import com.illia.auth.mapper.ProductMapper;
import com.illia.auth.model.UserDTO;
import com.illia.auth.model.entity.User;
import com.illia.auth.model.request.AddUserRequest;
import com.illia.auth.model.request.UpdateProductRequest;
import com.illia.auth.service.UsersService;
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
public class UsersServiceImpl implements UsersService {

    private final ProductRepository productRepository;
    private final SellerService sellerService;
    private final ProductMapper productMapper;

    @Override
    public UserDTO addUser(Long userId, AddUserRequest request) {

        if (!sellerService.existsById(request.sellerId())) {
            throw new IllegalArgumentException("Seller does not exist");
        }

        User product = productMapper.toEntity(request);

        product.setCreatedBy(userId);
        product.setUpdatedBy(userId);
        product.setAddedOn(Instant.now());
        product.setUpdatedOn(Instant.now());
        product.setStatus(ProductStatus.AVAILABLE);

        User saved = productRepository.save(product);

        return productMapper.toDto(saved);
    }

    @Override
    public UserDTO updateProduct(Long userId, Long productId, UpdateProductRequest request) {

        User product = productRepository.findById(productId)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));

        if (request.version() == null) {
            throw new IllegalArgumentException("Version must be provided for update");
        }

        if (!product.getVersion().equals(request.version())) {
            throw new ObjectOptimisticLockingFailureException(User.class, productId);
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

        User updated = productRepository.save(product);

        return productMapper.toDto(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDTO getProductById(Long productId) {

        User product = productRepository.findById(productId)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));

        return productMapper.toDto(product);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toDto)
                .toList();
    }

    @Override
    public void deleteProduct(Long userId, Long productId) {

        User product = productRepository.findById(productId)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));

        // Soft delete (recommended)
        product.setStatus(ProductStatus.DELETED);
        product.setUpdatedBy(userId);
        product.setUpdatedOn(Instant.now());

        productRepository.save(product);
    }
}