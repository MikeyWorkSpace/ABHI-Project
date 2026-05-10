package com.pdfgenerator.entity;

import javax.persistence.*;

@Entity
@Table(name = "CoverTable")
public class CoverTableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SERIAL_NUMBER")
    public Long serialNumber;

    @Column(name = "COVER_ID", length = 2000)
    public String coverId;

    @Column(name = "COVER_NAME", length = 2000)
    public String coverName;

    @Column(name = "COVER_PART", length = 4000)
    public String coverPart;

    @Column(name = "COVER_DESCRIPTION", length = 4000)
    public String coverDescription;

    @Column(name = "COVER_SI", length = 2000)
    public String coverSi;

    @Column(name = "COVER_TYPE", length = 4000)
    public String coverType;

    @Column(name = "MASTER_POLICY_NO", length = 2000)
    public String masterPolicyNo;

    @Column(name = "CERTIFICATE_NO", length = 2000)
    public String certificateNo;

    @Column(name = "DOCUMENT_ID", length = 2000)
    public String documentId;

    // Getters and setters can be added as needed
}
