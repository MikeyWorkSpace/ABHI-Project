package com.pdfgenerator.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Cover Section model - represents a group of insurance covers (Base, Optional, Waiver)
 * Supports both flat structure (direct cover fields) and nested structure (with details)
 */
public class CoverSection {
    private String sno;                         // Serial number
    private String coverCode;                  // Unique cover code (e.g., C001, C002)
    private String type;                       // Base, Optional, Waiver, Rider
    private String coverName;                  // Cover name
    private String coverageLimit;              // Coverage limit
    private String description;                // Cover description
    private String coverPart;                  // Cover part
    private Map<String, Object> attributes;   // Additional attributes
    private String name;                       // Legacy support
    private List<CoverDetail> details;         // Legacy support for nested details

    public CoverSection() {
        this.details = new ArrayList<>();
    }

    public CoverSection(String name, String type) {
        this.name = name;
        this.type = type;
        this.details = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getCoverCode() { return coverCode; }
    public void setCoverCode(String coverCode) { this.coverCode = coverCode; }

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

    public List<CoverDetail> getDetails() { return details; }
    public void setDetails(List<CoverDetail> details) { this.details = details; }
    public void addDetail(CoverDetail detail) { this.details.add(detail); }
}
