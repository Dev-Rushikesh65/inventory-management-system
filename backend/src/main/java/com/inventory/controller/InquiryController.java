package com.inventory.controller;

import com.inventory.dto.request.InquiryRequest;
import com.inventory.dto.response.InquiryResponse;
import com.inventory.enums.InquiryStatus;
import com.inventory.service.InquiryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inquiries")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class InquiryController {

    private final InquiryService inquiryService;

    @GetMapping
    public ResponseEntity<List<InquiryResponse>> getAllInquiries() {
        return ResponseEntity.ok(inquiryService.getAllInquiries());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InquiryResponse> getInquiryById(@PathVariable Long id) {
        return ResponseEntity.ok(inquiryService.getInquiryById(id));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<InquiryResponse>> getInquiriesByStatus(@PathVariable InquiryStatus status) {
        return ResponseEntity.ok(inquiryService.getInquiriesByStatus(status));
    }

    @PostMapping
    public ResponseEntity<InquiryResponse> createInquiry(@Valid @RequestBody InquiryRequest request) {
        return ResponseEntity.ok(inquiryService.createInquiry(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InquiryResponse> updateInquiry(
            @PathVariable Long id,
            @Valid @RequestBody InquiryRequest request) {
        return ResponseEntity.ok(inquiryService.updateInquiry(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<InquiryResponse> updateInquiryStatus(
            @PathVariable Long id,
            @RequestParam InquiryStatus status) {
        return ResponseEntity.ok(inquiryService.updateStatus(id, status));
    }

    @PatchMapping("/{id}/notes")
    public ResponseEntity<InquiryResponse> addNotes(
            @PathVariable Long id,
            @RequestParam String notes) {
        return ResponseEntity.ok(inquiryService.addNotes(id, notes));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInquiry(@PathVariable Long id) {
        inquiryService.deleteInquiry(id);
        return ResponseEntity.ok().build();
    }
}
