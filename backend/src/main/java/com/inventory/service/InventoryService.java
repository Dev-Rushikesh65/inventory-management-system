package com.inventory.service;

import com.inventory.dto.response.StockMovementResponse;
import com.inventory.entity.Product;
import com.inventory.entity.User;
import com.inventory.enums.StockMovementType;
import com.inventory.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductRepository productRepository;
    private final StockMovementService stockMovementService;

    public List<Product> getAllInventory() {
        return productRepository.findAll();
    }

    public Product getProductInventory(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public List<Product> getLowStockItems() {
        return productRepository.findLowStockProducts();
    }

    @Transactional
    public StockMovementResponse updateStock(
            Long productId,
            Integer quantity,
            String notes,
            User user) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        int previousQuantity = product.getQuantity();
        int adjustment = quantity - previousQuantity;

        return stockMovementService.adjustStock(productId, adjustment, notes, user);
    }

    @Transactional
    public StockMovementResponse addStock(
            Long productId,
            int quantity,
            String notes,
            User user) {

        return stockMovementService.logMovement(
                productId,
                StockMovementType.IN,
                quantity,
                notes,
                user,
                "MANUAL",
                null
        );
    }

    @Transactional
    public StockMovementResponse removeStock(
            Long productId,
            int quantity,
            String notes,
            User user) {

        return stockMovementService.logMovement(
                productId,
                StockMovementType.OUT,
                quantity,
                notes,
                user,
                "MANUAL",
                null
        );
    }

    @Transactional
    public void syncInventory(Long productId, int actualQuantity, String notes, User user) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getQuantity() != actualQuantity) {
            int adjustment = actualQuantity - product.getQuantity();
            stockMovementService.adjustStock(productId, adjustment, notes, user);
        }
    }
}
