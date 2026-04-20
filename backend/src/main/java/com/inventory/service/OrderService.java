package com.inventory.service;

import com.inventory.dto.request.OrderItemRequest;
import com.inventory.dto.request.OrderRequest;
import com.inventory.dto.response.OrderResponse;
import com.inventory.entity.*;
import com.inventory.enums.OrderStatus;
import com.inventory.enums.QuotationStatus;
import com.inventory.enums.StockMovementType;
import com.inventory.repository.*;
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
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;
    private final QuotationRepository quotationRepository;
    private final StockMovementRepository stockMovementRepository;

    private static int counter = 1;

    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return toResponse(order);
    }

    public List<OrderResponse> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public OrderResponse createOrder(OrderRequest request) {
        String orderNumber = generateOrderNumber();

        Order order = Order.builder()
                .orderNumber(orderNumber)
                .customerName(request.getCustomerName())
                .customerEmail(request.getCustomerEmail())
                .customerPhone(request.getCustomerPhone())
                .taxRate(request.getTaxRate())
                .notes(request.getNotes())
                .shippedDate(request.getShippedDate())
                .status(OrderStatus.PENDING)
                .items(new ArrayList<>())
                .build();

        if (request.getItems() != null) {
            for (OrderItemRequest itemRequest : request.getItems()) {
                Product product = productRepository.findById(itemRequest.getProductId())
                        .orElseThrow(() -> new RuntimeException("Product not found: " + itemRequest.getProductId()));

                OrderItem item = OrderItem.builder()
                        .order(order)
                        .product(product)
                        .quantity(itemRequest.getQuantity())
                        .unitPrice(itemRequest.getUnitPrice())
                        .build();

                order.getItems().add(item);
            }
        }

        calculateOrderTotals(order);
        return toResponse(orderRepository.save(order));
    }

    @Transactional
    public OrderResponse createOrderFromQuotation(Long quotationId) {
        Quotation quotation = quotationRepository.findById(quotationId)
                .orElseThrow(() -> new RuntimeException("Quotation not found"));

        if (quotation.getStatus() != QuotationStatus.APPROVED) {
            throw new RuntimeException("Only approved quotations can be converted to orders");
        }

        String orderNumber = generateOrderNumber();

        Order order = Order.builder()
                .orderNumber(orderNumber)
                .quotation(quotation)
                .customerName(quotation.getCustomerName())
                .customerEmail(quotation.getCustomerEmail())
                .customerPhone(quotation.getCustomerPhone())
                .subtotal(quotation.getSubtotal())
                .taxRate(quotation.getTaxRate())
                .taxAmount(quotation.getTaxAmount())
                .total(quotation.getTotal())
                .notes(quotation.getNotes())
                .status(OrderStatus.PENDING)
                .items(new ArrayList<>())
                .build();

        for (QuotationItem qItem : quotation.getItems()) {
            OrderItem oItem = OrderItem.builder()
                    .order(order)
                    .product(qItem.getProduct())
                    .quantity(qItem.getQuantity())
                    .unitPrice(qItem.getUnitPrice())
                    .totalPrice(qItem.getTotalPrice())
                    .build();

            order.getItems().add(oItem);
        }

        Order savedOrder = orderRepository.save(order);

        reduceInventoryForOrder(savedOrder);

        quotation.setStatus(QuotationStatus.APPROVED);
        quotationRepository.save(quotation);

        return toResponse(savedOrder);
    }

    @Transactional
    public OrderResponse updateOrder(Long id, OrderRequest request) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new RuntimeException("Cannot update order that is not in PENDING status");
        }

        order.setCustomerName(request.getCustomerName());
        order.setCustomerEmail(request.getCustomerEmail());
        order.setCustomerPhone(request.getCustomerPhone());
        order.setTaxRate(request.getTaxRate());
        order.setNotes(request.getNotes());

        order.getItems().clear();
        orderItemRepository.deleteByOrderId(id);

        if (request.getItems() != null) {
            for (OrderItemRequest itemRequest : request.getItems()) {
                Product product = productRepository.findById(itemRequest.getProductId())
                        .orElseThrow(() -> new RuntimeException("Product not found: " + itemRequest.getProductId()));

                OrderItem item = OrderItem.builder()
                        .order(order)
                        .product(product)
                        .quantity(itemRequest.getQuantity())
                        .unitPrice(itemRequest.getUnitPrice())
                        .build();

                order.getItems().add(item);
            }
        }

        calculateOrderTotals(order);
        return toResponse(orderRepository.save(order));
    }

    @Transactional
    public OrderResponse updateOrderStatus(Long id, OrderStatus status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);

        if (status == OrderStatus.COMPLETED) {
            order.setCompletedDate(LocalDate.now());
        }

        return toResponse(orderRepository.save(order));
    }

    @Transactional
    public OrderResponse completeOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(OrderStatus.COMPLETED);
        order.setCompletedDate(LocalDate.now());

        return toResponse(orderRepository.save(order));
    }

    @Transactional
    public void deleteOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new RuntimeException("Cannot delete order that is not in PENDING status");
        }

        orderRepository.deleteById(id);
    }

    private String generateOrderNumber() {
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        return "ORD-" + datePart + "-" + String.format("%04d", counter++);
    }

    private void calculateOrderTotals(Order order) {
        BigDecimal subtotal = order.getItems().stream()
                .map(OrderItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal taxAmount = subtotal.multiply(
                order.getTaxRate().divide(new BigDecimal("100"))
        );

        order.setSubtotal(subtotal);
        order.setTaxAmount(taxAmount);
        order.setTotal(subtotal.add(taxAmount));
    }

    private void reduceInventoryForOrder(Order order) {
        for (OrderItem item : order.getItems()) {
            Product product = item.getProduct();
            int previousQuantity = product.getQuantity();
            int newQuantity = previousQuantity - item.getQuantity();

            if (newQuantity < 0) {
                throw new RuntimeException("Insufficient stock for product: " + product.getName());
            }

            product.setQuantity(newQuantity);
            productRepository.save(product);

            StockMovement movement = StockMovement.builder()
                    .product(product)
                    .movementType(StockMovementType.OUT)
                    .quantity(item.getQuantity())
                    .previousQuantity(previousQuantity)
                    .newQuantity(newQuantity)
                    .referenceType("ORDER")
                    .referenceId(order.getId())
                    .notes("Stock reduced for order: " + order.getOrderNumber())
                    .build();

            stockMovementRepository.save(movement);
        }
    }

    private OrderResponse toResponse(Order order) {
        List<OrderResponse.OrderItemResponse> itemResponses = order.getItems().stream()
                .map(item -> OrderResponse.OrderItemResponse.builder()
                        .id(item.getId())
                        .productId(item.getProduct().getId())
                        .productName(item.getProduct().getName())
                        .productSku(item.getProduct().getSku())
                        .quantity(item.getQuantity())
                        .unitPrice(item.getUnitPrice())
                        .totalPrice(item.getTotalPrice())
                        .build())
                .collect(Collectors.toList());

        return OrderResponse.builder()
                .id(order.getId())
                .orderNumber(order.getOrderNumber())
                .customerName(order.getCustomerName())
                .customerEmail(order.getCustomerEmail())
                .customerPhone(order.getCustomerPhone())
                .subtotal(order.getSubtotal())
                .taxRate(order.getTaxRate())
                .taxAmount(order.getTaxAmount())
                .total(order.getTotal())
                .status(order.getStatus())
                .notes(order.getNotes())
                .shippedDate(order.getShippedDate())
                .completedDate(order.getCompletedDate())
                .createdAt(order.getCreatedAt())
                .updatedAt(order.getUpdatedAt())
                .items(itemResponses)
                .build();
    }
}
