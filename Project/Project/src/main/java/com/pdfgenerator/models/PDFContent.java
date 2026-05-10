package com.pdfgenerator.models;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

/**
 * Data model for PDF content with support for text, images, links, and dynamic cover sections
 */
public class PDFContent {
    private String heading;
    private String bodyText;
    private String imagePath;
    private String imageAltText;
    private String headerImagePath;
    private String footerImagePath;
    private Map<String, String> hyperlinks;
    private Map<String, String> metadata;
    private List<InsuredPersonDetail> insuredPersonDetails;
    private PremiumDetail premiumDetails;
    private PremiumCertificate premiumCertificate;
    private List<CoverSection> coverSections;

    // Combi proposal fields for PDF merging
    private String crossSaleReferenceNumber;
    private int numberOfCombiProposals;

    public PDFContent() {
        this.hyperlinks = new HashMap<>();
        this.metadata = new HashMap<>();
        this.insuredPersonDetails = new ArrayList<>();
        this.coverSections = new ArrayList<>();
    }

    // Getters and Setters
    public String getHeading() { return heading; }
    public void setHeading(String heading) { this.heading = heading; }

    public String getBodyText() { return bodyText; }
    public void setBodyText(String bodyText) { this.bodyText = bodyText; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public String getImageAltText() { return imageAltText; }
    public void setImageAltText(String imageAltText) { this.imageAltText = imageAltText; }

    public String getHeaderImagePath() { return headerImagePath; }
    public void setHeaderImagePath(String headerImagePath) { this.headerImagePath = headerImagePath; }

    public String getFooterImagePath() { return footerImagePath; }
    public void setFooterImagePath(String footerImagePath) { this.footerImagePath = footerImagePath; }

    public Map<String, String> getHyperlinks() { return hyperlinks; }
    public void addHyperlink(String text, String url) {
        this.hyperlinks.put(text, url);
    }

    public Map<String, String> getMetadata() { return metadata; }
    public void addMetadata(String key, String value) {
        this.metadata.put(key, value);
    }

    public List<InsuredPersonDetail> getInsuredPersonDetails() { return insuredPersonDetails; }
    public void setInsuredPersonDetails(List<InsuredPersonDetail> insuredPersonDetails) {
        this.insuredPersonDetails = insuredPersonDetails;
    }
    public void addInsuredPersonDetail(InsuredPersonDetail detail) {
        this.insuredPersonDetails.add(detail);
    }

    public PremiumDetail getPremiumDetails() { return premiumDetails; }
    public void setPremiumDetails(PremiumDetail premiumDetails) {
        this.premiumDetails = premiumDetails;
    }

    public PremiumCertificate getPremiumCertificate() { return premiumCertificate; }
    public void setPremiumCertificate(PremiumCertificate premiumCertificate) {
        this.premiumCertificate = premiumCertificate;
    }

    public List<CoverSection> getCoverSections() { return coverSections; }
    public void addCoverSection(CoverSection section) {
        this.coverSections.add(section);
    }
    public void setCoverSections(List<CoverSection> coverSections) {
        this.coverSections = coverSections;
    }

    public String getCrossSaleReferenceNumber() { return crossSaleReferenceNumber; }
    public void setCrossSaleReferenceNumber(String crossSaleReferenceNumber) { this.crossSaleReferenceNumber = crossSaleReferenceNumber; }

    public int getNumberOfCombiProposals() { return numberOfCombiProposals; }
    public void setNumberOfCombiProposals(int numberOfCombiProposals) { this.numberOfCombiProposals = numberOfCombiProposals; }
}
