package com.inventory.util;

import com.inventory.entity.Product;
import com.inventory.entity.StockMovement;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
@Slf4j
public class CsvExporter {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public byte[] exportProducts(List<Product> products) {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream();
             OutputStreamWriter writer = new OutputStreamWriter(out, StandardCharsets.UTF_8);
             CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT.withHeader(
                     "ID", "Name", "SKU", "Price", "Quantity", "Category", "Min Stock Level", "Low Stock", "Created At"
             ))) {

            for (Product product : products) {
                printer.printRecord(
                        product.getId(),
                        product.getName(),
                        product.getSku(),
                        product.getPrice(),
                        product.getQuantity(),
                        product.getCategory() != null ? product.getCategory() : "",
                        product.getMinStockLevel(),
                        product.isLowStock() ? "Yes" : "No",
                        product.getCreatedAt().format(DATE_FORMATTER)
                );
            }

            printer.flush();
            return out.toByteArray();
        } catch (Exception e) {
            log.error("Error exporting products to CSV", e);
            throw new RuntimeException("Failed to export CSV", e);
        }
    }

    public byte[] exportStockMovements(List<StockMovement> movements) {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream();
             OutputStreamWriter writer = new OutputStreamWriter(out, StandardCharsets.UTF_8);
             CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT.withHeader(
                     "ID", "Product ID", "Product Name", "Product SKU", "Type", "Quantity",
                     "Previous Quantity", "New Quantity", "Reference Type", "Reference ID",
                     "Notes", "Created By", "Created At"
             ))) {

            for (StockMovement movement : movements) {
                printer.printRecord(
                        movement.getId(),
                        movement.getProduct().getId(),
                        movement.getProduct().getName(),
                        movement.getProduct().getSku(),
                        movement.getMovementType().name(),
                        movement.getQuantity(),
                        movement.getPreviousQuantity(),
                        movement.getNewQuantity(),
                        movement.getReferenceType() != null ? movement.getReferenceType() : "",
                        movement.getReferenceId() != null ? movement.getReferenceId() : "",
                        movement.getNotes() != null ? movement.getNotes() : "",
                        movement.getCreatedBy() != null ? movement.getCreatedBy().getName() : "",
                        movement.getCreatedAt().format(DATE_FORMATTER)
                );
            }

            printer.flush();
            return out.toByteArray();
        } catch (Exception e) {
            log.error("Error exporting stock movements to CSV", e);
            throw new RuntimeException("Failed to export CSV", e);
        }
    }
}
