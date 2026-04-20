package com.inventory.controller;

import com.inventory.dto.response.ProductResponse;
import com.inventory.dto.response.StockMovementResponse;
import com.inventory.entity.Product;
import com.inventory.security.UserPrincipal;
import com.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllInventory() {
        return ResponseEntity.ok(inventoryService.getAllInventory());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductInventory(@PathVariable Long id) {
        return ResponseEntity.ok(inventoryService.getProductInventory(id));
    }

    @GetMapping("/low-stock")
    public ResponseEntity<List<ProductResponse>> getLowStockItems() {
        return ResponseEntity.ok(inventoryService.getLowStockItems());
    }

    @PostMapping("/{id}/add")
    public ResponseEntity<StockMovementResponse> addStock(
            @PathVariable Long id,
            @RequestParam int quantity,
            @RequestParam(required = false) String notes,
            @AuthenticationPrincipal UserPrincipal user) {
        return ResponseEntity.ok(inventoryService.addStock(id, quantity, notes, user.getUser()));
    }

    @PostMapping("/{id}/remove")
    public ResponseEntity<StockMovementResponse> removeStock(
            @PathVariable Long id,
            @RequestParam int quantity,
            @RequestParam(required = false) String notes,
            @AuthenticationPrincipal UserPrincipal user) {
        return ResponseEntity.ok(inventoryService.removeStock(id, quantity, notes, user.getUser()));
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<StockMovementResponse> updateStock(
            @PathVariable Long id,
            @RequestParam int quantity,
            @RequestParam(required = false) String notes,
            @AuthenticationPrincipal UserPrincipal user) {
        return ResponseEntity.ok(inventoryService.updateStock(id, quantity, notes, user.getUser()));
    }

    @PostMapping("/{id}/sync")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> syncInventory(
            @PathVariable Long id,
            @RequestParam int actualQuantity,
            @RequestParam(required = false) String notes,
            @AuthenticationPrincipal UserPrincipal user) {
        inventoryService.syncInventory(id, actualQuantity, notes, user.getUser());
        return ResponseEntity.ok().build();
    }
}
