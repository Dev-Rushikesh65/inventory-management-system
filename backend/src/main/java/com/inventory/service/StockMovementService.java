package com.inventory.service;

import com.inventory.dto.response.StockMovementResponse;
import com.inventory.entity.Product;
import com.inventory.entity.StockMovement;
import com.inventory.entity.User;
import com.inventory.enums.StockMovementType;
import com.inventory.repository.ProductRepository;
import com.inventory.repository.StockMovementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StockMovementService {

    private final StockMovementRepository stockMovementRepository;
    private final ProductRepository productRepository;

    public List<StockMovementResponse> getAllMovements() {
        return stockMovementRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<StockMovementResponse> getMovementsByProduct(Long productId) {
        return stockMovementRepository.findByProductId(productId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<StockMovementResponse> getMovementsByDateRange(LocalDateTime start, LocalDateTime end) {
        return stockMovementRepository.findByCreatedAtBetween(start, end).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public StockMovement logMovement(
            Long productId,
            StockMovementType type,
            int quantity,
            String notes,
            User user,
            String referenceType,
            Long referenceId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        int previousQuantity = product.getQuantity();
        int newQuantity = type == StockMovementType.IN
                ? previousQuantity + quantity
                : previousQuantity - quantity;

        if (newQuantity < 0) {
            throw new RuntimeException("Insufficient stock quantity");
        }

        product.setQuantity(newQuantity);
        productRepository.save(product);

        StockMovement movement = StockMovement.builder()
                .product(product)
                .movementType(type)
                .quantity(quantity)
                .previousQuantity(previousQuantity)
                .newQuantity(newQuantity)
                .notes(notes)
                .createdBy(user)
                .referenceType(referenceType)
                .referenceId(referenceId)
                .build();

        return stockMovementRepository.save(movement);
    }

    @Transactional
    public StockMovement adjustStock(
            Long productId,
            int adjustment,
            String notes,
            User user) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        int previousQuantity = product.getQuantity();
        int newQuantity = previousQuantity + adjustment;

        if (newQuantity < 0) {
            throw new RuntimeException("Adjustment would result in negative stock");
        }

        StockMovementType type = adjustment > 0 ? StockMovementType.IN : StockMovementType.OUT;

        product.setQuantity(newQuantity);
        productRepository.save(product);

        StockMovement movement = StockMovement.builder()
                .product(product)
                .movementType(type)
                .quantity(Math.abs(adjustment))
                .previousQuantity(previousQuantity)
                .newQuantity(newQuantity)
                .notes(notes)
                .createdBy(user)
                .referenceType("ADJUSTMENT")
                .build();

        return stockMovementRepository.save(movement);
    }

    private StockMovementResponse toResponse(StockMovement movement) {
        return StockMovementResponse.builder()
                .id(movement.getId())
                .productId(movement.getProduct().getId())
                .productName(movement.getProduct().getName())
                .productSku(movement.getProduct().getSku())
                .movementType(movement.getMovementType())
                .quantity(movement.getQuantity())
                .previousQuantity(movement.getPreviousQuantity())
                .newQuantity(movement.getNewQuantity())
                .notes(movement.getNotes())
                .referenceType(movement.getReferenceType())
                .referenceId(movement.getReferenceId())
                .createdBy(movement.getCreatedBy() != null ? movement.getCreatedBy().getName() : null)
                .createdAt(movement.getCreatedAt())
                .build();
    }
}
