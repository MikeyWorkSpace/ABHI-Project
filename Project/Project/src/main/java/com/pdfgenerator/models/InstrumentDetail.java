package com.pdfgenerator.models;

/**
 * Instrument Detail model - payment instrument information
 */
public class InstrumentDetail {
    private String instrumentNumber;
    private String instrumentDate;
    private String amount;
    private String nameOfBank;

    public InstrumentDetail() {}

    public String getInstrumentNumber() { return instrumentNumber; }
    public void setInstrumentNumber(String instrumentNumber) { this.instrumentNumber = instrumentNumber; }

    public String getInstrumentDate() { return instrumentDate; }
    public void setInstrumentDate(String instrumentDate) { this.instrumentDate = instrumentDate; }

    public String getAmount() { return amount; }
    public void setAmount(String amount) { this.amount = amount; }

    public String getNameOfBank() { return nameOfBank; }
    public void setNameOfBank(String nameOfBank) { this.nameOfBank = nameOfBank; }
}
