package com.pdfgenerator.utils;

import com.itextpdf.kernel.colors.Color;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.element.AreaBreak;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import com.itextpdf.layout.renderer.DocumentRenderer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.util.Properties;

/**
 * Reusable text-based footer builder for PDF templates.
 * Footer content is loaded from a properties file so it can be
 * edited in Notepad without code changes.
 */
public class TextFooterBuilder {

    private static final Logger logger = LoggerFactory.getLogger(TextFooterBuilder.class);

    private static final Color DARK_GRAY = new DeviceRgb(80, 80, 80);
    private static final Color BODY_GRAY = new DeviceRgb(110, 110, 110);
    private static final Color BG_COLOR = new DeviceRgb(245, 245, 245);

    /**
     * Add a text-based footer on the last page of the document.
     *
     * @param document           the iText Document
     * @param propertiesFileName the classpath resource name, e.g. "footer-content-insurance.properties"
     */
    public static void addTextFooterOnLastPage(Document document, String propertiesFileName) {
        try {
            Properties footerProps = new Properties();
            try (InputStream is = TextFooterBuilder.class.getResourceAsStream("/" + propertiesFileName)) {
                if (is != null) {
                    footerProps.load(is);
                } else {
                    logger.warn("{} not found, using defaults", propertiesFileName);
                }
            }

            float footerHeight = 75;

            // Get current rendering position
            DocumentRenderer renderer = (DocumentRenderer) document.getRenderer();
            float currentY = renderer.getCurrentArea().getBBox().getTop();
            float bottomMargin = document.getBottomMargin();
            float availableSpace = currentY - bottomMargin;
            float requiredSpace = footerHeight + 20;

            if (availableSpace < requiredSpace) {
                document.add(new AreaBreak());
                renderer = (DocumentRenderer) document.getRenderer();
                currentY = renderer.getCurrentArea().getBBox().getTop();
            }

            // Push footer to bottom of page
            float spacingNeeded = currentY - bottomMargin - footerHeight - 10;
            if (spacingNeeded > 10) {
                document.add(new Paragraph("").setHeight(spacingNeeded).setMargin(0).setPadding(0));
            }

            // 2-column table: left = company info, right = registered office
            Table footerTable = new Table(UnitValue.createPercentArray(new float[]{60, 40}))
                    .useAllAvailableWidth()
                    .setBorder(Border.NO_BORDER)
                    .setBorderTop(Border.NO_BORDER)
                    .setBorderBottom(Border.NO_BORDER)
                    .setBorderLeft(Border.NO_BORDER)
                    .setBorderRight(Border.NO_BORDER)
                    .setMargin(0)
                    .setPadding(0);

            // Left cell
            Cell leftCell = new Cell()
                    .setBorder(Border.NO_BORDER)
                    .setBorderTop(Border.NO_BORDER)
                    .setBorderBottom(Border.NO_BORDER)
                    .setBorderLeft(Border.NO_BORDER)
                    .setBorderRight(Border.NO_BORDER)
                    .setPaddingTop(5).setPaddingLeft(10)
                    .setBackgroundColor(BG_COLOR);
            leftCell.add(TextFormattingConfig.formatTableHeaderText(
                    footerProps.getProperty("footer.left.heading", "Aditya Birla Health Insurance Co. Limited"))
                    .setFontSize(TextFormattingConfig.SMALL_SIZE).setFontColor(DARK_GRAY).setMultipliedLeading(1.0f));
            for (int i = 1; i <= 6; i++) {
                String line = footerProps.getProperty("footer.left.line" + i, "");
                if (!line.isEmpty()) {
                    leftCell.add(TextFormattingConfig.createFooterText(line)
                            .setFontSize(TextFormattingConfig.EXTRA_SMALL_SIZE).setFontColor(BODY_GRAY)
                            .setTextAlignment(TextAlignment.LEFT).setMultipliedLeading(1.0f));
                }
            }

            // Right cell
            Cell rightCell = new Cell()
                    .setBorder(Border.NO_BORDER)
                    .setBorderTop(Border.NO_BORDER)
                    .setBorderBottom(Border.NO_BORDER)
                    .setBorderLeft(Border.NO_BORDER)
                    .setBorderRight(Border.NO_BORDER)
                    .setPaddingTop(5).setPaddingLeft(30)
                    .setBackgroundColor(BG_COLOR);
            rightCell.add(TextFormattingConfig.formatTableHeaderText(
                    footerProps.getProperty("footer.right.heading", "Registered Office:"))
                    .setFontSize(TextFormattingConfig.SMALL_SIZE).setFontColor(DARK_GRAY).setMultipliedLeading(1.0f));
            for (int i = 1; i <= 4; i++) {
                String line = footerProps.getProperty("footer.right.line" + i, "");
                if (!line.isEmpty()) {
                    rightCell.add(TextFormattingConfig.createFooterText(line)
                            .setFontSize(TextFormattingConfig.SMALL_SIZE).setFontColor(BODY_GRAY)
                            .setTextAlignment(TextAlignment.LEFT).setMultipliedLeading(1.0f));
                }
            }

            footerTable.addCell(leftCell);
            footerTable.addCell(rightCell);
            document.add(footerTable);

            logger.info("✓ Text footer added on last page");
        } catch (Exception e) {
            logger.warn("Failed to add text footer: {}", e.getMessage());
        }
    }
}
