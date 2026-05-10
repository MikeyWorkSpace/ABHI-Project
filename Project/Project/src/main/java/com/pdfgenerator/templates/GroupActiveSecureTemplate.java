package com.pdfgenerator.templates;

import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.events.Event;
import com.itextpdf.kernel.events.IEventHandler;
import com.itextpdf.kernel.events.PdfDocumentEvent;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfPage;
import com.itextpdf.kernel.pdf.canvas.PdfCanvas;
import com.itextpdf.layout.Canvas;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.properties.HorizontalAlignment;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import com.pdfgenerator.models.InsuredPersonDetail;
import com.pdfgenerator.models.PDFConfig;
import com.pdfgenerator.models.PDFContent;
import com.pdfgenerator.models.PremiumDetail;
import com.pdfgenerator.models.PremiumCertificate;
import com.pdfgenerator.models.InstrumentDetail;
import com.pdfgenerator.models.CoverSection;
import com.pdfgenerator.utils.CoverTableBuilder;
import com.pdfgenerator.utils.FontCache;
import com.pdfgenerator.utils.TextFormattingConfig;
import com.pdfgenerator.utils.TextFooterBuilder;
import com.pdfgenerator.utils.TableFormattingConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

/**
 * Group Active Secure Template
 * Optimized generator for professional insurance certificate PDFs
 * with policy details, coverage information, and policyholder details.
 */
public class GroupActiveSecureTemplate {

    private static final Logger logger = LoggerFactory.getLogger(GroupActiveSecureTemplate.class);

    // Map of Personal Accident cover codes to their types
    private static final Map<String, String> PA_COVER_CODE_TO_TYPE = new LinkedHashMap<String, String>() {{
        put("PA001", "Base");
        put("PA002", "Base");
        put("PA003", "Optional");
        put("PA004", "Rider");
    }};

    // Map of Critical Illness cover codes to their types
    private static final Map<String, String> CL_COVER_CODE_TO_TYPE = new LinkedHashMap<String, String>() {{
        put("CL001", "Base");
        put("CL002", "Optional");
        put("CL003", "Rider");
    }};

    // Map of Health Cover codes to their types
    private static final Map<String, String> HC_COVER_CODE_TO_TYPE = new LinkedHashMap<String, String>() {{
        put("HC001", "Base");
        put("HC002", "Base");
        put("HC003", "Optional");
        put("HC004", "Waiver");
        put("HC005", "Rider");
    }};

    private PDFConfig config;
    private final FontCache fontCache;
    private PdfFont titleFont;
    private PdfFont headingFont;
    private PdfFont normalFont;
    private PdfFont smallFont;

    public GroupActiveSecureTemplate(PDFConfig config, FontCache fontCache) {
        this.config = config;
        this.fontCache = fontCache;
    }

    /**
     * Generate insurance certificate PDF document start
     */
    public void generate(Document document, PDFContent content) throws IOException {
        try {
            // Create per-request PdfFont instances from cached font bytes
            PdfFont[] fonts = fontCache.createFonts();
            this.titleFont = fonts[0];
            this.headingFont = fonts[1];
            this.normalFont = fonts[2];
            this.smallFont = fonts[3];

            // Initialize formatting configs with fonts
            TextFormattingConfig.setFonts(titleFont, headingFont, normalFont, smallFont);
            TableFormattingConfig.setFonts(headingFont, normalFont);

                // String footerText = "Generated on: " + LocalDate.now() + " | Automated Generated Document";
                String footerText = "Product UIN : ADIHLGP22190V032122";
                document.getPdfDocument().addEventHandler(PdfDocumentEvent.END_PAGE,
                    new FooterEventHandler(footerText));

            // Build document sections
            addHeaderSection(document, content);
            addTitle(document, content);
            addPolicyDetailsSection(document, content);
            addCoverageDetailsSection(document, content);
            addFooterSection(document, content);
            // addFooterImageOnLastPage(document, content.getFooterImagePath());
            addTextFooterOnLastPage(document);
            logger.info("Content: {}", content);
            System.out.println("Content: " + content);

            logger.info("✓ Insurance certificate PDF generated successfully");
        } catch (Exception e) {
            logger.error("Error generating insurance certificate: ", e);
            throw new IOException("Failed to generate insurance certificate: " + e.getMessage(), e);
        } finally {
            TextFormattingConfig.clearFonts();
            TableFormattingConfig.clearFonts();
        }
    }

    /**
     * Add header image if available
     */
    private void addHeaderSection(Document document, PDFContent content) throws IOException {
        // addImage(document, content.getHeaderImagePath(), false);
        addImage(document, "CIS_Header.jpg", false);
    }

    /**
     * Add document title with styling
     */
    private void addTitle(Document document, PDFContent content) {
        Paragraph title = TextFormattingConfig.createTitle("Group Activ Secure - Certificate of Insurance")
                .setFontColor(new com.itextpdf.kernel.colors.DeviceRgb(128, 0, 0));
        document.add(title);
    }

    /**
     * Add policy details, insured members, benefits, and exclusions
     */
    private void addPolicyDetailsSection(Document document, PDFContent content) {
        Map<String, String> metadata = content.getMetadata();

        // System.out.println("Metadata: " + metadata);

        // Policy details table
        Table detailsTable = createTable(4);
        addPolicyDetailRows(detailsTable, metadata);
        document.add(detailsTable);

        // Policy dates table
        Table policyDatesTable = createTable(2);
        addPolicyDateRows(policyDatesTable, metadata);
        document.add(policyDatesTable);

        // Insured member details if available
        if (content.getInsuredPersonDetails() != null && !content.getInsuredPersonDetails().isEmpty()) {
            addInsuredMemberDetails(document, content.getInsuredPersonDetails());
        }

        // Dynamic cover sections - 3 separate tables for PA, CL, and HC
        addPACoverSections(document, content);
        addCLCoverSections(document, content);
        addHCCoverSections(document, content);

        // Grievance redressal
        addGrievanceRedressal(document);

        // Benefits and exclusions
        // addBenefitsSection(document);
        addExclusionsSection(document,metadata);

        // Premium details
        if (content.getPremiumDetails() != null) {
            document.add(TextFormattingConfig.createSectionHeader("Premium Details"));
            Table premiumDetailsTable = createTable(2);

            addPremiumDetailsSection(premiumDetailsTable, content.getPremiumDetails(), document);
            document.add(premiumDetailsTable);
        }

        addPremiumStatic(document);

        addClaimProcess(document);

        // Premium Certificate details
        if (content.getPremiumCertificate() != null) {
            addPremiumCertificateDetailsSection(document, content.getPremiumCertificate(),metadata);
        }

        

        //PED Table
        if (content.getInsuredPersonDetails() != null && !content.getInsuredPersonDetails().isEmpty()) {
            addPEDTable(document, content.getInsuredPersonDetails());
        }

        // Body text
        //addBodyText(document, content);
    }

    /**
     * Create a table with specified column count
     */
    private Table createTable(int columns) {
        float[] widths = new float[columns];
        for (int i = 0; i < columns; i++) {
            widths[i] = 100f / columns;
        }
        return new Table(UnitValue.createPercentArray(widths))
                .useAllAvailableWidth()
                .setMarginBottom(TableFormattingConfig.TABLE_MARGIN_BOTTOM);
    }

    // private Table createDynamicTable(float[] columnWidths) {
    //     return new Table(UnitValue.createPercentArray(columnWidths))
    //             .useAllAvailableWidth()
    //             .setMarginBottom(TableFormattingConfig.TABLE_MARGIN_BOTTOM);
    // }

    /**
     * Add main policy detail rows
     */
    private void addPolicyDetailRows(Table table, Map<String, String> metadata) {
        if (metadata == null) {
            metadata = new java.util.HashMap<>();
        }
        final Map<String, String> safeMetadata = metadata;
        
        addRow(table, "Policy Issuing Office",
                "Unit no 1101 & 1104 11th floor, Unit no 1501& 1502, 15th floor, G Corp Tech Park, Kasarwadavali, Ghodbunder Road, Thane West-400615");
        addRow(table, "Policy Servicing Office",
                "Unit no 1101 & 1104 11th floor, Unit no 1501& 1502, 15th floor, G Corp Tech Park, Kasarwadavali, Ghodbunder Road, Thane West-400615");
        addRow(table, "Master Policy Number", getMetadataValue(safeMetadata, "MasterPolicyNumber"));
        addRow(table, "Certificate Number", getMetadataValue(safeMetadata, "CertificateNumber"));

        // Master Policyholder Name spanning 3 columns
        table.addCell(TableFormattingConfig.createKeyValueHeaderCell("Master Policyholder Name"));
        table.addCell(new Cell(1, 3)
                .add(TextFormattingConfig.formatTableCellText(getMetadataValue(safeMetadata, "PolicyHolderName")))
                .setPaddingLeft(3));

        addRow(table, "Product Name", getMetadataValue(safeMetadata, "ProductName"));
        addRow(table, "Member ID", getMetadataValue(safeMetadata, "MemberId"));

                table.addCell(TableFormattingConfig.createKeyValueHeaderCell("Plan Name"));
        table.addCell(new Cell(1, 3)
                .add(TextFormattingConfig.formatTableCellText(getMetadataValue(safeMetadata, "planName")))
                .setPaddingLeft(3));

        addRow(table, "Name of Proposer and Residential Address of Proposer", getMetadataValue(safeMetadata, "ProposerName")+"\n"+getMetadataValue(safeMetadata, "ProposerAddress"));
        addRow(table, "Unique Identification Number", getMetadataValue(safeMetadata, "UniqueIdentificationNumber"));
        addRow(table, "Mobile Number", getMetadataValue(safeMetadata, "ProposerMobileNumber"));
        addRow(table, "Email ID", getMetadataValue(safeMetadata, "ProposerEmailId"));
    }

    /**
     * Add policy date and period rows
     */
    private void addPolicyDateRows(Table table, Map<String, String> metadata) {
        if (metadata == null) {
            metadata = new java.util.HashMap<>();
        }
        final Map<String, String> safeMetadata = metadata;
        
        addRow(table, "Start Date & Time of Master Policy", getMetadataValue(safeMetadata, "StartDateTimeOfMasterPolicy"));
        addRow(table, "Expiry Date & Time of Master Policy", getMetadataValue(safeMetadata, "EndDateTimeOfMasterPolicy"));
        addRow(table, "Period of Insurance", getMetadataValue(safeMetadata, "PeriodOfInsurance"));
        addRow(table, "Inception Date", getMetadataValue(safeMetadata, "InceptionDate"));
        addRow(table, "End Date", getMetadataValue(safeMetadata, "EndDate"));
        addRow(table, "Coverage Type", getMetadataValue(safeMetadata, "CoverageType"));
        addRow(table, "First Coverage Start Date", getMetadataValue(safeMetadata, "FirstCoverageStartDate"));
    }

    /**
     * Add insured member details table
     */
    private void addInsuredMemberDetails(Document document, List<InsuredPersonDetail> members) {
        document.add(TextFormattingConfig.createSectionHeader("Insured Person Detail"));

        Table memberTable = new Table(UnitValue.createPercentArray(new float[]{20, 10, 5, 20, 15, 10, 10}))
                .useAllAvailableWidth()
                .setMarginBottom(TableFormattingConfig.TABLE_MARGIN_BOTTOM);

        // Add headers
        memberTable.addCell(TableFormattingConfig.createHeaderCell("Insured Person"));
        memberTable.addCell(TableFormattingConfig.createHeaderCell("Date of Birth"));
        memberTable.addCell(TableFormattingConfig.createHeaderCell("Gender"));
        memberTable.addCell(TableFormattingConfig.createHeaderCell("Nominee"));
        memberTable.addCell(TableFormattingConfig.createHeaderCell("Nominee Relationship"));
        memberTable.addCell(TableFormattingConfig.createHeaderCell("Sum Insured"));
        memberTable.addCell(TableFormattingConfig.createHeaderCell("Start Date of First policy with Us"));

        // Add member data
        for (InsuredPersonDetail person : members) {
            memberTable.addCell(TableFormattingConfig.createDataCell(person.getMemberName()));
            memberTable.addCell(TableFormattingConfig.createDataCell(person.getDateOfBirth()));
            memberTable.addCell(TableFormattingConfig.createDataCell(person.getGender()));
            memberTable.addCell(TableFormattingConfig.createDataCell(person.getNominee()));
            memberTable.addCell(TableFormattingConfig.createDataCell(person.getNomineeRelationship()));
            memberTable.addCell(TableFormattingConfig.createDataCell(person.getSumInsured()));
            memberTable.addCell(TableFormattingConfig.createDataCell(person.getStartDateOfFirstPolicyWithUs()));
        }

        document.add(memberTable);
    }

    /**
     * Add benefits section
     */
    // private void addBenefitsSection(Document document) {
    //     Table benefitTable = createTable(2);
    //     benefitTable.addCell(new Cell(1, 2)
    //             .add(TextFormattingConfig.formatTableHeaderText("Benefit Description")));
    //     addRow(benefitTable, "Group Mediclaim", "Refer Coverage Details");
    //     document.add(benefitTable);
    // }

    /**
     * Add exclusions section
     */
    private void addExclusionsSection(Document document, Map<String, String> metadata) {
        Table exclusionTable = createTable(2);
        final Map<String, String> safeMetadata = metadata;
        exclusionTable.addCell(new Cell(1, 2)
                .add(TextFormattingConfig.formatTableHeaderText("Policy Exclusions")));
        addRow(exclusionTable, getMetadataValue(safeMetadata, "planName"), "<As per Quote & Policy Wordings>");
        document.add(exclusionTable);
    }

    /**
     * Add Premium Details section
     */
    private void addPremiumDetailsSection(Table table, PremiumDetail premium, Document document) {
        if (premium == null) {
            return;
        }
        table.addCell(TableFormattingConfig.createHeaderCell("Particulars"));
        table.addCell(TableFormattingConfig.createHeaderCell("Amount"));
        addRow(table, "Net Premium", safeString(premium.getNetPremium()));
        addRow(table, "CGST (9%)", safeString(premium.getCgst()));
        addRow(table, "SGST / UTGST (9%)", safeString(premium.getSgst()));
        addRow(table, "IGST (18%)", safeString(premium.getIgst()));
        addRow(table, "Gross Premium", safeString(premium.getGrossPremium()));
        addRow(table, "Premium Payment Mode", safeString(premium.getPremiumPaymentMode()));
    }

    private void addPremiumStatic(Document document) {
        document.add(TextFormattingConfig.createNormal(
                "GST Registration No.: 27AANCA4062G1ZN      Category: General Insurance        SAC Code: 997133"));

        // document.add(TextFormattingConfig.createNormal(
        //         "We hereby declare that though our aggregate turnover in any preceding financial year from 2017-18 onwards is more than the aggregate turnover notified under sub-rule (4) of rule 48, we are not required to prepare an invoice in terms of the provisions of the said sub-rule"));

        addImage(document, "sign.jpg", 100f, 50f, HorizontalAlignment.RIGHT);
    }

    private void addGrievanceRedressal(Document document) {
            document.add(TextFormattingConfig.createSectionHeader("Grievance Redressal"));

        document.add(TextFormattingConfig.createNormal(
                "In case of a grievance, the Insured Person/ Policyholder can contact Us with the details through our website: https://www.adityabirlacapital.com/healthinsurance Email: mailto:care.healthinsurance@adityabirlacapital.com or Toll Free : 1800 270 7000. Address: Any of Our Branch office or Corporate office. For senior citizens, please contact respective branch office of the Company or mailto: seniorcitizen.healthinsurance@adityabirlacapital.com. The Insured Person can also walk-in and approach the grievance cell at any of Our branches. If in case the Insured Person is not sa with the response, then they can contact Our Head of Customer Service at the following email mailto:carehead.healthinsurance@adityabirlacapital.com. If the Insured Person is still not satisfied with Our redressal, he/she may approach of the Ombudsman offices are provided on Our website and in the Policy.").setFontSize(9));
    }

    

    private void addClaimProcess(Document document) {
        document.add(TextFormattingConfig.createSectionHeader("Claim Process"));
        Table claimProcessTable = new Table(UnitValue.createPercentArray(new float[]{15, 15, 70}))
                .useAllAvailableWidth()
                .setMarginBottom(TableFormattingConfig.TABLE_MARGIN_BOTTOM);
        claimProcessTable.addCell(TableFormattingConfig.createRowSpanCell("Please contact us through any of these Modes", 3));
        addRow(claimProcessTable, "Address for Correspondence", "Unit no 1101 & 1104 11th floor, Unit no 1501& 1502, 15th floor, G Corp Tech\nPark, Kasarwadavali, Ghodbunder Road, Thane West-400615");
        addRow(claimProcessTable, "Contact Number", "1800 270 7000");
        addRow(claimProcessTable, "Email ID", "care.healthinsurance@adityabirlacapital.com");
        
        document.add(claimProcessTable);
}

    private void addPremiumCertificateDetailsSection(Document document, PremiumCertificate certificate, Map<String, String> metadata) {
        document.add(TextFormattingConfig.createSectionHeader("Premium Certificate").setTextAlignment(com.itextpdf.layout.properties.TextAlignment.CENTER));
        final Map<String, String> safeMetadata = metadata;

        document.add(TextFormattingConfig.createNormal("Premium Certificate is for the purpose of deduction under Section 80-(D) of Income Tax (Amendment) Act 1986. This is to certify that " +  getMetadataValue(safeMetadata, "ProposerName") + " paid INR. " + getMetadataValue(safeMetadata, "premiumAmount") + " (In words : " + safeString(certificate.getPremiumAmountInWords()) + ") towards Premium for Health Insurance for the Period from " + getMetadataValue(safeMetadata, "InceptionDate") + " to midnight " + getMetadataValue(safeMetadata, "EndDate") + ".").setFontSize(9));

        // Instrument details table
        List<InstrumentDetail> instruments = certificate.getInstrumentDetails();
        if (instruments != null && !instruments.isEmpty()) {
            Table instrumentTable = new Table(UnitValue.createPercentArray(new float[]{25, 25, 25, 25}))
                    .useAllAvailableWidth()
                    .setMarginBottom(TableFormattingConfig.TABLE_MARGIN_BOTTOM);

            // Add headers
            instrumentTable.addCell(TableFormattingConfig.createHeaderCell("Instrument Number"));
            instrumentTable.addCell(TableFormattingConfig.createHeaderCell("Instrument Date"));
            instrumentTable.addCell(TableFormattingConfig.createHeaderCell("Amount"));
            instrumentTable.addCell(TableFormattingConfig.createHeaderCell("Name of the Bank"));

            // Add instrument data
            for (InstrumentDetail instrument : instruments) {
                instrumentTable.addCell(TableFormattingConfig.createDataCell(safeString(instrument.getInstrumentNumber())));
                instrumentTable.addCell(TableFormattingConfig.createDataCell(safeString(instrument.getInstrumentDate())));
                instrumentTable.addCell(TableFormattingConfig.createDataCell(safeString(instrument.getAmount())));
                instrumentTable.addCell(TableFormattingConfig.createDataCell(safeString(instrument.getNameOfBank())));
            }

            document.add(instrumentTable);

            document.add(TextFormattingConfig.createNormal("Stamp Duty - Consolidated Stamp Duty paid vide E-challan GRN no. MH001265008202526E & 25/04/2025").setFontSize(9));
            document.add(TextFormattingConfig.createNormal("Master Policy Number: " + getMetadataValue(safeMetadata, "MasterPolicyNumber") + "                   Certificate Number: " + getMetadataValue(safeMetadata, "CertificateNumber")).setFontSize(9));
            document.add(TextFormattingConfig.createNormal("Date: " + LocalDate.now() + "                       Place: " + getMetadataValue(safeMetadata, "Place")).setFontSize(9));
            document.add(TextFormattingConfig.createNormal("Note: Amount is inclusive of all taxes and cesses as applicable. This certificate must be surrendered to the Insurance Company for issuance of fresh certificate in case of cancellation of Master Policy or any alteration in the insurance affecting the premium.").setFontSize(9));
            addImage(document, "sign.jpg", 100f, 50f, HorizontalAlignment.RIGHT);
            document.add(TextFormattingConfig.createSectionHeader("Important –"));
            document.add(TextFormattingConfig.createNormal("1) In case of payment by cheque, in the event of dishonour of cheque for any reason whatsoever, insurance provided under this document automatically stands cancelled from the inception irrespective of whether a separate communication is sent or not").setFontSize(9));

        }
    }


    private void addPEDTable(Document document, List<InsuredPersonDetail> insured) {
        document.add(TextFormattingConfig.createSectionHeader("Pre Existing Disease"));

        Table pedTable = new Table(UnitValue.createPercentArray(new float[]{15, 15, 70}))
                .useAllAvailableWidth()
                .setMarginBottom(TableFormattingConfig.TABLE_MARGIN_BOTTOM);
        
            // Add headers
            pedTable.addCell(TableFormattingConfig.createHeaderCell("Member Name"));
            pedTable.addCell(TableFormattingConfig.createHeaderCell("Relationship"));
            pedTable.addCell(TableFormattingConfig.createHeaderCell("Pre Existing Disease"));

            // Add instrument data
            for (InsuredPersonDetail insuredPerson : insured) {
                pedTable.addCell(TableFormattingConfig.createDataCell(safeString(insuredPerson.getMemberName())));
                pedTable.addCell(TableFormattingConfig.createDataCell(safeString(insuredPerson.getRelationship())));
                pedTable.addCell(TableFormattingConfig.createDataCell(safeString(insuredPerson.getPreExistingDiseases())));

            }
        document.add(pedTable);
    }

    




    /**
     * Return empty string if value is null
     */
    private String safeString(String value) {
        return value != null ? value : "";
    }

    /**
     * Add body text from API content if available
     */
    // private void addBodyText(Document document, PDFContent content) {
    //     if (content.getBodyText() != null && !content.getBodyText().isEmpty()) {
    //         document.add(TextFormattingConfig.createNormal(content.getBodyText()));
    //     }
    // }

    /**
     * Add coverage details section
     */
    private void addCoverageDetailsSection(Document document, PDFContent content) {
        Map<String, String> metadata = content.getMetadata();
        if (metadata == null || metadata.isEmpty()) {
            return;
        }
        
        Table coverageTable = createTable(2);
        String[] coverageKeys = {"SumInsured", "DeductibleAmount", "RoomType", "NetworkHospitals",
                "TermsAndConditions", "ClaimProcess"};

        for (String key : coverageKeys) {
            if (metadata.containsKey(key)) {
                addRow(coverageTable, formatCamelCase(key), getMetadataValue(metadata, key));
            }
        }

        if (coverageTable.getChildren().size() > 0) {
            document.add(TextFormattingConfig.createSectionHeader("Coverage Details"));
            document.add(coverageTable);
        }
    }

    /**
     * Add footer section with contact info and images
     */
    private void addFooterSection(Document document, PDFContent content) {
        // Add spacing
        // for (int i = 0; i < 5; i++) {
        //     document.add(new Paragraph(""));
        // }

        // Contact section
        // document.add(TextFormattingConfig.createSectionHeader("Contact & Grievance Redressal"));
        // Table contactTable = createTable(2);
        // addContactRows(contactTable, content.getMetadata());
        // document.add(contactTable);

        // References section
        Map<String, String> hyperlinks = content.getHyperlinks();
        if (hyperlinks != null && !hyperlinks.isEmpty()) {
            document.add(TextFormattingConfig.createSectionHeader("References & Resources"));
            for (Map.Entry<String, String> link : hyperlinks.entrySet()) {
                document.add(new Paragraph(link.getKey() + " - " + link.getValue())
                        .setFontSize(9));
            }
        }

        // Footer text
        // document.add(TextFormattingConfig.createFooterText(
        //         "Generated on: " + LocalDate.now() + " | Automated Generated Document"));

        // Footer image is placed separately on last page with fixed positioning
    }

    // private void addFooterImageOnLastPage(Document document, String imagePath) {
    //     if (imagePath == null || imagePath.isEmpty()) {
    //         return;
    //     }
    //
    //     try {
    //         String resolvedPath = resolveImagePath(imagePath);
    //         if (resolvedPath == null) {
    //             return;
    //         }
    //
    //         // Calculate image dimensions
    //         com.itextpdf.io.image.ImageData imageData = ImageDataFactory.create(resolvedPath);
    //         float pageWidth = PageSize.A4.getWidth() - document.getLeftMargin() - document.getRightMargin();
    //         float scaledHeight = (pageWidth * imageData.getHeight() / imageData.getWidth());
    //         
    //         // Get the current rendering position
    //         DocumentRenderer renderer = (DocumentRenderer) document.getRenderer();
    //         float currentY = renderer.getCurrentArea().getBBox().getTop();
    //         float pageHeight = PageSize.A4.getHeight();
    //         float bottomMargin = document.getBottomMargin();
    //         float topMargin = document.getTopMargin();
    //         
    //         // Calculate available space on current page
    //         float availableSpace = currentY - bottomMargin;
    //         float requiredSpace = scaledHeight + 20; // 20pt spacing
    //         
    //         // If not enough space on current page, move to new page
    //         if (availableSpace < requiredSpace) {
    //             document.add(new AreaBreak());
    //         }
    //         
    //         // Calculate spacing to push image to bottom of page
    //         renderer = (DocumentRenderer) document.getRenderer();
    //         currentY = renderer.getCurrentArea().getBBox().getTop();
    //         float spacingNeeded = currentY - bottomMargin - scaledHeight - 10;
    //         
    //         if (spacingNeeded > 10) {
    //             // Add spacing to push image toward bottom
    //             Paragraph spacer = new Paragraph("")
    //                     .setHeight(spacingNeeded)
    //                     .setMargin(0)
    //                     .setPadding(0);
    //             document.add(spacer);
    //         }
    //         
    //         // Add the footer image
    //         Image image = new Image(imageData)
    //                 .setWidth(pageWidth)
    //                 .setHeight(scaledHeight)
    //                 .setHorizontalAlignment(HorizontalAlignment.CENTER);
    //
    //         document.add(image);
    //         logger.info("✓ Footer image added at bottom: {}pt x {}pt", pageWidth, scaledHeight);
    //     } catch (Exception e) {
    //         logger.warn("Failed to add footer image: {}", e.getMessage());
    //     }
    // }

    /**
     * Add text-based footer on the last page.
     * Delegates to shared TextFooterBuilder utility.
     */
    private void addTextFooterOnLastPage(Document document) {
        TextFooterBuilder.addTextFooterOnLastPage(document, "footer-content-group-active.properties");
    }

    private static class FooterEventHandler implements IEventHandler {
        private final String footerText;

        private FooterEventHandler(String footerText) {
            this.footerText = footerText;
        }

        @Override
        public void handleEvent(Event event) {
            PdfDocumentEvent docEvent = (PdfDocumentEvent) event;
            PdfDocument pdf = docEvent.getDocument();
            PdfPage page = docEvent.getPage();
            com.itextpdf.kernel.geom.Rectangle pageSize = page.getPageSize();
            PdfCanvas pdfCanvas = new PdfCanvas(page);

            Canvas canvas = new Canvas(pdfCanvas, pageSize);
            canvas.showTextAligned(
                    new Paragraph(footerText).setFontSize(8),
                    pageSize.getWidth() - 30,
                    pageSize.getBottom() + 5,
                    TextAlignment.RIGHT
            );
            canvas.close();
        }
    }

    /**
     * Add contact information rows
     */
    // private void addContactRows(Table table, Map<String, String> metadata) {
    //     if (metadata != null && metadata.containsKey("ContactAddress")) {
    //         addRow(table, "Address", getMetadataValue(metadata, "ContactAddress"));
    //     }
    //     if (metadata != null && metadata.containsKey("ContactPhone")) {
    //         addRow(table, "Phone", getMetadataValue(metadata, "ContactPhone"));
    //     } else {
    //         addRow(table, "Phone", "1800 270 7000");
    //     }
    //     if (metadata != null && metadata.containsKey("ContactEmail")) {
    //         addRow(table, "Email", getMetadataValue(metadata, "ContactEmail"));
    //     } else {
    //         addRow(table, "Email", "care.healthinsurance@adityabirlacapital.com");
    //     }
    //     if (metadata != null && metadata.containsKey("WebsiteURL")) {
    //         addRow(table, "Website", getMetadataValue(metadata, "WebsiteURL"));
    //     }
    // }

    /**
     * Add Personal Accident cover sections grouped by cover code
     */
    private void addPACoverSections(Document document, PDFContent content) {
        addCoverSectionsByMap(document, content, PA_COVER_CODE_TO_TYPE, "Group Activ Secure - Personal Accident");
    }

    /**
     * Add Critical Illness cover sections grouped by cover code
     */
    private void addCLCoverSections(Document document, PDFContent content) {
        addCoverSectionsByMap(document, content, CL_COVER_CODE_TO_TYPE, "Group Activ Secure - Critical Illness");
    }

    /**
     * Add Health Cover sections grouped by cover code
     */
    private void addHCCoverSections(Document document, PDFContent content) {
        addCoverSectionsByMap(document, content, HC_COVER_CODE_TO_TYPE, "Group Activ Secure - HospiCash Covers");
    }

    /**
     * Add cover sections filtered by the given cover code map
     */
    private void addCoverSectionsByMap(Document document, PDFContent content, 
                                       Map<String, String> coverCodeMap, String sectionTitle) {
        List<CoverSection> sections = content.getCoverSections();
        if (sections == null || sections.isEmpty()) {
            return;
        }

        // Filter sections that match the cover codes in the map
        List<CoverSection> filteredSections = new java.util.ArrayList<>();
        for (CoverSection section : sections) {
            String coverCode = section.getCoverCode();
            if (coverCode != null && coverCodeMap.containsKey(coverCode)) {
                filteredSections.add(section);
            }
        }

        // Skip if no matching sections found
        if (filteredSections.isEmpty()) {
            return;
        }

        // Add section title
        document.add(TextFormattingConfig.createCoverHeader(sectionTitle));

        // Group matching covers by mapped cover type in a fixed order
        Map<String, List<CoverSection>> coversByType = new LinkedHashMap<>();
        coversByType.put("Base", new java.util.ArrayList<>());
        coversByType.put("Optional", new java.util.ArrayList<>());
        coversByType.put("Waiver", new java.util.ArrayList<>());
        coversByType.put("Rider", new java.util.ArrayList<>());

        for (CoverSection section : filteredSections) {
            String coverCode = section.getCoverCode();
            String coverType = coverCodeMap.get(coverCode);
            if (coverType == null || coverType.isEmpty()) {
                coverType = "Other";
            }
            coversByType.computeIfAbsent(coverType, k -> new java.util.ArrayList<>()).add(section);

            logger.debug("Cover in section - Code: {}, Type: {}, Name: {}", coverCode, coverType,
                    section.getCoverName() != null ? section.getCoverName() : section.getName());
        }

        // Render one physical 2-column table for each type section
        for (Map.Entry<String, List<CoverSection>> typeEntry : coversByType.entrySet()) {
            String coverType = typeEntry.getKey();
            List<CoverSection> typeSections = typeEntry.getValue();

            if (typeSections == null || typeSections.isEmpty()) {
                continue;
            }

            // document.add(TextFormattingConfig.createSectionHeader(coverType + " Covers"));
            // Table coverTypeTable = new Table(UnitValue.createPercentArray(new float[]{100}))
            //     .useAllAvailableWidth()
            //     .setMarginBottom(0).setMarginTop(5).setBorderBottom(Border.NO_BORDER);
            String displayType = coverType.equals("Base") ? "Base" : coverType;
            // // addRow(coverTypeTable, displayType ,"");
            // coverTypeTable.addCell(TableFormattingConfig.createHeaderCell(displayType).setBorderBottom(Border.NO_BORDER));
            // document.add(coverTypeTable);
            Table coverTable = CoverTableBuilder.buildCoverTable(typeSections, false, displayType);
            
            document.add(coverTable);
        }
    }

    /**
     * Add flat cover section (single-level cover with attributes)
     */
    private void addFlatCoverSection(Document document, CoverSection section) {
        float[] columnWidths = {25, 75};
        Table table = new Table(UnitValue.createPercentArray(columnWidths))
                .useAllAvailableWidth()
                .setMarginBottom(10);

        // Cover Name
        addFlatCoverRow(table, "Cover Name", section.getCoverName());
        
        // Coverage Limit
        addFlatCoverRow(table, "Coverage Limit", section.getCoverageLimit());
        
        // Description
        if (section.getDescription() != null && !section.getDescription().isEmpty()) {
            addFlatCoverRow(table, "Description", section.getDescription());
        }
        
        // Attributes
        if (section.getAttributes() != null && !section.getAttributes().isEmpty()) {
            for (java.util.Map.Entry<String, Object> attr : section.getAttributes().entrySet()) {
                addFlatCoverRow(table, attr.getKey(), attr.getValue() != null ? attr.getValue().toString() : "");
            }
        }
        
        document.add(table);
    }

    /**
     * Add row to flat cover table
     */
    private void addFlatCoverRow(Table table, String key, String value) {
        table.addCell(TableFormattingConfig.createKeyValueHeaderCell(key));
        table.addCell(new Cell()
                .add(TextFormattingConfig.formatTableCellText(value != null ? value : ""))
                .setPaddingLeft(3));
    }

    /**
     * Add image to document (header or footer) - legacy wrapper
     */
    private void addImage(Document document, String imagePath, boolean isFooter) {
        addImage(document, imagePath, null, null, HorizontalAlignment.CENTER);
    }

    /**
     * Generic image helper.
     *
     * @param document  the iText Document
     * @param imagePath path / URL to the image (resolved via resolveImagePath)
     * @param width     desired width in pt; if null, defaults to page-width minus margins
     * @param height    desired height in pt; if null, scaled proportionally from width
     * @param alignment horizontal alignment; if null, defaults to CENTER
     */
    private void addImage(Document document, String imagePath,
                          Float width, Float height,
                          HorizontalAlignment alignment) {
        if (imagePath == null || imagePath.isEmpty()) {
            return;
        }

        try {
            String resolvedPath = resolveImagePath(imagePath);
            if (resolvedPath == null) {
                return;
            }

            com.itextpdf.io.image.ImageData imageData = ImageDataFactory.create(resolvedPath);

            // Default width = full page width minus margins
            float imgWidth = (width != null) ? width
                    : PageSize.A4.getWidth() - 30;

            // Default height = proportionally scaled
            float imgHeight = (height != null) ? height
                    : (imgWidth * imageData.getHeight() / imageData.getWidth());

            // Default alignment = CENTER
            HorizontalAlignment align = (alignment != null) ? alignment
                    : HorizontalAlignment.CENTER;

            Image image = new Image(imageData)
                    .setWidth(imgWidth)
                    .setHeight(imgHeight)
                    .setHorizontalAlignment(align);

            document.add(image);
            logger.info("✓ Image added: {}pt x {}pt (align={})", imgWidth, imgHeight, align);
        } catch (Exception e) {
            logger.warn("Failed to add image: {}", e.getMessage());
        }
    }

    /**
     * Add key-value row to table
     */
    private void addRow(Table table, String key, String value) {
        table.addCell(TableFormattingConfig.createKeyValueHeaderCell(key).setKeepTogether(true));
        table.addCell(TableFormattingConfig.createKeyValueDataCell(value).setKeepTogether(true));
    }

    /**
     * Get metadata value safely
     */
    private String getMetadataValue(Map<String, String> metadata, String key) {
        if (metadata == null) {
            return "";
        }
        String value = metadata.get(key);
        return value != null ? value : "";
    }

    // private String getPremiumDetailValue(Map<String, String> metadata, String key) {
    //     if (metadata == null) {
    //         return "";
    //     }
    //     String value = metadata.get(key);
    //     return value != null ? value : "";
    // }

    /**
     * Convert camelCase to Title Case
     */
    private String formatCamelCase(String text) {
        return text.replaceAll("(?<!^)([A-Z])", " $1");
    }

//     private static Link createLink(String url) {
//     Link link = new Link(url, PdfAction.createURI(url));
//     link.setFontColor(ColorConstants.BLUE);
//     link.setUnderline();
//     return link;
// }

    /**
     * Resolve image path - supports local files, resources, and URLs
     */
    private String resolveImagePath(String imagePath) {
        // URLs are used as-is
        if (imagePath.startsWith("http://") || imagePath.startsWith("https://")) {
            return imagePath;
        }

        // Check absolute path
        java.io.File file = new java.io.File(imagePath);
        if (file.exists()) {
            return imagePath;
        }

        // Check resources folder
        String userDir = System.getProperty("user.dir");
        String[] resourcePaths = {
            userDir + "/resources/" + imagePath,
            userDir + "/src/main/resources/" + imagePath,
            userDir + "/" + imagePath
        };

        for (String path : resourcePaths) {
            file = new java.io.File(path);
            if (file.exists()) {
                return path;
            }
        }

        logger.warn("Could not resolve image path: {}", imagePath);
        return null;
    }
}
