package com.inventory.service;

import com.inventory.dto.response.InquiryResponse;
import com.inventory.dto.response.OrderResponse;
import com.inventory.dto.response.ProductResponse;
import com.inventory.dto.response.StockMovementResponse;
import com.inventory.entity.Order;
import com.inventory.entity.Product;
import com.inventory.entity.StockMovement;
import com.inventory.enums.OrderStatus;
import com.inventory.enums.StockMovementType;
import com.inventory.repository.OrderRepository;
import com.inventory.repository.ProductRepository;
import com.inventory.repository.StockMovementRepository;
import com.inventory.util.CsvExporter;
import com.inventory.util.PdfExporter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final StockMovementRepository stockMovementRepository;
    private final CsvExporter csvExporter;
    private final PdfExporter pdfExporter;

    public Map<String, Object> getInventoryValueReport() {
        List<Product> products = productRepository.findAll();

        BigDecimal totalValue = products.stream()
                .map(p -> p.getPrice().multiply(new BigDecimal(p.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal lowStockValue = products.stream()
                .filter(Product::isLowStock)
                .map(p -> p.getPrice().multiply(new BigDecimal(p.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Object> report = new HashMap<>();
        report.put("totalValue", totalValue);
        report.put("lowStockValue", lowStockValue);
        report.put("totalProducts", products.size());
        report.put("lowStockProducts", products.stream().filter(Product::isLowStock).count());
        report.put("products", products.stream().map(ProductResponse::fromEntity).collect(Collectors.toList()));

        return report;
    }

    public Map<String, Object> getLowStockReport() {
        List<Product> lowStockProducts = productRepository.findLowStockProducts();

        Map<String, Object> report = new HashMap<>();
        report.put("count", lowStockProducts.size());
        report.put("products", lowStockProducts.stream().map(ProductResponse::fromEntity).collect(Collectors.toList()));
        report.put("generatedAt", LocalDateTime.now());

        return report;
    }

    public Map<String, Object> getStockMovementReport(
            LocalDate startDate,
            LocalDate endDate,
            Long productId) {

        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);

        List<StockMovement> movements;

        if (productId != null) {
            movements = stockMovementRepository.findByProductIdAndCreatedAtBetween(
                    productId, startDateTime, endDateTime);
        } else {
            movements = stockMovementRepository.findByCreatedAtBetween(startDateTime, endDateTime);
        }

        int totalIn = movements.stream()
                .filter(m -> m.getMovementType() == StockMovementType.IN)
                .mapToInt(StockMovement::getQuantity)
                .sum();

        int totalOut = movements.stream()
                .filter(m -> m.getMovementType() == StockMovementType.OUT)
                .mapToInt(StockMovement::getQuantity)
                .sum();

        Map<String, Object> report = new HashMap<>();
        report.put("startDate", startDate);
        report.put("endDate", endDate);
        report.put("totalIn", totalIn);
        report.put("totalOut", totalOut);
        report.put("netChange", totalIn - totalOut);
        report.put("movements", movements.stream().map(StockMovementResponse::fromEntity).collect(Collectors.toList()));

        return report;
    }

    public Map<String, Object> getOrderSummaryReport() {
        List<Order> allOrders = orderRepository.findAll();

        long totalOrders = allOrders.size();
        long pendingOrders = allOrders.stream()
                .filter(o -> o.getStatus() == OrderStatus.PENDING).count();
        long processingOrders = allOrders.stream()
                .filter(o -> o.getStatus() == OrderStatus.PROCESSING).count();
        long completedOrders = allOrders.stream()
                .filter(o -> o.getStatus() == OrderStatus.COMPLETED).count();
        long cancelledOrders = allOrders.stream()
                .filter(o -> o.getStatus() == OrderStatus.CANCELLED).count();

        BigDecimal totalRevenue = allOrders.stream()
                .filter(o -> o.getStatus() == OrderStatus.COMPLETED)
                .map(Order::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal pendingValue = allOrders.stream()
                .filter(o -> o.getStatus() == OrderStatus.PENDING || o.getStatus() == OrderStatus.PROCESSING)
                .map(Order::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Object> report = new HashMap<>();
        report.put("totalOrders", totalOrders);
        report.put("pendingOrders", pendingOrders);
        report.put("processingOrders", processingOrders);
        report.put("completedOrders", completedOrders);
        report.put("cancelledOrders", cancelledOrders);
        report.put("totalRevenue", totalRevenue);
        report.put("pendingValue", pendingValue);
        report.put("orders", allOrders.stream().map(OrderResponse::fromEntity).collect(Collectors.toList()));

        return report;
    }

    public byte[] exportInventoryToCsv() {
        List<Product> products = productRepository.findAll();
        return csvExporter.exportProducts(products);
    }

    public byte[] exportLowStockToCsv() {
        List<Product> products = productRepository.findLowStockProducts();
        return csvExporter.exportProducts(products);
    }

    public byte[] exportStockMovementsToCsv(LocalDate startDate, LocalDate endDate) {
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);
        List<StockMovement> movements = stockMovementRepository.findByCreatedAtBetween(startDateTime, endDateTime);
        return csvExporter.exportStockMovements(movements);
    }

    public byte[] exportInventoryToPdf() {
        List<Product> products = productRepository.findAll();
        return pdfExporter.exportInventoryReport(products);
    }

    public byte[] exportLowStockToPdf() {
        List<Product> products = productRepository.findLowStockProducts();
        return pdfExporter.exportLowStockReport(products);
    }
}
