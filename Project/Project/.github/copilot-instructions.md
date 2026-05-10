# AI Coding Agent Instructions

Guidelines for AI agents to be productive in this high-performance PDF Generator codebase.

## Project Structure

```
src/main/java/com/pdfgenerator/
├── PDFGeneratorApplication.java   → Spring Boot entry point for REST API
├── PDFGenerator.java              → Main PDF generation engine with template routing
├── Application.java               → CLI examples (legacy)
├── models/
│   ├── PDFConfig.java            → Configuration (compression, quality, metadata)
│   └── PDFContent.java           → Content model (text, images, links, metadata)
├── templates/
│   ├── InvoiceTemplate.java      → Template 1: Professional invoice layout
│   └── ReportTemplate.java       → Template 2: Business report layout
├── api/
│   ├── PDFGeneratorController.java → REST API endpoints
│   ├── PDFGeneratorRequest.java   → Request DTOs
│   └── PDFApiResponse.java        → Response DTOs
└── utils/
    └── PDFUtility.java           → Image optimization, PDF merging, compression
```

## Architecture Overview

This is a **high-performance PDF generation system** using iText 7 with emphasis on:
- **Compression & Optimization**: Content compression (level 9), image quality control (default 85%), PDF merging
- **Template-based Generation**: Two production-grade templates (Invoice, Report) extensible for custom layouts
- **Rich Content Support**: Embedded images, hyperlinks, PDF merging, and comprehensive metadata

### Key Components

- **PDFGenerator**: Main orchestrator routing to specific templates with WriterProperties optimization
- **InvoiceTemplate**: Professional invoice with company info table, itemized sections, logo support
- **ReportTemplate**: Multi-section report with executive summary, metadata tables, references section, page breaks
- **PDFUtility**: Reusable optimizations: `addOptimizedImage()`, `createHyperlink()`, `mergePDFs()`, `compressPDF()`
- **PDFConfig**: Centralized settings for compression level, image quality, page size, metadata

### Data Flow

1. **Create Content** → PDFContent model (heading, body, image path, links, metadata)
2. **Configure** → PDFConfig (compression toggle, quality, author, etc.)
3. **Generate** → PDFGenerator routes to template, applies optimization via WriterProperties
4. **Output** → Compressed PDF file with embedded images and active hyperlinks

## Development Workflows

### Build & Setup
```bash
# Install dependencies and compile
mvn clean install

# Build JAR for deployment
mvn clean package
```

### Running the REST API Server
```bash
# Development mode with hot reload
mvn spring-boot:run

# Or run the generated JAR
java -jar target/high-performance-pdf-generator-1.0.0.jar

# Custom port
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=9090"
```

### Testing
```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=PDFGeneratorTest
```

### Running CLI Examples (Legacy)
```bash
# Generate sample PDFs via command line
mvn exec:java -Dexec.mainClass="com.pdfgenerator.Application"
```

### API Endpoints
```bash
# Health check
curl http://localhost:8080/api/pdf/health

# Generate invoice PDF
curl -X POST http://localhost:8080/api/pdf/invoice \
  -H "Content-Type: application/json" \
  -d '{"config":{"title":"Invoice"},"content":{"heading":"Invoice #1","bodyText":"Details..."}}' \
  -o invoice.pdf

# Generate report PDF
curl -X POST http://localhost:8080/api/pdf/report \
  -H "Content-Type: application/json" \
  -d '{"config":{"title":"Report"},"content":{"heading":"Q1 Report","bodyText":"..."}}' \
  -o report.pdf
```

## Code Patterns & Conventions

### PDF Generation Pattern (Programmatic)
All templates inherit the same pattern:
```java
PDFConfig config = new PDFConfig();
config.setCompressContent(true);  // Enable compression
PDFContent content = new PDFContent();
content.setHeading("Title");
PDFGenerator gen = new PDFGenerator(config);
gen.generateInvoicePDF(content, "output.pdf");  // or generateReportPDF()
```

### REST API Pattern (HTTP)
POST requests to `/api/pdf/invoice` or `/api/pdf/report` with JSON:
```json
{
  "config": {
    "title": "Document Title",
    "author": "Author Name",
    "compressContent": true,
    "imageQuality": 85
  },
  "content": {
    "heading": "Main Heading",
    "bodyText": "Body content...",
    "hyperlinks": [{"text": "Link", "url": "https://..."}],
    "metadata": [{"key": "Field", "value": "Value"}]
  }
}
```

### Adding Images with Optimization
Use `PDFUtility.addOptimizedImage()` - automatically resizes and respects quality setting:
```java
Image img = PDFUtility.addOptimizedImage("path/to/image.png", 200, 150);
document.add(img);
```

### Hyperlinks in PDFs
Content metadata supports hyperlinks stored as key-value pairs:
```java
content.addHyperlink("Link Text", "https://example.com");
// Templates render in References section (Report) or Links section (Invoice)
```

### Compression Strategy
- **WriterProperties.setCompressionLevel(9)**: Maximum content stream compression
- **Image Quality**: Configurable via `PDFConfig.setImageQuality(0-100)`, default 85
- **Metadata**: Always included; reduces if iText embedded object streams enabled

## Dependencies & Integration Points

### External Libraries
- **iText 7** (7.2.5): Enterprise PDF generation with advanced optimization
- **SLF4J** (1.7.36): Logging framework for tracking operations
- **Apache Commons IO** (2.11.0): File utilities for image handling

### Key Integration Patterns
- **Image Embedding**: Via `ImageDataFactory.create()` supporting PNG, JPG, GIF
- **PDF Merging**: `PDFUtility.mergePDFs()` combines multiple PDFs maintaining structure
- **Metadata**: Document properties set via `pdfDoc.getDocumentInfo()`

## Common Tasks

### Adding a New Template
1. Create class in `src/main/java/com/pdfgenerator/templates/YourTemplate.java`
2. Implement `generate(Document document, PDFContent content)` method
3. Add template routing to `PDFGenerator` (new method like `generateYourTemplatePDF()`)
4. Add unit test in `src/test/java/com/pdfgenerator/PDFGeneratorTest.java`

### Example: Custom Template
```java
public class CustomTemplate {
    private PDFConfig config;
    public CustomTemplate(PDFConfig config) { this.config = config; }
    
    public void generate(Document document, PDFContent content) throws IOException {
        // Add sections, images, links using document.add()
        // Reference templates: InvoiceTemplate, ReportTemplate
    }
}
```

### Debugging
- **Logs**: Check console output (SLF4J configured to stdout)
- **Generated PDFs**: Check `output/` directory for generated files
- **Common Issues**:
  - Missing image file: Handled gracefully with fallback text
  - Invalid hyperlinks: Rendered as plain text in templates
  - Compression failure: Logged as warning, continues with uncompressed output

## File Locations for Key Patterns

- **PDF Configuration**: `src/main/java/com/pdfgenerator/models/PDFConfig.java`
- **Content Models**: `src/main/java/com/pdfgenerator/models/PDFContent.java`
- **Template Examples**: `src/main/java/com/pdfgenerator/templates/`
- **Optimization Utilities**: `src/main/java/com/pdfgenerator/utils/PDFUtility.java`
- **Unit Tests**: `src/test/java/com/pdfgenerator/PDFGeneratorTest.java`
- **Configuration**: `pom.xml` (Maven dependencies, Java version 11)

---

**Last Updated**: February 2026

Update this file when adding new templates, changing compression strategies, or adding integration points.
