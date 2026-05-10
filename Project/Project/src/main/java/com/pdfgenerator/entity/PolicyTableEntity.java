
package com.pdfgenerator.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "PolicyTable")
public class PolicyTableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SERIAL_NUMBER")
    public Long serialNumber;

    @Column(name = "DOCUMENT_ID", length = 20)
    public String documentId;

    @Column(name = "PRODUCT_CODE", length = 20)
    public String productCode;

    @Column(name = "MASTER_POLICY_NO", length = 200)
    public String masterPolicyNo;

    @Column(name = "CERTIFICATE_NO", length = 200)
    public String certificateNo;

    @Column(name = "MASTER_POLICY_HOLDER_NAME", length = 2000)
    public String masterPolicyHolderName;

    @Column(name = "PRODUCT_NAME", length = 2000)
    public String productName;

    @Column(name = "PLAN_NAME", length = 2000)
    public String planName;

    @Column(name = "UNIQUE_MEMBER_ID", length = 2000)
    public String uniqueMemberId;

    @Column(name = "NAME_OF_INSURED", length = 2000)
    public String nameOfInsured;

    @Column(name = "INSURED_ADDRESS_COMMUNICATION", length = 2000)
    public String insuredAddressCommunication;

    @Column(name = "UNIQUE_IDENTIFICATION_NO", length = 2000)
    public String uniqueIdentificationNo;

    @Column(name = "CUSTOMER_MOBILE", length = 2000)
    public String customerMobile;

    @Column(name = "CUSTOMER_EMAIL_ID", length = 2000)
    public String customerEmailId;

    @Column(name = "POLICY_INCEPTION_DATE_TIME", length = 2000)
    public String policyInceptionDateTime;

    @Column(name = "POLICY_EXPIRY_DATE_TIME", length = 20)
    public String policyExpiryDateTime;

    @Column(name = "COI_START_DATE", length = 2000)
    public String coiStartDate;

    @Column(name = "COI_END_DATE", length = 2000)
    public String coiEndDate;

    @Column(name = "POLICY_TERM", length = 20)
    public String policyTerm;

    @Column(name = "POLICY_TYPE", length = 2000)
    public String policyType;

    @Column(name = "INITIAL_START_DATE", length = 2000)
    public String initialStartDate;

    @Column(name = "NET_PREMIUM", length = 2000)
    public String netPremium;

    @Column(name = "CGST", length = 2000)
    public String cgst;

    @Column(name = "SGST_UTGST", length = 2000)
    public String sgstUtgst;

    @Column(name = "IGST", length = 2000)
    public String igst;

    @Column(name = "GROSS_PREMIUM", length = 2000)
    public String grossPremium;

    @Column(name = "PAYMENT_MODE", length = 2000)
    public String paymentMode;

    @Column(name = "PREMIUM_AMOUNT_WORDS", length = 2000)
    public String premiumAmountWords;

    @Column(name = "INSTRUMENT_NUMBER", length = 2000)
    public String instrumentNumber;

    @Column(name = "INSTRUMENT_DATE", length = 2000)
    public String instrumentDate;

    @Column(name = "AMOUNT", length = 2000)
    public String amount;

    @Column(name = "NAME_OF_THE_BANK", length = 2000)
    public String nameOfTheBank;

    @Column(name = "POLICY_ISSUE_DATE", length = 20)
    public String policyIssueDate;

    @Column(name = "COI_ISSUE_DATE", length = 2000)
    public String coiIssueDate;

    @Column(name = "SUM_INSURED", length = 100)
    public String sumInsured;

    @Column(name = "COI_COVER_COUNT")
    public Integer coiCoverCount;

    @Column(name = "PROCESSING_STATUS", length = 20)
    public String processingStatus; // PENDING, IN_PROGRESS, COMPLETED, FAILED

    @Column(name = "STATUS_UPDATED_AT")
    @Temporal(TemporalType.TIMESTAMP)
    public java.util.Date statusUpdatedAt;

    @Column(name = "ERROR_MESSAGE", length = 2000)
    public String errorMessage;

    // Required getters
    public String getCertificateNo() {
        return certificateNo;
    }

    public String getDocumentId() {
        return documentId;
    }

    // Getters and setters for other fields can be added as needed
}
