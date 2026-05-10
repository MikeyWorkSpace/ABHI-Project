package com.pdfgenerator.models;


/**
 * Configuration model for PDF generation with optimization settings
 */
public class PDFConfig {
    private String title;
    private String author;
    private String subject;
    private boolean compressContent;
    private boolean compressImages;
    private int imageQuality;
    private boolean enableOptimization;
    private String pageSize;

    public PDFConfig() {
        this.title = "Generated PDF";
        this.author = "PDF Generator";
        this.subject = "PDF Document";
        this.compressContent = true;
        this.compressImages = true;
        this.imageQuality = 85;
        this.enableOptimization = true;
        this.pageSize = "A4";
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public boolean isCompressContent() { return compressContent; }
    public void setCompressContent(boolean compressContent) { this.compressContent = compressContent; }

    public boolean isCompressImages() { return compressImages; }
    public void setCompressImages(boolean compressImages) { this.compressImages = compressImages; }

    public int getImageQuality() { return imageQuality; }
    public void setImageQuality(int imageQuality) { this.imageQuality = imageQuality; }

    public boolean isEnableOptimization() { return enableOptimization; }
    public void setEnableOptimization(boolean enableOptimization) { this.enableOptimization = enableOptimization; }

    public String getPageSize() { return pageSize; }
    public void setPageSize(String pageSize) { this.pageSize = pageSize; }
}
