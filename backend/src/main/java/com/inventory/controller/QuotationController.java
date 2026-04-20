package com.inventory.controller;

import com.inventory.dto.request.QuotationRequest;
import com.inventory.dto.response.QuotationResponse;
import com.inventory.enums.QuotationStatus;
import com.inventory.service.QuotationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quotations")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class QuotationController {

    private final QuotationService quotationService;

    @GetMapping
    public ResponseEntity<List<QuotationResponse>> getAllQuotations() {
        return ResponseEntity.ok(quotationService.getAllQuotations());
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuotationResponse> getQuotationById(@PathVariable Long id) {
        return ResponseEntity.ok(quotationService.getQuotationById(id));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<QuotationResponse>> getQuotationsByStatus(@PathVariable QuotationStatus status) {
        return ResponseEntity.ok(quotationService.getQuotationsByStatus(status));
    }

    @PostMapping
    public ResponseEntity<QuotationResponse> createQuotation(@Valid @RequestBody QuotationRequest request) {
        return ResponseEntity.ok(quotationService.createQuotation(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuotationResponse> updateQuotation(
            @PathVariable Long id,
            @Valid @RequestBody QuotationRequest request) {
        return ResponseEntity.ok(quotationService.updateQuotation(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<QuotationResponse> updateQuotationStatus(
            @PathVariable Long id,
            @RequestParam QuotationStatus status) {
        return ResponseEntity.ok(quotationService.updateStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuotation(@PathVariable Long id) {
        quotationService.deleteQuotation(id);
        return ResponseEntity.ok().build();
    }
}
