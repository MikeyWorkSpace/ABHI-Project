package com.pdfgenerator.utils;

import com.itextpdf.io.font.FontProgram;
import com.itextpdf.io.font.FontProgramFactory;
import com.itextpdf.io.font.PdfEncodings;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;

/**
 * Singleton font cache that loads Anek Latin font bytes once at service startup.
 * Templates call createFonts() per-request to get thread-safe PdfFont instances
 * without re-reading font files from disk/classpath.
 */
@Component
public class FontCache {

    private static final Logger logger = LoggerFactory.getLogger(FontCache.class);

    private static final String FONT_BOLD = "/fonts/AnekLatin-SemiBold.ttf";
    private static final String FONT_REGULAR = "/fonts/AnekLatin-Regular.ttf";
    private static final String FALLBACK_FONT_BOLD = "Helvetica-Bold";
    private static final String FALLBACK_FONT_REGULAR = "Helvetica";

    // Cached raw font bytes (immutable, thread-safe)
    private byte[] boldBytes;
    private byte[] regularBytes;
    private boolean fontsAvailable;

    @PostConstruct
    public void init() {
        try {
            try (InputStream boldStream = getClass().getResourceAsStream(FONT_BOLD);
                 InputStream regularStream = getClass().getResourceAsStream(FONT_REGULAR)) {
                if (boldStream == null || regularStream == null) {
                    logger.warn("Anek Latin font files not found in classpath, will use Helvetica fallback");
                    fontsAvailable = false;
                    return;
                }
                boldBytes = boldStream.readAllBytes();
                regularBytes = regularStream.readAllBytes();
                fontsAvailable = true;
                logger.info("✓ Anek Latin font bytes cached at startup ({} bold, {} regular)",
                        boldBytes.length, regularBytes.length);
            }
        } catch (IOException e) {
            logger.error("Failed to cache Anek Latin fonts: {}", e.getMessage());
            fontsAvailable = false;
        }
    }

    /**
     * Create fresh PdfFont instances from cached bytes.
     * Each call returns new PdfFont objects (required for thread safety in iText 7).
     *
     * @return array of [titleFont, headingFont, normalFont, smallFont]
     */
    public PdfFont[] createFonts() {
        if (fontsAvailable) {
            try {
                FontProgram boldProgram = FontProgramFactory.createFont(boldBytes);
                FontProgram regularProgram = FontProgramFactory.createFont(regularBytes);

                PdfFont titleFont = PdfFontFactory.createFont(boldProgram, PdfEncodings.IDENTITY_H,
                        PdfFontFactory.EmbeddingStrategy.PREFER_EMBEDDED);
                PdfFont headingFont = PdfFontFactory.createFont(boldProgram, PdfEncodings.IDENTITY_H,
                        PdfFontFactory.EmbeddingStrategy.PREFER_EMBEDDED);
                PdfFont normalFont = PdfFontFactory.createFont(regularProgram, PdfEncodings.IDENTITY_H,
                        PdfFontFactory.EmbeddingStrategy.PREFER_EMBEDDED);
                PdfFont smallFont = PdfFontFactory.createFont(regularProgram, PdfEncodings.IDENTITY_H,
                        PdfFontFactory.EmbeddingStrategy.PREFER_EMBEDDED);

                return new PdfFont[]{titleFont, headingFont, normalFont, smallFont};
            } catch (IOException e) {
                logger.error("Failed to create PdfFont from cached bytes, falling back: {}", e.getMessage());
            }
        }
        return createFallbackFonts();
    }

    private PdfFont[] createFallbackFonts() {
        try {
            PdfFont bold = PdfFontFactory.createFont(FALLBACK_FONT_BOLD);
            PdfFont regular = PdfFontFactory.createFont(FALLBACK_FONT_REGULAR);
            logger.info("Using Helvetica fallback fonts");
            return new PdfFont[]{bold, bold, regular, regular};
        } catch (IOException e) {
            logger.error("Failed to load fallback fonts: {}", e.getMessage());
            try {
                PdfFont def = PdfFontFactory.createFont();
                return new PdfFont[]{def, def, def, def};
            } catch (IOException ex) {
                logger.error("Critical: Could not load any fonts", ex);
                return new PdfFont[4]; // nulls — templates handle null fonts
            }
        }
    }

    public boolean isFontsAvailable() {
        return fontsAvailable;
    }
}
