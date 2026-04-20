package com.inventory.repository;

import com.inventory.entity.Quotation;
import com.inventory.enums.QuotationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuotationRepository extends JpaRepository<Quotation, Long> {
    List<Quotation> findByStatus(QuotationStatus status);
    List<Quotation> findByCustomerNameContainingIgnoreCase(String customerName);
}
