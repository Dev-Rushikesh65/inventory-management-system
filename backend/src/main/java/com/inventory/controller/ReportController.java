package com.inventory.controller;

import com.inventory.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/inventory-value")
    public ResponseEntity<Map<String, Object>> getInventoryValueReport() {
        return ResponseEntity.ok(reportService.getInventoryValueReport());
    }

    @GetMapping("/low-stock")
    public ResponseEntity<Map<String, Object>> getLowStockReport() {
        return ResponseEntity.ok(reportService.getLowStockReport());
    }

    @GetMapping("/stock-movements")
    public ResponseEntity<Map<String, Object>> getStockMovementReport(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) Long productId) {
        return ResponseEntity.ok(reportService.getStockMovementReport(startDate, endDate, productId));
    }

    @GetMapping("/order-summary")
    public ResponseEntity<Map<String, Object>> getOrderSummaryReport() {
        return ResponseEntity.ok(reportService.getOrderSummaryReport());
    }

    @GetMapping("/export/inventory/csv")
    public ResponseEntity<byte[]> exportInventoryToCsv() {
        byte[] csv = reportService.exportInventoryToCsv();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("text/csv"));
        headers.setContentDispositionFormData("attachment", "inventory_" + LocalDate.now() + ".csv");
        return ResponseEntity.ok().headers(headers).body(csv);
    }

    @GetMapping("/export/low-stock/csv")
    public ResponseEntity<byte[]> exportLowStockToCsv() {
        byte[] csv = reportService.exportLowStockToCsv();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("text/csv"));
        headers.setContentDispositionFormData("attachment", "low_stock_" + LocalDate.now() + ".csv");
        return ResponseEntity.ok().headers(headers).body(csv);
    }

    @GetMapping("/export/movements/csv")
    public ResponseEntity<byte[]> exportMovementsToCsv(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        byte[] csv = reportService.exportStockMovementsToCsv(startDate, endDate);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("text/csv"));
        headers.setContentDispositionFormData("attachment", "stock_movements_" + startDate + "_to_" + endDate + ".csv");
        return ResponseEntity.ok().headers(headers).body(csv);
    }

    @GetMapping("/export/inventory/pdf")
    public ResponseEntity<byte[]> exportInventoryToPdf() {
        byte[] pdf = reportService.exportInventoryToPdf();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "inventory_report_" + LocalDate.now() + ".pdf");
        return ResponseEntity.ok().headers(headers).body(pdf);
    }

    @GetMapping("/export/low-stock/pdf")
    public ResponseEntity<byte[]> exportLowStockToPdf() {
        byte[] pdf = reportService.exportLowStockToPdf();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "low_stock_report_" + LocalDate.now() + ".pdf");
        return ResponseEntity.ok().headers(headers).body(pdf);
    }
}
