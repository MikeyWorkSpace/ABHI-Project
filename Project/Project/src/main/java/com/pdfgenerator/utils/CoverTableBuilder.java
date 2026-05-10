package com.pdfgenerator.utils;

import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.UnitValue;
import com.pdfgenerator.models.CoverSection;
import com.pdfgenerator.models.CoverDetail;
import java.util.List;


/**
 * Utility class for building cover section tables
 * Dynamically generates tables based on cover section data
 * Uses TableFormattingConfig for consistent styling with Anek font
 */
public class CoverTableBuilder {

    /**
     * Build a table for a cover section with 3 columns (Sr No, Cover Name, Coverage)
     */
    public static Table buildCoverTable(CoverSection section) {
        return buildCoverTable(section, true, "");
    }

    /**
     * Build a table for a cover section with configurable columns
     * @param section The cover section data
     * @param includeSerialNumber If true, includes Sr No column (3 columns total), otherwise 2 columns
     * @param displayType The display type for the cover section
     */
    public static Table buildCoverTable(CoverSection section, boolean includeSerialNumber, String displayType) {
        Table table;
        
        if (includeSerialNumber) {
            // 3 columns: Sr No, Cover Name, Coverage
            table = new Table(UnitValue.createPercentArray(new float[]{5, 35, 60}))
                    .useAllAvailableWidth();
            
            // Add header row
            table.addCell(TableFormattingConfig.createHeaderCell("Sr No"));
            table.addCell(TableFormattingConfig.createHeaderCell("Cover Name"));
            table.addCell(TableFormattingConfig.createHeaderCell("Coverage"));
            
            // Add data rows - check for flat structure (has coverName) or nested structure (has details)
            if (section.getCoverName() != null && !section.getCoverName().isEmpty()) {
                // Flat structure
                table.addCell(TableFormattingConfig.createDataCell(section.getSno() != null ? section.getSno() : "1"))
                    .setVerticalAlignment(com.itextpdf.layout.properties.VerticalAlignment.MIDDLE);
                table.addCell(TableFormattingConfig.createDataCell(section.getCoverName())
                    .setTextAlignment(com.itextpdf.layout.properties.TextAlignment.LEFT))
                    .setVerticalAlignment(com.itextpdf.layout.properties.VerticalAlignment.MIDDLE);
                table.addCell(TableFormattingConfig.createDataCell(
                    (section.getCoverPart() != null ? section.getCoverPart() : "") + "\n" +
                    (section.getDescription() != null ? section.getDescription() : "") + "\n" +
                    (section.getCoverageLimit() != null ? section.getCoverageLimit() : "")));
            } else if (section.getDetails() != null) {
                // Nested structure
                for (CoverDetail detail : section.getDetails()) {
                    table.addCell(TableFormattingConfig.createDataCell(detail.getSno()))
                        .setVerticalAlignment(com.itextpdf.layout.properties.VerticalAlignment.MIDDLE);
                    table.addCell(TableFormattingConfig.createDataCell(detail.getCoverName())
                        .setTextAlignment(com.itextpdf.layout.properties.TextAlignment.LEFT))
                        .setVerticalAlignment(com.itextpdf.layout.properties.VerticalAlignment.MIDDLE);
                    table.addCell(TableFormattingConfig.createDataCell(
                        (detail.getCoverPart() != null ? detail.getCoverPart() : "") + "\n" +
                        (detail.getDescription() != null ? detail.getDescription() : "") + "\n" +
                        (detail.getCoverageLimit() != null ? detail.getCoverageLimit() : "")));
                }
            }
        } else {
            // 2 columns: Cover Name, Coverage
            table = new Table(UnitValue.createPercentArray(new float[]{40, 60}))
                    .useAllAvailableWidth();
            
            // Add header row
            table.addCell(TableFormattingConfig.createHeaderCell(displayType + " Cover"));
            table.addCell(TableFormattingConfig.createHeaderCell("Coverage"));
            
            // Add data rows - check for flat structure (has coverName) or nested structure (has details)
            if (section.getCoverName() != null && !section.getCoverName().isEmpty()) {
                // Flat structure
                table.addCell(TableFormattingConfig.createDataCell(section.getCoverName())
                    .setTextAlignment(com.itextpdf.layout.properties.TextAlignment.LEFT))
                    .setVerticalAlignment(com.itextpdf.layout.properties.VerticalAlignment.MIDDLE);
                table.addCell(TableFormattingConfig.createDataCell(
                    (section.getCoverPart() != null ? section.getCoverPart() : "") + "\n" +
                    (section.getDescription() != null ? section.getDescription() : "") + "\n" +
                    (section.getCoverageLimit() != null ? section.getCoverageLimit() : "")));
            } else if (section.getDetails() != null) {
                // Nested structure
                for (CoverDetail detail : section.getDetails()) {
                    table.addCell(TableFormattingConfig.createDataCell(detail.getCoverName())
                        .setTextAlignment(com.itextpdf.layout.properties.TextAlignment.LEFT))
                        .setVerticalAlignment(com.itextpdf.layout.properties.VerticalAlignment.MIDDLE);
                    table.addCell(TableFormattingConfig.createDataCell(
                        (detail.getCoverPart() != null ? detail.getCoverPart() : "") + "\n" +
                        (detail.getDescription() != null ? detail.getDescription() : "") + "\n" +
                        (detail.getCoverageLimit() != null ? detail.getCoverageLimit() : "")));
                }
            }
        }

        return table;
    }

    /**
     * Build a single combined table from multiple cover sections
     * @param sections List of cover sections
     * @param includeSerialNumber If true, includes Sr No column (3 columns total), otherwise 2 columns
     * @param displayType The display type for the cover section
     */
    public static Table buildCoverTable(List<CoverSection> sections, boolean includeSerialNumber, String displayType) {
        Table table;

        if (includeSerialNumber) {
            table = new Table(UnitValue.createPercentArray(new float[]{5, 35, 60}))
                    .useAllAvailableWidth();

            table.addCell(TableFormattingConfig.createHeaderCell("Sr No"));
            table.addCell(TableFormattingConfig.createHeaderCell("Cover Name"));
            table.addCell(TableFormattingConfig.createHeaderCell("Coverage"));
        } else {
            table = new Table(UnitValue.createPercentArray(new float[]{40, 60}))
                    .useAllAvailableWidth().setMarginBottom(5);

            table.addCell(TableFormattingConfig.createHeaderCell(displayType + " Cover"));
            table.addCell(TableFormattingConfig.createHeaderCell("Coverage"));
        }

        if (sections != null) {
            for (CoverSection section : sections) {
                addRowsForSection(table, section, includeSerialNumber);
            }
        }

        return table;
    }

    private static void addRowsForSection(Table table, CoverSection section, boolean includeSerialNumber) {
        if (section == null) {
            return;
        }

        if (includeSerialNumber) {
            if (section.getCoverName() != null && !section.getCoverName().isEmpty()) {
                table.addCell(TableFormattingConfig.createDataCell(section.getSno() != null ? section.getSno() : "1"))
                        .setVerticalAlignment(com.itextpdf.layout.properties.VerticalAlignment.MIDDLE);
                table.addCell(TableFormattingConfig.createDataCell(section.getCoverName())
                        .setTextAlignment(com.itextpdf.layout.properties.TextAlignment.LEFT))
                        .setVerticalAlignment(com.itextpdf.layout.properties.VerticalAlignment.MIDDLE);
                table.addCell(TableFormattingConfig.createDataCell(
                    (section.getCoverPart() != null ? section.getCoverPart() : "") + "\n" +
                        (section.getDescription() != null ? section.getDescription() : "") + "\n" +
                                (section.getCoverageLimit() != null ? section.getCoverageLimit() : "")));
            } else if (section.getDetails() != null) {
                for (CoverDetail detail : section.getDetails()) {
                    table.addCell(TableFormattingConfig.createDataCell(detail.getSno()))
                            .setVerticalAlignment(com.itextpdf.layout.properties.VerticalAlignment.MIDDLE);
                    table.addCell(TableFormattingConfig.createDataCell(detail.getCoverName())
                            .setTextAlignment(com.itextpdf.layout.properties.TextAlignment.LEFT))
                            .setVerticalAlignment(com.itextpdf.layout.properties.VerticalAlignment.MIDDLE);
                    table.addCell(TableFormattingConfig.createDataCell(
                            (detail.getCoverPart() != null ? detail.getCoverPart() : "") + "\n" +
                                    (detail.getDescription() != null ? detail.getDescription() : "") + "\n" +
                                    (detail.getCoverageLimit() != null ? detail.getCoverageLimit() : "")));
                }
            }
        } else {
            if (section.getCoverName() != null && !section.getCoverName().isEmpty()) {
                table.addCell(TableFormattingConfig.createDataCell(section.getCoverName())
                        .setTextAlignment(com.itextpdf.layout.properties.TextAlignment.LEFT))
                        .setVerticalAlignment(com.itextpdf.layout.properties.VerticalAlignment.MIDDLE);
                table.addCell(TableFormattingConfig.createDataCell(
                        (section.getCoverPart() != null ? section.getCoverPart() : "") + "\n" +
                        (section.getDescription() != null ? section.getDescription() : "") + "\n" +
                                (section.getCoverageLimit() != null ? section.getCoverageLimit() : "")));
            } else if (section.getDetails() != null) {
                for (CoverDetail detail : section.getDetails()) {
                    table.addCell(TableFormattingConfig.createDataCell(detail.getCoverName())
                            .setTextAlignment(com.itextpdf.layout.properties.TextAlignment.LEFT))
                            .setVerticalAlignment(com.itextpdf.layout.properties.VerticalAlignment.MIDDLE);
                    table.addCell(TableFormattingConfig.createDataCell(
                            (detail.getCoverPart() != null ? detail.getCoverPart() : "") + "\n" +
                                    (detail.getDescription() != null ? detail.getDescription() : "") + "\n" +
                                    (detail.getCoverageLimit() != null ? detail.getCoverageLimit() : "")));
                }
            }
        }
    }

    /**
     * Build an extended table with dynamic attribute columns
     */
    public static Table buildExtendedCoverTable(CoverSection section) {
        // Collect all unique attribute keys from all details
        java.util.Set<String> allAttributeKeys = new java.util.LinkedHashSet<>();
        if (section.getDetails() != null) {
            for (CoverDetail detail : section.getDetails()) {
                if (detail.getAttributes() != null) {
                    allAttributeKeys.addAll(detail.getAttributes().keySet());
                }
            }
        }

        // Create table with dynamic columns: Cover Name, Coverage Limit, Description, + attribute columns
        float[] columnWidths = new float[3 + allAttributeKeys.size()];
        columnWidths[0] = 25;  // Cover Name
        columnWidths[1] = 20;  // Coverage Limit
        columnWidths[2] = 25;  // Description
        for (int i = 3; i < columnWidths.length; i++) {
            columnWidths[i] = 30f / allAttributeKeys.size();  // Distribute remaining width
        }

        Table table = new Table(UnitValue.createPercentArray(columnWidths))
                .useAllAvailableWidth();

        // Add headers
        table.addCell(TableFormattingConfig.createHeaderCell("Cover Name"));
        table.addCell(TableFormattingConfig.createHeaderCell("Coverage Limit"));
        table.addCell(TableFormattingConfig.createHeaderCell("Description"));
        for (String attrKey : allAttributeKeys) {
            table.addCell(TableFormattingConfig.createHeaderCell(attrKey));
        }

        // Add data rows
        if (section.getDetails() != null) {
            for (CoverDetail detail : section.getDetails()) {
                table.addCell(TableFormattingConfig.createDataCell(detail.getCoverName()));
                table.addCell(TableFormattingConfig.createDataCell(detail.getCoverageLimit()));
                table.addCell(TableFormattingConfig.createDataCell(detail.getDescription() != null ? detail.getDescription() : ""));
                table.addCell(TableFormattingConfig.createDataCell(detail.getCoverPart() != null ? detail.getCoverPart() : ""));
                
                // Add attribute values
                for (String attrKey : allAttributeKeys) {
                    Object attrValue = detail.getAttributes() != null ? 
                        detail.getAttributes().get(attrKey) : null;
                    table.addCell(TableFormattingConfig.createDataCell(attrValue != null ? attrValue.toString() : ""));
                }
            }
        }

        return TableFormattingConfig.applyStandardTableFormatting(table);
    }

    /**
     * Add attributes as a nested row (spans all columns)
     */
    // private static void addAttributesRow(Table table, Map<String, Object> attributes) {
    //     StringBuilder attributeText = new StringBuilder();
        
    //     attributes.forEach((key, value) -> {
    //         if (attributeText.length() > 0) {
    //             attributeText.append(" | ");
    //         }
    //         attributeText.append(key).append(": ").append(value != null ? value.toString() : "");
    //     });

    //     if (attributeText.length() > 0) {
    //         table.addCell(TableFormattingConfig.createAttributeCell(attributeText.toString(), 3));
    //     }
    // }
}
