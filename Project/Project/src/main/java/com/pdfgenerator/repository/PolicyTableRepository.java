

package com.pdfgenerator.repository;

import com.pdfgenerator.entity.PolicyTableEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PolicyTableRepository extends JpaRepository<PolicyTableEntity, Long> {

    // Fetch only serialNumbers for batch operations
    @org.springframework.data.jpa.repository.Query("SELECT p.serialNumber FROM PolicyTableEntity p")
    java.util.List<Long> findAllSerialNumbers();

    // Fetch a batch of serialNumbers with offset and limit (for paging)
    @org.springframework.data.jpa.repository.Query(value = "SELECT SERIAL_NUMBER FROM PolicyTable ORDER BY SERIAL_NUMBER OFFSET :offset ROWS FETCH NEXT :limit ROWS ONLY", nativeQuery = true)
    java.util.List<Long> findSerialNumbersBatch(int offset, int limit);

        // Fetch and lock a batch of PENDING records, set to IN_PROGRESS
    @org.springframework.data.jpa.repository.Modifying
    @org.springframework.data.jpa.repository.Query(value = "UPDATE PolicyTable SET PROCESSING_STATUS = 'IN_PROGRESS', STATUS_UPDATED_AT = GETDATE() WHERE SERIAL_NUMBER IN (SELECT SERIAL_NUMBER FROM PolicyTable WHERE PROCESSING_STATUS IS NULL OR PROCESSING_STATUS = 'PENDING' ORDER BY SERIAL_NUMBER OFFSET :offset ROWS FETCH NEXT :limit ROWS ONLY)", nativeQuery = true)
    int lockNextBatch(int offset, int limit);

    // Fetch serial numbers of IN_PROGRESS records (after locking)
    @org.springframework.data.jpa.repository.Query(value = "SELECT SERIAL_NUMBER FROM PolicyTable WHERE PROCESSING_STATUS = 'IN_PROGRESS' ORDER BY SERIAL_NUMBER OFFSET :offset ROWS FETCH NEXT :limit ROWS ONLY", nativeQuery = true)
    java.util.List<Long> findInProgressSerialNumbersBatch(int offset, int limit);

        // Fetch only serialNumbers where PROCESSING_STATUS is PENDING
    @org.springframework.data.jpa.repository.Query(value = "SELECT SERIAL_NUMBER FROM PolicyTable WHERE PROCESSING_STATUS = 'PENDING' ORDER BY SERIAL_NUMBER", nativeQuery = true)
    java.util.List<Long> findPendingSerialNumbers();

    @org.springframework.data.jpa.repository.Query(value = "SELECT COUNT(SERIAL_NUMBER) FROM PolicyTable WHERE PROCESSING_STATUS = 'PENDING'", nativeQuery = true)
    Long countPendingSerialNumbers();

    // Find by business key
    PolicyTableEntity findByDocumentId(String documentId);
}
