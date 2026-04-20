package com.inventory.service;

import com.inventory.dto.request.InquiryRequest;
import com.inventory.dto.response.InquiryResponse;
import com.inventory.entity.Inquiry;
import com.inventory.enums.InquiryStatus;
import com.inventory.repository.InquiryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InquiryService {

    private final InquiryRepository inquiryRepository;

    public List<InquiryResponse> getAllInquiries() {
        return inquiryRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public InquiryResponse getInquiryById(Long id) {
        Inquiry inquiry = inquiryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inquiry not found"));
        return toResponse(inquiry);
    }

    public List<InquiryResponse> getInquiriesByStatus(InquiryStatus status) {
        return inquiryRepository.findByStatus(status).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public InquiryResponse createInquiry(InquiryRequest request) {
        Inquiry inquiry = Inquiry.builder()
                .customerName(request.getCustomerName())
                .customerEmail(request.getCustomerEmail())
                .customerPhone(request.getCustomerPhone())
                .message(request.getMessage())
                .status(InquiryStatus.OPEN)
                .build();

        return toResponse(inquiryRepository.save(inquiry));
    }

    @Transactional
    public InquiryResponse updateInquiry(Long id, InquiryRequest request) {
        Inquiry inquiry = inquiryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inquiry not found"));

        inquiry.setCustomerName(request.getCustomerName());
        inquiry.setCustomerEmail(request.getCustomerEmail());
        inquiry.setCustomerPhone(request.getCustomerPhone());
        inquiry.setMessage(request.getMessage());

        return toResponse(inquiryRepository.save(inquiry));
    }

    @Transactional
    public InquiryResponse updateStatus(Long id, InquiryStatus status) {
        Inquiry inquiry = inquiryRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Inquiry not found"));

        inquiry.setStatus(status);
        return toResponse(inquiryRepository.save(inquiry));
    }

    @Transactional
    public InquiryResponse addNotes(Long id, String notes) {
        Inquiry inquiry = inquiryRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Inquiry not found"));

        inquiry.setNotes(notes);
        return toResponse(inquiryRepository.save(inquiry));
    }

    @Transactional
    public void deleteInquiry(Long id) {
        inquiryRepository.deleteById(id);
    }

    private InquiryResponse toResponse(Inquiry inquiry) {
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
