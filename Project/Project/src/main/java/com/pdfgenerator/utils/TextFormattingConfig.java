package com.pdfgenerator.utils;

import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.properties.TextAlignment;

/**
 * Centralized text formatting configuration for consistent typography
 * across all PDF generation code with Anek Latin font support
 */
public class TextFormattingConfig {

    // Font instances (set via setFonts method)
    private static final ThreadLocal<PdfFont> titleFont = new ThreadLocal<>();
    private static final ThreadLocal<PdfFont> headingFont = new ThreadLocal<>();
    private static final ThreadLocal<PdfFont> normalFont = new ThreadLocal<>();
    private static final ThreadLocal<PdfFont> smallFont = new ThreadLocal<>();

    /**
     * Initialize fonts for text formatting
     * Call this once from the template initialization
     */
    public static void setFonts(PdfFont title, PdfFont heading, PdfFont normal, PdfFont small) {
        titleFont.set(title);
        headingFont.set(heading);
        normalFont.set(normal);
        smallFont.set(small);
    }

    /**
     * Clear thread-local fonts after a generation cycle
     */
    public static void clearFonts() {
        titleFont.remove();
        headingFont.remove();
        normalFont.remove();
        smallFont.remove();
    }

    /**
     * Paragraph sizes
     */
    public static final float TITLE_SIZE = 11f;
    public static final float HEADING_SIZE = 9f;
    public static final float COVER_HEADER_SIZE = 10f;
    public static final float NORMAL_SIZE = 9f;
    public static final float SMALL_SIZE = 7f;
    public static final float EXTRA_SMALL_SIZE = 6f;

    /**
     * Table cell text sizes
     */
    public static final float TABLE_HEADER_SIZE = 9f;
    public static final float TABLE_CELL_SIZE = 9f;
    public static final float TABLE_SMALL_CELL_SIZE = 8f;

    /**
     * Margin sizes (in points)
     */
    public static final float PARAGRAPH_MARGIN_BOTTOM = 0f;
    public static final float PARAGRAPH_MARGIN_TOP = 0f;
    public static final float SECTION_MARGIN_BOTTOM = 0f;
    public static final float FOOTER_MARGIN_BOTTOM = 0f;
    public static final float PARAGRAPH_PADDING = 0f;

    /**
     * Create a title paragraph with Anek font and standard formatting
     */
    public static Paragraph createTitle(String text) {
        Paragraph p = new Paragraph(text != null ? text : "")
                .setFontSize(TITLE_SIZE)
                .setMarginBottom(PARAGRAPH_MARGIN_BOTTOM)
                .setMarginTop(0)
                .setMarginLeft(0)
                .setMarginRight(0)
                .setTextAlignment(TextAlignment.LEFT)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(0)
                .setPaddingRight(0);
        PdfFont currentTitleFont = titleFont.get();
        if (currentTitleFont != null) {
            p.setFont(currentTitleFont);
        }
        return p;
    }

    /**
     * Create a heading paragraph with Anek font and standard formatting
     */
    public static Paragraph createHeading(String text) {
        Paragraph p = new Paragraph(text != null ? text : "")
                .setFontSize(HEADING_SIZE)
                .setMarginBottom(PARAGRAPH_MARGIN_BOTTOM)
                .setMarginTop(0)
                .setMarginLeft(0)
                .setMarginRight(0)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(0)
                .setPaddingRight(0)
                .setTextAlignment(TextAlignment.LEFT);
        PdfFont currentHeadingFont = headingFont.get();
        if (currentHeadingFont != null) {
            p.setFont(currentHeadingFont);
        }
        return p;
    }

    /**
     * Create a normal body paragraph with Anek font and standard formatting
     */
    public static Paragraph createNormal(String text) {
        Paragraph p = new Paragraph(text != null ? text : "")
                .setFontSize(NORMAL_SIZE)
                .setMultipliedLeading(1.0f)
                .setTextAlignment(TextAlignment.LEFT)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(0)
                .setPaddingRight(0)
                .setMarginBottom(PARAGRAPH_MARGIN_BOTTOM)
                .setMarginTop(0)
                .setMarginLeft(0)
                .setMarginRight(0);
        PdfFont currentNormalFont = normalFont.get();
        if (currentNormalFont != null) {
            p.setFont(currentNormalFont);
        }
        return p;
    }

    /**
     * Create a small paragraph with Anek font and standard formatting
     */
    public static Paragraph createSmall(String text) {
        Paragraph p = new Paragraph(text != null ? text : "")
                .setFontSize(SMALL_SIZE)
                .setTextAlignment(TextAlignment.CENTER)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(0)
                .setPaddingRight(0)
                .setMarginBottom(PARAGRAPH_MARGIN_BOTTOM)
                .setMarginTop(0)
                .setMarginLeft(0)
                .setMarginRight(0);
        PdfFont currentSmallFont = smallFont.get();
        if (currentSmallFont != null) {
            p.setFont(currentSmallFont);
        }
        return p;
    }

    /**
     * Create a section header with Anek font and standard formatting
     */
    public static Paragraph createSectionHeader(String text) {
        Paragraph p = new Paragraph(text != null ? text : "")
                .setFontSize(HEADING_SIZE)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(0)
                .setPaddingRight(0)
                .setMarginTop(0)
                .setMarginBottom(PARAGRAPH_MARGIN_BOTTOM)
                .setMarginLeft(0)
                .setMarginRight(0);
        PdfFont currentHeadingFont = headingFont.get();
        if (currentHeadingFont != null) {
            p.setFont(currentHeadingFont);
        }
        return p;
    }

    /**
     * Create a cover header with Anek font and standard formatting
     */
    public static Paragraph createCoverHeader(String text) {
        Paragraph p = new Paragraph(text != null ? text : "")
                .setFontSize(COVER_HEADER_SIZE)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(0)
                .setPaddingRight(0)
                .setMarginTop(0)
                .setMarginBottom(PARAGRAPH_MARGIN_BOTTOM)
                .setMarginLeft(0)
                .setMarginRight(0);
        PdfFont currentHeadingFont = headingFont.get();
        if (currentHeadingFont != null) {
            p.setFont(currentHeadingFont);
        }
        return p;
    }

    /**
     * Create footer text with Anek font and standard formatting
     */
    public static Paragraph createFooterText(String text) {
        Paragraph p = new Paragraph(text != null ? text : "")
                .setFontSize(EXTRA_SMALL_SIZE)
                .setTextAlignment(TextAlignment.CENTER)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(0)
                .setPaddingRight(0)
                .setMarginTop(0)
                .setMarginBottom(PARAGRAPH_MARGIN_BOTTOM)
                .setMarginLeft(0)
                .setMarginRight(0);
        PdfFont currentSmallFont = smallFont.get();
        if (currentSmallFont != null) {
            p.setFont(currentSmallFont);
        }
        return p;
    }

    /**
     * Apply table cell text formatting for headers with Anek font
     */
    public static Paragraph formatTableHeaderText(String text) {
        Paragraph p = new Paragraph(text != null ? text : "")
                .setFontSize(TABLE_HEADER_SIZE)
                .setMultipliedLeading(1.0f)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(0)
                .setPaddingRight(0)
                .setMarginTop(0)
                .setMarginBottom(PARAGRAPH_MARGIN_BOTTOM)
                .setMarginLeft(0)
                .setMarginRight(0);
        PdfFont currentHeadingFont = headingFont.get();
        if (currentHeadingFont != null) {
            p.setFont(currentHeadingFont);
        }
        return p;
    }

    /**
     * Apply table cell text formatting for data cells with Anek font
     */
    public static Paragraph formatTableCellText(String text) {
        Paragraph p = new Paragraph(text != null ? text : "")
                .setFontSize(TABLE_CELL_SIZE)
                .setMultipliedLeading(1.0f)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(0)
                .setPaddingRight(0)
                .setMarginTop(0)
                .setMarginBottom(PARAGRAPH_MARGIN_BOTTOM)
                .setMarginLeft(0)
                .setMarginRight(0);
        PdfFont currentNormalFont = normalFont.get();
        if (currentNormalFont != null) {
            p.setFont(currentNormalFont);
        }
        return p;
    }

    /**
     * Apply table cell text formatting for small cells with Anek font
     */
    public static Paragraph formatTableSmallCellText(String text) {
        Paragraph p = new Paragraph(text != null ? text : "")
                .setFontSize(TABLE_SMALL_CELL_SIZE)
                .setMultipliedLeading(1.0f)
                .setPaddingTop(0)
                .setPaddingBottom(0)
                .setPaddingLeft(0)
                .setPaddingRight(0)
                .setMarginTop(0)
                .setMarginBottom(PARAGRAPH_MARGIN_BOTTOM)
                .setMarginLeft(0)
                .setMarginRight(0);
        PdfFont currentSmallFont = smallFont.get();
        if (currentSmallFont != null) {
            p.setFont(currentSmallFont);
        }
        return p;
    }

    /**
     * Apply italic formatting to paragraph
     */
    public static Paragraph formatItalic(Paragraph paragraph) {
        return paragraph.setItalic();
    }

    /**
     * Apply bold formatting to paragraph
     */
    public static Paragraph formatBold(Paragraph paragraph) {
        return paragraph.setBold();
    }
}
