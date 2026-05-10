package com.pdfgenerator.utils;

import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.VerticalAlignment;
import com.itextpdf.kernel.font.PdfFont;

/**
 * Centralized table formatting configuration for consistent styling
 * across all table generation with Anek Latin font support
 */
public class TableFormattingConfig {

    // Font instances (set via setFonts method)
    private static final ThreadLocal<PdfFont> headingFont = new ThreadLocal<>();
    private static final ThreadLocal<PdfFont> normalFont = new ThreadLocal<>();

    /**
     * Initialize fonts for table formatting
     * Call this once from the template initialization
     */
    public static void setFonts(PdfFont heading, PdfFont normal) {
        headingFont.set(heading);
        normalFont.set(normal);
    }

    /**
     * Clear thread-local fonts after a generation cycle
     */
    public static void clearFonts() {
        headingFont.remove();
        normalFont.remove();
    }

    /**
     * Table margins
     */
    public static final float TABLE_MARGIN_BOTTOM = 5f;
    public static final float TABLE_MARGIN_TOP = 0f;

    /**
     * Cell padding
     */
    public static final float CELL_PADDING = 0f;
    public static final float HEADER_CELL_PADDING = 0f;
    public static final float ATTRIBUTE_CELL_PADDING = 0f;
    public static final float MARGIN_PADDING = 0f;

    /**
     * Cell background colors
     */
    // public static final DeviceGray HEADER_BACKGROUND_COLOR = new DeviceGray(0.85f);  // Gray background for headers
    // public static final DeviceGray ATTRIBUTE_BACKGROUND_COLOR = new DeviceGray(0.95f);  // Lighter gray for attributes

    /**
     * Apply standard table formatting (margins and spacing)
     */
    public static Table applyStandardTableFormatting(Table table) {
        return table.setMarginTop(0)
        // setMarginBottom(TABLE_MARGIN_BOTTOM)
        //             .setMarginTop(TABLE_MARGIN_TOP)
        //             .setMargin(MARGIN_PADDING)
                    .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setMarginBottom(TABLE_MARGIN_BOTTOM)
                .setMarginLeft(0)
                .setMarginRight(0)
                    .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(3)
                .setPaddingRight(0);
    }

    /**
     * Create and format a standard table header cell with Anek font
     */
    public static Cell createHeaderCell(String text) {
        Paragraph headerParagraph = TextFormattingConfig.formatTableHeaderText(text);
        return new Cell()
                .add(headerParagraph)
                .setTextAlignment(TextAlignment.LEFT)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                // .setBackgroundColor(HEADER_BACKGROUND_COLOR)
                // .setMargin(MARGIN_PADDING)
                .setMarginTop(0)
                .setMarginBottom(0)
                .setMarginLeft(0)
                .setMarginRight(0)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(3)
                .setPaddingRight(0);
    }

    /**
     * Create and format a standard table data cell with Anek font
     */
    public static Cell createDataCell(String text) {
        Paragraph cellParagraph = TextFormattingConfig.formatTableCellText(text);
        return new Cell()
                .add(cellParagraph)
                // .setMargin(MARGIN_PADDING)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setMarginTop(0)
                .setMarginBottom(0)
                .setMarginLeft(0)
                .setMarginRight(0)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(3)
                .setPaddingRight(0);
    }

    /**
     * Create and format a standard table data cell with Anek font (null-safe)
     */
    public static Cell createDataCell(String text, boolean nullable) {
        String displayText = nullable && text == null ? "" : (text != null ? text : "");
        return createDataCell(displayText);
    }

    /**
     * Create and format a table attribute cell that spans multiple columns with Anek font
     */
    public static Cell createAttributeCell(String text, int colSpan) {
        Paragraph attrParagraph = new Paragraph(text != null ? text : "")
                .setFontSize(9)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setItalic()
                .setMarginTop(0)
                .setMarginBottom(0)
                .setMarginLeft(0)
                .setMarginRight(0)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(3)
                .setPaddingRight(0);
        PdfFont currentNormalFont = normalFont.get();
        if (currentNormalFont != null) {
            attrParagraph.setFont(currentNormalFont);
        }
        return new Cell(1, colSpan)
                .add(attrParagraph)
                // .setBackgroundColor(ATTRIBUTE_BACKGROUND_COLOR)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setMarginTop(0)
                .setMarginBottom(0)
                .setMarginLeft(0)
                .setMarginRight(0)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(3)
                .setPaddingRight(0);
    }

    /**
     * Create a cell that spans multiple rows
     */
    public static Cell createRowSpanCell(String text, int rowSpan) {
        Paragraph cellParagraph = TextFormattingConfig.formatTableCellText(text);
        return new Cell(rowSpan, 1)
                .add(cellParagraph)
                .setMarginTop(0)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setMarginBottom(0)
                .setMarginLeft(0)
                .setMarginRight(0)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(3)
                .setPaddingRight(0);
    }

    /**
     * Create a header cell that spans multiple rows
     */
    public static Cell createRowSpanHeaderCell(String text, int rowSpan) {
        Paragraph headerParagraph = TextFormattingConfig.formatTableHeaderText(text);
        return new Cell(rowSpan, 1)
                .add(headerParagraph)
                .setMarginTop(0)
                .setMarginBottom(0)
                .setMarginLeft(0)
                .setMarginRight(0)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(3)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setPaddingRight(0);
    }

    /**
     * Create a cell that spans multiple rows and columns
     */
    public static Cell createMergedCell(String text, int rowSpan, int colSpan) {
        Paragraph cellParagraph = TextFormattingConfig.formatTableCellText(text);
        return new Cell(rowSpan, colSpan)
                .add(cellParagraph)
                .setMarginTop(0)
                .setMarginBottom(0)
                .setMarginLeft(0)
                .setMarginRight(0)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(3)
                .setPaddingRight(0)
                .setVerticalAlignment(VerticalAlignment.MIDDLE);
    }

    /**
     * Create a header cell that spans multiple rows and columns
     */
    public static Cell createMergedHeaderCell(String text, int rowSpan, int colSpan) {
        Paragraph headerParagraph = TextFormattingConfig.formatTableHeaderText(text);
        return new Cell(rowSpan, colSpan)
                .add(headerParagraph)
                .setMarginTop(0)
                .setMarginBottom(0)
                .setMarginLeft(0)
                .setMarginRight(0)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(3)
                .setPaddingRight(0)
                .setVerticalAlignment(VerticalAlignment.MIDDLE);
    }

    /**
     * Create a key-value pair cell row header with Anek font
     */
    public static Cell createKeyValueHeaderCell(String text) {
        Paragraph headerParagraph = TextFormattingConfig.formatTableHeaderText(text);
        return new Cell()
                .add(headerParagraph)
                // .setBackgroundColor(HEADER_BACKGROUND_COLOR)
                .setMarginTop(0)
                .setMarginBottom(0)
                .setMarginLeft(0)
                .setMarginRight(0)
                .setPaddingLeft(3)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingRight(0)
                .setVerticalAlignment(VerticalAlignment.MIDDLE);
    }

    /**
     * Create a key-value pair cell data cell with Anek font
     */
    public static Cell createKeyValueDataCell(String text) {
        Paragraph cellParagraph = TextFormattingConfig.formatTableCellText(text);
        return new Cell()
                .add(cellParagraph)
                .setMarginTop(0)
                .setMarginBottom(0)
                .setMarginLeft(0)
                .setMarginRight(0)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(3)
                .setPaddingRight(0)
                .setVerticalAlignment(VerticalAlignment.MIDDLE);
    }

    /**
     * Create a standard data cell with custom font size and Anek font
     */
    public static Cell createDataCellWithSize(String text, float fontSize) {
        Paragraph cellParagraph = new Paragraph(text != null ? text : "")
                .setFontSize(fontSize)
                .setMarginTop(0)
                .setMarginBottom(0)
                .setMarginLeft(0)
                .setMarginRight(0)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(3)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setPaddingRight(0);
        PdfFont currentNormalFont = normalFont.get();
        if (currentNormalFont != null) {
            cellParagraph.setFont(currentNormalFont);
        }
        return new Cell()
                .add(cellParagraph)
                .setMarginTop(0)
                .setMarginBottom(0)
                .setMarginLeft(0)
                .setMarginRight(0)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(3)
                .setPaddingRight(0)
                .setVerticalAlignment(VerticalAlignment.MIDDLE);
    }

    /**
     * Create a small data cell with Anek font (reduced font size)
     */
    public static Cell createSmallDataCell(String text) {
        Paragraph cellParagraph = TextFormattingConfig.formatTableSmallCellText(text);
        return new Cell()
                .add(cellParagraph)
                .setMarginTop(0)
                .setMarginBottom(0)
                .setMarginLeft(0)
                .setMarginRight(0)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(3)
                .setPaddingRight(0)
                .setVerticalAlignment(VerticalAlignment.MIDDLE);
    }

    // /**
    //  * Get standard header background color
    //  */
    // public static DeviceGray getHeaderBackgroundColor() {
    //     return HEADER_BACKGROUND_COLOR;
    // }

    // /**
    //  * Get standard attribute background color
    //  */
    // public static DeviceGray getAttributeBackgroundColor() {
    //     return ATTRIBUTE_BACKGROUND_COLOR;
    // }
}
