package com.inventory.dto.response;

import com.inventory.enums.InquiryStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InquiryResponse {
    private Long id;
    private String customerName;
    private String customerEmail;
    private String customerPhone;
    private String message;
    private InquiryStatus status;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static InquiryResponse fromEntity(com.inventory.entity.Inquiry inquiry) {
        if (inquiry == null) return null;
        return InquiryResponse.builder()
                .id(inquiry.getId())
                .customerName(inquiry.getCustomerName())
                .customerEmail(inquiry.getCustomerEmail())
                .customerPhone(inquiry.getCustomerPhone())
                .message(inquiry.getMessage())
                .status(inquiry.getStatus())
                .notes(inquiry.getNotes())
                .createdAt(inquiry.getCreatedAt())
                .updatedAt(inquiry.getUpdatedAt())
                .build();
    }
}
