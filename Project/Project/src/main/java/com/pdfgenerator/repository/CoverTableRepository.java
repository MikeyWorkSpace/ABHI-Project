package com.pdfgenerator.repository;

import com.pdfgenerator.entity.CoverTableEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CoverTableRepository extends JpaRepository<CoverTableEntity, String> {
    List<CoverTableEntity> findByDocumentId(String documentId);

    // Fetch covers by certificate number
    List<CoverTableEntity> findByCertificateNo(String certificateNo);
}
