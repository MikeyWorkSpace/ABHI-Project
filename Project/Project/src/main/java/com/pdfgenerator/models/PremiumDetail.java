package com.pdfgenerator.models;

/**
 * Premium Detail model - breakdown of premium components
 */
public class PremiumDetail {
    private String netPremium;
    private String cgst;
    private String sgst;
    private String igst;
    private String grossPremium;
    private String premiumPaymentMode;

    public PremiumDetail() {}

    public String getNetPremium() { return netPremium; }
    public void setNetPremium(String netPremium) { this.netPremium = netPremium; }

    public String getCgst() { return cgst; }
    public void setCgst(String cgst) { this.cgst = cgst; }

    public String getSgst() { return sgst; }
    public void setSgst(String sgst) { this.sgst = sgst; }

    public String getIgst() { return igst; }
    public void setIgst(String igst) { this.igst = igst; }

    public String getGrossPremium() { return grossPremium; }
    public void setGrossPremium(String grossPremium) { this.grossPremium = grossPremium; }

    public String getPremiumPaymentMode() { return premiumPaymentMode; }
    public void setPremiumPaymentMode(String premiumPaymentMode) { this.premiumPaymentMode = premiumPaymentMode; }
}
