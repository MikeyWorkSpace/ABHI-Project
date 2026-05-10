


package com.pdfgenerator.service;

import com.pdfgenerator.entity.PolicyTableEntity;
import com.pdfgenerator.entity.InsuredMemberTableEntity;
import com.pdfgenerator.entity.CoverTableEntity;
import com.pdfgenerator.repository.PolicyTableRepository;
import com.pdfgenerator.repository.InsuredMemberTableRepository;
import com.pdfgenerator.repository.CoverTableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PDFDataService {
    private final PolicyTableRepository policyTableRepository;
    private final InsuredMemberTableRepository insuredMemberTableRepository;
    private final CoverTableRepository coverTableRepository;

    @Autowired
    public PDFDataService(PolicyTableRepository policyTableRepository,
                          InsuredMemberTableRepository insuredMemberTableRepository,
                          CoverTableRepository coverTableRepository) {
        this.policyTableRepository = policyTableRepository;
        this.insuredMemberTableRepository = insuredMemberTableRepository;
        this.coverTableRepository = coverTableRepository;
    }


    public Optional<PolicyTableEntity> getPolicyBySerialNumber(Long serialNumber) {
        return policyTableRepository.findById(serialNumber);
    }

    // If you want to fetch by business key (documentId)
    public Optional<PolicyTableEntity> getPolicyByDocumentId(String documentId) {
        PolicyTableEntity entity = policyTableRepository.findByDocumentId(documentId);
        return Optional.ofNullable(entity);
    }


    public List<InsuredMemberTableEntity> getInsuredMembersByDocumentId(String documentId) {
        return insuredMemberTableRepository.findByDocumentId(documentId);
    }

    // Fetch insured members by policy serial number (foreign key)
    public List<InsuredMemberTableEntity> getInsuredMembersBySerialNumber(Long serialNumber) {
        return insuredMemberTableRepository.findBySerialNumber(serialNumber);
    }

    public List<InsuredMemberTableEntity> findAllSerialNumbers() {
        return insuredMemberTableRepository.findAllSerialNumbers();
    }

        // Fetch insured members by certificate number
    public List<InsuredMemberTableEntity> getInsuredMembersByCertificateNo(String certificateNo) {
        return insuredMemberTableRepository.findByCertificateNo(certificateNo);
    }

    public List<CoverTableEntity> getCoversByDocumentId(String documentId) {
        return coverTableRepository.findByDocumentId(documentId);
    }

    // Add more optimized query methods as needed

    // Fetch all PolicyTable serial numbers with PROCESSING_STATUS = 'PENDING'
    public List<Long> getAllPolicySerialNumbers() {
        return policyTableRepository.findPendingSerialNumbers();
    }

    public Long countPendingSerialNumbers() {
        return policyTableRepository.countPendingSerialNumbers();
    }

    // Fetch a batch of PolicyTable serial numbers (for locking/paging)
    public List<Long> getPolicySerialNumbersBatch(int offset, int limit) {
        return policyTableRepository.findSerialNumbersBatch(offset, limit);
    }

            @org.springframework.transaction.annotation.Transactional
        public void markCompleted(Long serialNumber) {
            PolicyTableEntity entity = policyTableRepository.findById(serialNumber).orElse(null);
            if (entity != null) {
                entity.processingStatus = "COMPLETED";
                entity.statusUpdatedAt = new java.util.Date();
                entity.errorMessage = null;
                policyTableRepository.save(entity);
            }
        }

        @org.springframework.transaction.annotation.Transactional
        public void markFailed(Long serialNumber, String errorMessage) {
            PolicyTableEntity entity = policyTableRepository.findById(serialNumber).orElse(null);
            if (entity != null) {
                entity.processingStatus = "FAILED";
                entity.statusUpdatedAt = new java.util.Date();
                entity.errorMessage = errorMessage;
                policyTableRepository.save(entity);
            }
        }
    // Lock a batch of PENDING records and set to IN_PROGRESS
    @org.springframework.transaction.annotation.Transactional
    public int lockNextBatch(int offset, int limit) {
        return policyTableRepository.lockNextBatch(offset, limit);
    }

    // Fetch serial numbers of IN_PROGRESS records (after locking)
    public List<Long> getInProgressSerialNumbersBatch(int offset, int limit) {
        return policyTableRepository.findInProgressSerialNumbersBatch(offset, limit);
    }

        // Fetch covers by certificate number
    public List<CoverTableEntity> getCoversByCertificateNo(String certificateNo) {
        return coverTableRepository.findByCertificateNo(certificateNo);
    }
}
