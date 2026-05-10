package com.pdfgenerator.models;

import java.util.HashMap;
import java.util.Map;

/**
 * Cover Detail model - individual cover information
 */
public class CoverDetail {
    private String sno;  // Serial number
    private String coverName;
    private String coverageLimit;
    private String description;
    private String coverPart;  // New field for cover part (e.g., Part A, Part B
    private Map<String, Object> attributes;

    public CoverDetail() {
        this.attributes = new HashMap<>();
    }

    public CoverDetail(String coverName, String coverageLimit) {
        this.coverName = coverName;
        this.coverageLimit = coverageLimit;
        this.attributes = new HashMap<>();
    }

    public String getSno() { return sno; }
    public void setSno(String sno) { this.sno = sno; }

    public String getCoverName() { return coverName; }
    public void setCoverName(String coverName) { this.coverName = coverName; }

    public String getCoverageLimit() { return coverageLimit; }
    public void setCoverageLimit(String coverageLimit) { this.coverageLimit = coverageLimit; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCoverPart() { return coverPart; }
    public void setCoverPart(String coverPart) { this.coverPart = coverPart; }

    public Map<String, Object> getAttributes() { return attributes; }
    public void setAttributes(Map<String, Object> attributes) { this.attributes = attributes; }
    public void addAttribute(String key, Object value) { this.attributes.put(key, value); }
}
