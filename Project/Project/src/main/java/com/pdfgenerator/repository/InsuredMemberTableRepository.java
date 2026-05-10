
package com.pdfgenerator.repository;

import com.pdfgenerator.entity.InsuredMemberTableEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InsuredMemberTableRepository extends JpaRepository<InsuredMemberTableEntity, String> {

    // Fetch only serialNumbers for batch operations
    @org.springframework.data.jpa.repository.Query("SELECT p.serialNumber FROM InsuredMemberTableEntity p")
    java.util.List<InsuredMemberTableEntity> findAllSerialNumbers();


    List<InsuredMemberTableEntity> findByDocumentId(String documentId);

    // Fetch insured members by policy serial number (foreign key)
    List<InsuredMemberTableEntity> findBySerialNumber(Long serialNumber);

        // Fetch insured members by certificate number
    List<InsuredMemberTableEntity> findByCertificateNo(String certificateNo);

    
}
