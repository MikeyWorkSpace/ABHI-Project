package com.pdfgenerator.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "InsuredMemberTable")
public class InsuredMemberTableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SERIAL_NUMBER")
    public Long serialNumber;

    @Column(name = "INSURED_MEMBER_ID", length = 2000)
    public String insuredMemberId;

    @Column(name = "NAME_OF_INSURED_MEMBER", length = 2000)
    public String nameOfInsuredMember;

    @Column(name = "INSURED_DOB", length = 2000)
    public String insuredDob;

    @Column(name = "INSURED_GENDER", length = 2000)
    public String insuredGender;

    @Column(name = "INSURED_NOMINEE", length = 2000)
    public String insuredNominee;

    @Column(name = "INSURED_NOMN_RELATIONSHIP", length = 2000)
    public String insuredNomnRelationship;

    @Column(name = "INSURED_SUM_INSURED", length = 2000)
    public String insuredSumInsured;

    @Column(name = "SNCB_PER", length = 2000)
    public String sncbPer;

    @Column(name = "SNCB_AMT", length = 2000)
    public String sncbAmt;

    @Column(name = "INSURED_RELATIONSHIP", length = 2000)
    public String insuredRelationship;

    @Column(name = "PRE_EXISTING_DISEASE", length = 2000)
    public String preExistingDisease;

    @Column(name = "INSURED_INITIAL_COI_DATE", length = 2000)
    public String insuredInitialCoiDate;

    @Column(name = "MASTER_POLICY_NO", length = 2000)
    public String masterPolicyNo;

    @Column(name = "CERTIFICATE_NO", length = 2000)
    public String certificateNo;

    @Column(name = "DOCUMENT_ID", length = 2000)
    public String documentId;

    @Column(name = "INSURED_FIRST_NAME", length = 100)
    public String insuredFirstName;

    @Column(name = "INSURED_LAST_NAME", length = 100)
    public String insuredLastName;

    @Column(name = "RELATIONSHIP", length = 100)
    public String relationship;

    // Getters and setters can be added as needed
}
