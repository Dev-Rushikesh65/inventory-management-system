package com.inventory.service;

import com.inventory.dto.request.QuotationItemRequest;
import com.inventory.dto.request.QuotationRequest;
import com.inventory.dto.response.QuotationResponse;
import com.inventory.entity.Product;
import com.inventory.entity.Quotation;
import com.inventory.entity.QuotationItem;
import com.inventory.enums.QuotationStatus;
import com.inventory.repository.ProductRepository;
import com.inventory.repository.QuotationItemRepository;
import com.inventory.repository.QuotationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuotationService {

    private final QuotationRepository quotationRepository;
    private final QuotationItemRepository quotationItemRepository;
    private final ProductRepository productRepository;

    private static int counter = 1;

    public List<QuotationResponse> getAllQuotations() {
        return quotationRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public QuotationResponse getQuotationById(Long id) {
        Quotation quotation = quotationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quotation not found"));
        return toResponse(quotation);
    }

    public List<QuotationResponse> getQuotationsByStatus(QuotationStatus status) {
        return quotationRepository.findByStatus(status).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public QuotationResponse createQuotation(QuotationRequest request) {
        String quotationNumber = generateQuotationNumber();

        Quotation quotation = Quotation.builder()
                .quotationNumber(quotationNumber)
                .customerName(request.getCustomerName())
                .customerEmail(request.getCustomerEmail())
                .customerPhone(request.getCustomerPhone())
                .taxRate(request.getTaxRate())
                .notes(request.getNotes())
                .validUntil(request.getValidUntil())
                .status(QuotationStatus.DRAFT)
                .items(new ArrayList<>())
                .build();

        if (request.getItems() != null) {
            for (QuotationItemRequest itemRequest : request.getItems()) {
                Product product = productRepository.findById(itemRequest.getProductId())
                        .orElseThrow(() -> new RuntimeException("Product not found: " + itemRequest.getProductId()));

                QuotationItem item = QuotationItem.builder()
                        .quotation(quotation)
                        .product(product)
                        .quantity(itemRequest.getQuantity())
                        .unitPrice(itemRequest.getUnitPrice())
                        .build();

                quotation.getItems().add(item);
            }
        }

        quotation.calculateTotals();
        return toResponse(quotationRepository.save(quotation));
    }

    @Transactional
    public QuotationResponse updateQuotation(Long id, QuotationRequest request) {
        Quotation quotation = quotationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quotation not found"));

        if (quotation.getStatus() != QuotationStatus.DRAFT) {
            throw new RuntimeException("Cannot update quotation that is not in DRAFT status");
        }

        quotation.setCustomerName(request.getCustomerName());
        quotation.setCustomerEmail(request.getCustomerEmail());
        quotation.setCustomerPhone(request.getCustomerPhone());
        quotation.setTaxRate(request.getTaxRate());
        quotation.setNotes(request.getNotes());
        quotation.setValidUntil(request.getValidUntil());

        quotation.getItems().clear();
        quotationItemRepository.deleteByQuotationId(id);

        if (request.getItems() != null) {
            for (QuotationItemRequest itemRequest : request.getItems()) {
                Product product = productRepository.findById(itemRequest.getProductId())
                        .orElseThrow(() -> new RuntimeException("Product not found: " + itemRequest.getProductId()));

                QuotationItem item = QuotationItem.builder()
                        .quotation(quotation)
                        .product(product)
                        .quantity(itemRequest.getQuantity())
                        .unitPrice(itemRequest.getUnitPrice())
                        .build();

                quotation.getItems().add(item);
            }
        }

        quotation.calculateTotals();
        return toResponse(quotationRepository.save(quotation));
    }

    @Transactional
    public QuotationResponse updateStatus(Long id, QuotationStatus status) {
        Quotation quotation = quotationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quotation not found"));

        quotation.setStatus(status);
        return toResponse(quotationRepository.save(quotation));
    }

    @Transactional
    public void deleteQuotation(Long id) {
        Quotation quotation = quotationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quotation not found"));

        if (quotation.getStatus() != QuotationStatus.DRAFT) {
            throw new RuntimeException("Cannot delete quotation that is not in DRAFT status");
        }

        quotationRepository.deleteById(id);
    }

    private String generateQuotationNumber() {
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        return "QT-" + datePart + "-" + String.format("%04d", counter++);
    }

    private QuotationResponse toResponse(Quotation quotation) {
        List<QuotationResponse.QuotationItemResponse> itemResponses = quotation.getItems().stream()
                .map(item -> QuotationResponse.QuotationItemResponse.builder()
                        .id(item.getId())
                        .productId(item.getProduct().getId())
                        .productName(item.getProduct().getName())
                        .productSku(item.getProduct().getSku())
                        .quantity(item.getQuantity())
                        .unitPrice(item.getUnitPrice())
                        .totalPrice(item.getTotalPrice())
                        .build())
                .collect(Collectors.toList());

        return QuotationResponse.builder()
                .id(quotation.getId())
                .quotationNumber(quotation.getQuotationNumber())
                .customerName(quotation.getCustomerName())
                .customerEmail(quotation.getCustomerEmail())
                .customerPhone(quotation.getCustomerPhone())
                .subtotal(quotation.getSubtotal())
                .taxRate(quotation.getTaxRate())
                .taxAmount(quotation.getTaxAmount())
                .total(quotation.getTotal())
                .status(quotation.getStatus())
                .notes(quotation.getNotes())
                .validUntil(quotation.getValidUntil())
                .createdAt(quotation.getCreatedAt())
                .updatedAt(quotation.getUpdatedAt())
                .items(itemResponses)
                .build();
    }
}
