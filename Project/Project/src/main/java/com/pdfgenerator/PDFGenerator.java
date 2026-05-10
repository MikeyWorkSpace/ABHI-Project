package com.pdfgenerator;

import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.WriterProperties;
import com.itextpdf.layout.Document;
import com.pdfgenerator.models.PDFConfig;
import com.pdfgenerator.models.PDFContent;
import com.pdfgenerator.templates.GroupActiveSecureTemplate;
import com.pdfgenerator.templates.InsuranceCertificateTemplate;
import com.pdfgenerator.utils.FontCache;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

/**
 * Main PDF Generator for Insurance Certificate template
 * Handles PDF creation with compression, metadata, and template rendering
 */
public class PDFGenerator {
    private static final Logger logger = LoggerFactory.getLogger(PDFGenerator.class);
    private final PDFConfig config;
    private final FontCache fontCache;

    public PDFGenerator(PDFConfig config, FontCache fontCache) {
        this.config = config != null ? config : new PDFConfig();
        this.fontCache = fontCache;
    }





    /**
     * Generate PDF using Insurance Certificate template
     */
    public void generateInsuranceCertificatePDF(PDFContent content, String outputPath) throws IOException {
        generateUsingTemplate(content, outputPath, false);
    }

    /**
     * Generate PDF using Group Active Secure template
     */
    public void generateGroupActiveSecurePDF(PDFContent content, String outputPath) throws IOException {
        generateUsingTemplate(content, outputPath, true);
    }

    private void generateUsingTemplate(PDFContent content, String outputPath, boolean groupActiveSecure) throws IOException {
        try {
            WriterProperties writerProperties = new WriterProperties();
            
            if (config.isCompressContent()) {
                writerProperties.setCompressionLevel(9);
            }

            PdfWriter writer = new PdfWriter(outputPath, writerProperties);
            PdfDocument pdfDoc = new PdfDocument(writer);
            
            // Set document metadata
            pdfDoc.getDocumentInfo()
                    .setTitle(config.getTitle())
                    .setAuthor(config.getAuthor())
                    .setSubject(config.getSubject());

            Document document = new Document(pdfDoc, PageSize.A4);
            document.setMargins(15, 15, 15, 15);

            if (groupActiveSecure) {
                GroupActiveSecureTemplate template = new GroupActiveSecureTemplate(config, fontCache);
                template.generate(document, content);
            } else {
                InsuranceCertificateTemplate template = new InsuranceCertificateTemplate(config, fontCache);
                template.generate(document, content);
            }

            document.close();
            pdfDoc.close();

            logger.info("✓ {} PDF generated: {}", groupActiveSecure ? "Group Active Secure" : "Insurance certificate", outputPath);
        } catch (IOException e) {
            logger.error("Failed to generate {} PDF: {}", groupActiveSecure ? "Group Active Secure" : "Insurance certificate", outputPath, e);
            throw e;
        }
    }
}
