package com.pdfgenerator.service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import com.pdfgenerator.entity.PolicyTableEntity;
import com.pdfgenerator.entity.InsuredMemberTableEntity;
import com.pdfgenerator.entity.CoverTableEntity;
import org.springframework.beans.factory.annotation.Autowired;
import com.pdfgenerator.PDFGenerator;
import com.pdfgenerator.models.CoverSection;
import com.pdfgenerator.models.InstrumentDetail;
import com.pdfgenerator.models.InsuredPersonDetail;
import com.pdfgenerator.models.PDFConfig;
import com.pdfgenerator.models.PDFContent;
import com.pdfgenerator.models.PremiumCertificate;
import com.pdfgenerator.models.PremiumDetail;
import com.pdfgenerator.utils.FontCache;
import java.io.File;
import java.io.IOException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TemplateGenerationService {
    private final PDFDataService pdfDataService;
    // private final CertificateMasterService certificateMasterService;
    @Autowired
    private FontCache fontCache;

    // Thread pool for batch PDF generation
    private final ExecutorService batchExecutor = Executors.newFixedThreadPool(Math.max(4, Runtime.getRuntime().availableProcessors()));

    @Autowired
    // public TemplateGenerationService(PDFDataService pdfDataService, CertificateMasterService certificateMasterService)
    public TemplateGenerationService(PDFDataService pdfDataService) {
        this.pdfDataService = pdfDataService;
        // this.certificateMasterService = certificateMasterService;
    }
    // /**
    //  * Generate and save PDF for a given certificate number using CertificateMasterEntity
    //  */
    // public void generateAndSavePdfFromCertificateMaster(String certificateNumber) {
    //     Optional<CertificateMasterEntity> certOpt = certificateMasterService.getByCertificateNumber(certificateNumber);
    //     if (!certOpt.isPresent()) {
    //         return;
    //     }
    //     CertificateMasterEntity entity = certOpt.get();
    //     PDFConfig config = new PDFConfig();
    //     config.setTitle("Certificate of Insurance");
    //     PDFContent content = certificateMasterService.mapToPDFContent(entity);
    //     String pdfGenerationUUID = java.util.UUID.randomUUID().toString().substring(0, 8);
    //     String outputDir = new File("output").getAbsolutePath();
    //     new File(outputDir).mkdirs();
    //     String fileName = "cert_" + certificateNumber + "_" + pdfGenerationUUID + ".pdf";
    //     String filePath = outputDir + File.separator + fileName;
    //     try {
    //         PDFGenerator generator = new PDFGenerator(config, fontCache);
    //         generator.generateGroupActiveSecurePDF(content, filePath);
    //     } catch (IOException e) {
    //         // Handle error as needed
    //     }
    // }


    // Removed: getAllPolicyDocumentIds (use PDFDataService.getAllPolicySerialNumbers instead)

    public void generateAndSavePdf(Long serialNumber) {
        Optional<PolicyTableEntity> policyOpt = pdfDataService.getPolicyBySerialNumber(serialNumber);
        if (!policyOpt.isPresent()) {
            pdfDataService.markFailed(serialNumber, "Policy not found");
            return;
        }
        PolicyTableEntity policy = policyOpt.get();
        PDFConfig config = new PDFConfig();
        config.setTitle("Insurance Certificate");
        PDFContent content = new PDFContent();
        content.setHeading("Insurance Certificate for SerialNumber: " + serialNumber);

        // Map flat metadata fields
        content.getMetadata().put("MasterPolicyNumber", policy.masterPolicyNo);
        content.getMetadata().put("CertificateNumber", policy.certificateNo);
        content.getMetadata().put("PolicyHolderName", policy.masterPolicyHolderName);
        content.getMetadata().put("ProductName", policy.productName);
        content.getMetadata().put("MemberId", policy.uniqueMemberId);
        content.getMetadata().put("ProposerName", policy.nameOfInsured);
        content.getMetadata().put("ProposerAddress", policy.insuredAddressCommunication);
        content.getMetadata().put("UniqueIdentificationNumber", policy.uniqueIdentificationNo);
        content.getMetadata().put("ProposerMobileNumber", policy.customerMobile);
        content.getMetadata().put("ProposerEmailId", policy.customerEmailId);
        content.getMetadata().put("StartDateTimeOfMasterPolicy", policy.policyInceptionDateTime);
        content.getMetadata().put("EndDateTimeOfMasterPolicy", policy.policyExpiryDateTime);
        content.getMetadata().put("InceptionDate", policy.coiStartDate);
        content.getMetadata().put("EndDate", policy.coiEndDate);
        content.getMetadata().put("PeriodOfInsurance", policy.policyTerm);
        content.getMetadata().put("CoverageType", policy.policyType);
        content.getMetadata().put("FirstCoverageStartDate", policy.initialStartDate);

        // Map premium details
        PremiumDetail premiumDetail = new PremiumDetail();
        premiumDetail.setNetPremium(policy.netPremium);
        premiumDetail.setCgst(policy.cgst);
        premiumDetail.setSgst(policy.sgstUtgst);
        premiumDetail.setIgst(policy.igst);
        premiumDetail.setGrossPremium(policy.grossPremium);
        premiumDetail.setPremiumPaymentMode(policy.paymentMode);
        content.setPremiumDetails(premiumDetail);

        // Map premium certificate details
        PremiumCertificate premiumCertificate = new PremiumCertificate();
        premiumCertificate.setEndDate(policy.coiEndDate);
        premiumCertificate.setInceptionDate(policy.coiStartDate);
        premiumCertificate.setPremiumAmountInWords(policy.premiumAmountWords);
        premiumCertificate.addInstrumentDetail(new InstrumentDetail());
        premiumCertificate.getInstrumentDetails().get(0).setAmount(policy.amount);
        premiumCertificate.getInstrumentDetails().get(0).setInstrumentDate(policy.instrumentDate);
        premiumCertificate.getInstrumentDetails().get(0).setInstrumentNumber(policy.instrumentNumber);
        premiumCertificate.getInstrumentDetails().get(0).setNameOfBank(policy.nameOfTheBank);
        content.setPremiumCertificate(premiumCertificate);

        // Fetch related table data using certificate number
        String certificateNo = policy.certificateNo;
        List<InsuredMemberTableEntity> insuredMembers = pdfDataService.getInsuredMembersByCertificateNo(certificateNo);
        List<CoverTableEntity> coverSections = pdfDataService.getCoversByCertificateNo(certificateNo);

        // Map insured members to PDFContent
        for (InsuredMemberTableEntity member : insuredMembers) {
            InsuredPersonDetail detail = new InsuredPersonDetail();
            detail.setMemberName(member.nameOfInsuredMember);
            detail.setMemberCode(member.insuredMemberId);
            detail.setDateOfBirth(member.insuredDob);
            detail.setGender(member.insuredGender);
            detail.setNominee(member.insuredNominee);
            detail.setNomineeRelationship(member.insuredNomnRelationship);
            detail.setSumInsured(member.insuredSumInsured);
            detail.setNcbPercentage(member.sncbPer);
            detail.setNcbAmount(member.sncbAmt);
            detail.setRelationship(member.insuredRelationship);
            detail.setPreExistingDiseases(member.preExistingDisease);
            detail.setStartDateOfFirstPolicyWithUs(member.insuredInitialCoiDate);
            content.addInsuredPersonDetail(detail);
        }

        // Map cover sections to PDFContent
        for (CoverTableEntity cover : coverSections) {
            CoverSection section = new CoverSection();
            section.setCoverName(cover.coverName);
            section.setCoverCode(cover.coverId);
            section.setType(cover.coverType);
            section.setDescription(cover.coverDescription);
            section.setCoverPart(cover.coverPart);
            section.setCoverageLimit(cover.coverSi);
            // Add more fields as needed
            content.addCoverSection(section);
        }

        // Output directory (created once in batch method)
        String outputDir = new File("output").getAbsolutePath();
        String pdfGenerationUUID = java.util.UUID.randomUUID().toString().substring(0, 8);
        // String fileName = serialNumber + "_" + pdfGenerationUUID + ".pdf";
        String fileName = policy.certificateNo + "_" + pdfGenerationUUID + ".pdf";
        String filePath = outputDir + File.separator + fileName;
        try {
            PDFGenerator generator = new PDFGenerator(config, fontCache);
            generator.generateInsuranceCertificatePDF(content, filePath);
            pdfDataService.markCompleted(serialNumber);
        } catch (IOException e) {
            pdfDataService.markFailed(serialNumber, e.getMessage());
        } catch (Exception e) {
            pdfDataService.markFailed(serialNumber, e.getMessage());
        }
    }

    public String generateTemplate(Long serialNumber) {
        Optional<PolicyTableEntity> policyOpt = pdfDataService.getPolicyBySerialNumber(serialNumber);
        // You may want to update member/cover fetches to use serialNumber as well
        StringBuilder sb = new StringBuilder();
        policyOpt.ifPresent(policy -> sb.append("Policy: ").append(policy.toString()).append("\n"));
        // Add more detailed template logic here
        return sb.toString();
    }
    // Batch PDF generation using thread pool
    public void generateAllPdfsBatch(List<Long> serialNumbers) {
        String outputDir = new File("output").getAbsolutePath();
        new File(outputDir).mkdirs();
        serialNumbers.parallelStream().forEach(serialNumber -> batchExecutor.submit(() -> generateAndSavePdf(serialNumber)));
    }

    // Graceful shutdown for thread pool
    public void shutdownBatchExecutor() {
        batchExecutor.shutdown();
        try {
            if (!batchExecutor.awaitTermination(60, TimeUnit.SECONDS)) {
                batchExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            batchExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
