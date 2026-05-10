package com.pdfgenerator;

import com.pdfgenerator.models.PDFConfig;
import com.pdfgenerator.models.PDFContent;
import com.pdfgenerator.utils.FontCache;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


/**
 * Unit tests for PDF Generator
 */
public class PDFGeneratorTest {
    private PDFGenerator pdfGenerator;
    private PDFConfig config;
    private FontCache fontCache;

    @BeforeEach
    public void setUp() {
        config = new PDFConfig();
        fontCache = new FontCache();
        fontCache.init();
        pdfGenerator = new PDFGenerator(config, fontCache);
    }

    @Test
    public void testPDFGeneratorInitialization() {
        assertNotNull(pdfGenerator);
    }

    @Test
    public void testConfigSettings() {
        config.setTitle("Test PDF");
        config.setAuthor("Test Author");
        config.setCompressContent(true);
        config.setImageQuality(90);

        assertEquals("Test PDF", config.getTitle());
        assertEquals("Test Author", config.getAuthor());
        assertTrue(config.isCompressContent());
        assertEquals(90, config.getImageQuality());
    }

    @Test
    public void testPDFContentCreation() {
        PDFContent content = new PDFContent();
        content.setHeading("Test Heading");
        content.setBodyText("Test body content");
        content.addHyperlink("Google", "https://google.com");

        assertEquals("Test Heading", content.getHeading());
        assertEquals("Test body content", content.getBodyText());
        assertEquals(1, content.getHyperlinks().size());
        assertTrue(content.getHyperlinks().containsKey("Google"));
    }

    @Test
    public void testMetadataHandling() {
        PDFContent content = new PDFContent();
        content.addMetadata("Author", "John Doe");
        content.addMetadata("Company", "Test Company");

        assertEquals(2, content.getMetadata().size());
        assertEquals("John Doe", content.getMetadata().get("Author"));
    }
}
