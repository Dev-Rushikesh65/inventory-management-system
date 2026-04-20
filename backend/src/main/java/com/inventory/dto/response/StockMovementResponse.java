package com.inventory.dto.response;

import com.inventory.enums.StockMovementType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StockMovementResponse {
    private Long id;
    private Long productId;
    private String productName;
    private String productSku;
    private StockMovementType movementType;
    private Integer quantity;
    private Integer previousQuantity;
    private Integer newQuantity;
    private String notes;
    private String referenceType;
    private Long referenceId;
    private String createdBy;
    private LocalDateTime createdAt;

    public static StockMovementResponse fromEntity(com.inventory.entity.StockMovement movement) {
        if (movement == null) return null;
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
                .createdBy(movement.getCreatedBy() != null ? movement.getCreatedBy().getName() : "System")
                .createdAt(movement.getCreatedAt())
                .build();
    }
}
