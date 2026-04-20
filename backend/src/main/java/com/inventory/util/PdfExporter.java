package com.inventory.util;

import com.inventory.entity.Product;
import com.itextpdf.kernel.colors.Color;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
@Slf4j
public class PdfExporter {

    private static final Color HEADER_BG = new DeviceRgb(51, 51, 51);
    private static final Color HEADER_TEXT = new DeviceRgb(255, 255, 255);
    private static final Color LOW_STOCK_BG = new DeviceRgb(255, 230, 230);

    public byte[] exportInventoryReport(List<Product> products) {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            PdfWriter writer = new PdfWriter(out);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            document.add(new Paragraph("Inventory Report")
                    .setFontSize(18)
                    .setBold()
                    .setTextAlignment(TextAlignment.CENTER));

            document.add(new Paragraph("Generated: " + LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE))
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontSize(10));

            document.add(new Paragraph("\n"));

            float[] columnWidths = {1, 4, 2, 2, 2, 2, 2};
            Table table = new Table(UnitValue.createPercentArray(columnWidths));
            table.setWidth(UnitValue.createPercentValue(100));

            addTableHeader(table, new String[]{"ID", "Name", "SKU", "Price", "Qty", "Category", "Min Stock"});

            for (Product product : products) {
                boolean isLowStock = product.isLowStock();
                
                table.addCell(createStyledCell(String.valueOf(product.getId()), isLowStock));
                table.addCell(createStyledCell(product.getName(), isLowStock));
                table.addCell(createStyledCell(product.getSku(), isLowStock));
                table.addCell(createStyledCell(product.getPrice().toString(), isLowStock));
                table.addCell(createStyledCell(String.valueOf(product.getQuantity()), isLowStock));
                table.addCell(createStyledCell(product.getCategory() != null ? product.getCategory() : "N/A", isLowStock));
                table.addCell(createStyledCell(String.valueOf(product.getMinStockLevel()), isLowStock));
            }

            document.add(table);
            document.close();

            return out.toByteArray();
        } catch (Exception e) {
            log.error("Error exporting inventory report to PDF", e);
            throw new RuntimeException("Failed to export PDF", e);
        }
    }

    public byte[] exportLowStockReport(List<Product> products) {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            PdfWriter writer = new PdfWriter(out);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            document.add(new Paragraph("Low Stock Report")
                    .setFontSize(18)
                    .setBold()
                    .setTextAlignment(TextAlignment.CENTER));

            document.add(new Paragraph("Generated: " + LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE))
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontSize(10));

            document.add(new Paragraph("\n"));

            if (products.isEmpty()) {
                document.add(new Paragraph("No low stock items found.")
                        .setTextAlignment(TextAlignment.CENTER));
            } else {
                document.add(new Paragraph("Total low stock items: " + products.size())
                        .setBold());
                document.add(new Paragraph("\n"));

                float[] columnWidths = {1, 4, 2, 2, 2, 2};
                Table table = new Table(UnitValue.createPercentArray(columnWidths));
                table.setWidth(UnitValue.createPercentValue(100));

                addTableHeader(table, new String[]{"ID", "Name", "SKU", "Current Qty", "Min Level", "Shortage"});

                for (Product product : products) {
                    int shortage = product.getMinStockLevel() - product.getQuantity();
                    table.addCell(new Cell().add(new Paragraph(String.valueOf(product.getId()))));
                    table.addCell(new Cell().add(new Paragraph(product.getName())));
                    table.addCell(new Cell().add(new Paragraph(product.getSku())));
                    table.addCell(new Cell().add(new Paragraph(String.valueOf(product.getQuantity()))));
                    table.addCell(new Cell().add(new Paragraph(String.valueOf(product.getMinStockLevel()))));
                    table.addCell(new Cell().add(new Paragraph(String.valueOf(shortage))));
                }

                document.add(table);
            }

            document.close();

            return out.toByteArray();
        } catch (Exception e) {
            log.error("Error exporting low stock report to PDF", e);
            throw new RuntimeException("Failed to export PDF", e);
        }
    }

    private Cell createStyledCell(String text, boolean isLowStock) {
        Cell cell = new Cell().add(new Paragraph(text != null ? text : ""));
        if (isLowStock) {
            cell.setBackgroundColor(LOW_STOCK_BG);
        }
        return cell;
    }

    private void addTableHeader(Table table, String[] headers) {
        for (String header : headers) {
            Cell cell = new Cell().add(new Paragraph(header).setBold());
            cell.setBackgroundColor(HEADER_BG);
            cell.setFontColor(HEADER_TEXT);
            cell.setTextAlignment(TextAlignment.CENTER);
            table.addHeaderCell(cell);
        }
    }
}
