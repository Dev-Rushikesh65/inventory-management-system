package com.inventory.repository;

import com.inventory.entity.Inquiry;
import com.inventory.enums.InquiryStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InquiryRepository extends JpaRepository<Inquiry, Long> {
    List<Inquiry> findByStatus(InquiryStatus status);
    List<Inquiry> findByCustomerNameContainingIgnoreCase(String customerName);
}
