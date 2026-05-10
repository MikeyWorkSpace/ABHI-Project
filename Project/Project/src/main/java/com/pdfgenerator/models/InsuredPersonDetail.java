package com.pdfgenerator.models;

/**
 * Insured Person Detail model - information about individual policyholders
 */
public class InsuredPersonDetail {
    private String memberName;
    private String memberCode;
    private String dateOfBirth;
    private String gender;
    private String nominee;
    private String nomineeRelationship;
    private String sumInsured;
    private String ncbPercentage;
    private String ncbAmount;
    private String relationship;
    private String preExistingDiseases;
    private String startDateOfFirstPolicyWithUs;

    public InsuredPersonDetail() {}

    public String getMemberName() { return memberName; }
    public void setMemberName(String memberName) { this.memberName = memberName; }

    public String getMemberCode() { return memberCode; }
    public void setMemberCode(String memberCode) { this.memberCode = memberCode; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getNominee() { return nominee; }
    public void setNominee(String nominee) { this.nominee = nominee; }

    public String getNomineeRelationship() { return nomineeRelationship; }
    public void setNomineeRelationship(String nomineeRelationship) { this.nomineeRelationship = nomineeRelationship; }

    public String getSumInsured() { return sumInsured; }
    public void setSumInsured(String sumInsured) { this.sumInsured = sumInsured; }

    public String getNcbPercentage() { return ncbPercentage; }
    public void setNcbPercentage(String ncbPercentage) { this.ncbPercentage = ncbPercentage; }

    public String getNcbAmount() { return ncbAmount; }
    public void setNcbAmount(String ncbAmount) { this.ncbAmount = ncbAmount; }

    public String getRelationship() { return relationship; }
    public void setRelationship(String relationship) { this.relationship = relationship; }

    public String getPreExistingDiseases() { return preExistingDiseases; }
    public void setPreExistingDiseases(String preExistingDiseases) { this.preExistingDiseases = preExistingDiseases; }

    public String getStartDateOfFirstPolicyWithUs() { return startDateOfFirstPolicyWithUs; }
    public void setStartDateOfFirstPolicyWithUs(String startDateOfFirstPolicyWithUs) { this.startDateOfFirstPolicyWithUs = startDateOfFirstPolicyWithUs; }
}
