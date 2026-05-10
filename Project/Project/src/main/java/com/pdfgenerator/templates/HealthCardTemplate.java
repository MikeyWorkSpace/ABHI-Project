package com.pdfgenerator.templates;


import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.pdfgenerator.models.PDFContent;
import com.pdfgenerator.models.PDFConfig;
import java.io.IOException;

public class HealthCardTemplate {
    private PDFConfig config;

    public HealthCardTemplate(PDFConfig config) {
        this.config = config;
    }

    /**
     * Generates a health card PDF programmatically using iText layout elements.
     * @param document The iText Document for writing content.
     * @param content The dynamic content to add.
     * @throws IOException if content rendering fails
     */
    public void generate(Document document, PDFContent content) throws IOException {
        // Two-part health card: left and right, each with a border
        com.itextpdf.layout.element.Table mainTable = new com.itextpdf.layout.element.Table(new float[]{1, 1});
        mainTable.setWidth(100);

        // Left part (example: personal details)
        com.itextpdf.layout.element.Table leftTable = new com.itextpdf.layout.element.Table(1);
        leftTable.setWidth(100);
        leftTable.setBorder(new com.itextpdf.layout.borders.SolidBorder(1));
        leftTable.addCell(new Paragraph("Left Section").setBold());
        // Example: Add some details (customize as needed)
        if (content.getMetadata() != null) {
            content.getMetadata().forEach((k, v) -> {
                leftTable.addCell(new Paragraph(k + ": " + v));
            });
        }

        // Right part (example: policy or other details)
        com.itextpdf.layout.element.Table rightTable = new com.itextpdf.layout.element.Table(1);
        rightTable.setWidth(100);
        rightTable.setBorder(new com.itextpdf.layout.borders.SolidBorder(1));
        rightTable.addCell(new Paragraph("Right Section").setBold());
        // Example: Add body text or other info
        if (content.getBodyText() != null && !content.getBodyText().isEmpty()) {
            rightTable.addCell(new Paragraph(content.getBodyText()));
        } else {
            rightTable.addCell(new Paragraph("No details provided."));
        }

        // Add both parts to the main table
        mainTable.addCell(leftTable);
        mainTable.addCell(rightTable);

        document.add(mainTable);
    }
}
