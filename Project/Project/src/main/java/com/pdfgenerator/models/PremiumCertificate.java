package com.pdfgenerator.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Premium Certificate model - certificate details with instrument information
 */
public class PremiumCertificate {
    private String inceptionDate;
    private String endDate;
    private String premiumAmountInWords;
    private List<InstrumentDetail> instrumentDetails;

    public PremiumCertificate() {
        this.instrumentDetails = new ArrayList<>();
    }

    public String getInceptionDate() { return inceptionDate; }
    public void setInceptionDate(String inceptionDate) { this.inceptionDate = inceptionDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public String getPremiumAmountInWords() { return premiumAmountInWords; }
    public void setPremiumAmountInWords(String premiumAmountInWords) { this.premiumAmountInWords = premiumAmountInWords; }

    public List<InstrumentDetail> getInstrumentDetails() { return instrumentDetails; }
    public void setInstrumentDetails(List<InstrumentDetail> instrumentDetails) { this.instrumentDetails = instrumentDetails; }
    public void addInstrumentDetail(InstrumentDetail detail) { this.instrumentDetails.add(detail); }
}
