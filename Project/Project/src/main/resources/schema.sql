-- ============================================================================
-- PDF Generator - MSSQL Database Schema
-- Database: master
-- ============================================================================

-- 1. PDF Generation Job Tracking (replaces in-memory ConcurrentHashMap)
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='pdf_generation_job' AND xtype='U')
CREATE TABLE pdf_generation_job (
    id                          BIGINT IDENTITY(1,1) PRIMARY KEY,
    job_id                      VARCHAR(36)     NOT NULL UNIQUE,
    status                      VARCHAR(20)     NOT NULL DEFAULT 'PENDING',
    message                     NVARCHAR(500)   NULL,
    file_name                   NVARCHAR(255)   NULL,
    pdf_base64                  NVARCHAR(MAX)   NULL,
    error                       NVARCHAR(1000)  NULL,
    doc_id                      INT             NULL,
    certificate_number          NVARCHAR(100)   NULL,
    master_policy_number        NVARCHAR(100)   NULL,
    cross_sale_reference_number NVARCHAR(100)   NULL,
    merge_status                VARCHAR(20)     NULL,
    individual_pdf_generated    BIT             NULL DEFAULT 0,
    received_count              INT             NULL,
    expected_count              INT             NULL,
    is_async                    BIT             NOT NULL DEFAULT 0,
    request_payload             NVARCHAR(MAX)   NULL,
    created_at                  DATETIME2       NOT NULL DEFAULT GETDATE(),
    updated_at                  DATETIME2       NOT NULL DEFAULT GETDATE()
);

CREATE INDEX idx_pdf_job_status ON pdf_generation_job(status);
CREATE INDEX idx_pdf_job_cert ON pdf_generation_job(certificate_number);
CREATE INDEX idx_pdf_job_cross_sale ON pdf_generation_job(cross_sale_reference_number);
CREATE INDEX idx_pdf_job_created ON pdf_generation_job(created_at);


-- 2. Combi / Merge Tracking (replaces file-based _meta.properties)
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='combi_merge_tracker' AND xtype='U')
CREATE TABLE combi_merge_tracker (
    id                          BIGINT IDENTITY(1,1) PRIMARY KEY,
    cross_sale_reference_number NVARCHAR(100)   NOT NULL UNIQUE,
    expected_count              INT             NOT NULL,
    received_count              INT             NOT NULL DEFAULT 0,
    is_complete                 BIT             NOT NULL DEFAULT 0,
    is_merged                   BIT             NOT NULL DEFAULT 0,
    merged_file_path            NVARCHAR(500)   NULL,
    generated_by_job_id         VARCHAR(36)     NULL,
    created_at                  DATETIME2       NOT NULL DEFAULT GETDATE(),
    updated_at                  DATETIME2       NOT NULL DEFAULT GETDATE()
);

CREATE INDEX idx_merge_cross_sale ON combi_merge_tracker(cross_sale_reference_number);
CREATE INDEX idx_merge_job_id ON combi_merge_tracker(generated_by_job_id);


-- 3. Individual proposals within a combi group
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='combi_proposal' AND xtype='U')
CREATE TABLE combi_proposal (
    id                          BIGINT IDENTITY(1,1) PRIMARY KEY,
    cross_sale_reference_number NVARCHAR(100)   NOT NULL,
    certificate_number          NVARCHAR(100)   NOT NULL,
    master_policy_number        NVARCHAR(100)   NULL,
    doc_id                      INT             NULL,
    file_name                   NVARCHAR(255)   NULL,
    file_path                   NVARCHAR(500)   NULL,
    pdf_size_bytes              BIGINT          NULL,
    generated_by_job_id         VARCHAR(36)     NULL,
    created_at                  DATETIME2       NOT NULL DEFAULT GETDATE(),

    CONSTRAINT fk_proposal_tracker
        FOREIGN KEY (cross_sale_reference_number)
        REFERENCES combi_merge_tracker(cross_sale_reference_number),

    CONSTRAINT uq_proposal_combo
        UNIQUE (cross_sale_reference_number, master_policy_number, certificate_number)
);

CREATE INDEX idx_proposal_cross_sale ON combi_proposal(cross_sale_reference_number);
CREATE INDEX idx_proposal_job_id ON combi_proposal(generated_by_job_id);


-- 4. Policy / Certificate Master Data (audit trail)
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='certificate_master' AND xtype='U')
CREATE TABLE certificate_master (
    id                              BIGINT IDENTITY(1,1) PRIMARY KEY,
    certificate_number              NVARCHAR(100)   NOT NULL,
    master_policy_number            NVARCHAR(100)   NULL,
    doc_id                          INT             NULL,
    policy_holder_name              NVARCHAR(255)   NULL,
    product_name                    NVARCHAR(255)   NULL,
    member_id                       NVARCHAR(100)   NULL,
    proposer_name                   NVARCHAR(255)   NULL,
    proposer_address                NVARCHAR(500)   NULL,
    unique_identification_number    NVARCHAR(100)   NULL,
    proposer_mobile                 NVARCHAR(20)    NULL,
    proposer_email                  NVARCHAR(100)   NULL,
    start_date_time_of_master_policy NVARCHAR(50)   NULL,
    end_date_time_of_master_policy  NVARCHAR(50)    NULL,
    inception_date                  NVARCHAR(50)    NULL,
    end_date                        NVARCHAR(50)    NULL,
    period_of_insurance             NVARCHAR(50)    NULL,
    coverage_type                   NVARCHAR(100)   NULL,
    first_coverage_start_date       NVARCHAR(50)    NULL,
    contact_phone                   NVARCHAR(20)    NULL,
    contact_email                   NVARCHAR(100)   NULL,
    net_premium                     NVARCHAR(50)    NULL,
    cgst                            NVARCHAR(50)    NULL,
    sgst                            NVARCHAR(50)    NULL,
    igst                            NVARCHAR(50)    NULL,
    gross_premium                   NVARCHAR(50)    NULL,
    premium_payment_mode            NVARCHAR(50)    NULL,
    sum_insured                     NVARCHAR(50)    NULL,
    file_name                       NVARCHAR(255)   NULL,
    file_path                       NVARCHAR(500)   NULL,
    generated_by_job_id             VARCHAR(36)     NULL,
    created_at                      DATETIME2       NOT NULL DEFAULT GETDATE()
);

CREATE INDEX idx_cert_number ON certificate_master(certificate_number);
CREATE INDEX idx_cert_policy ON certificate_master(master_policy_number);
CREATE INDEX idx_cert_doc_id ON certificate_master(doc_id);
CREATE INDEX idx_cert_created ON certificate_master(created_at);
CREATE INDEX idx_cert_job_id ON certificate_master(generated_by_job_id);


-- 5. Insured Person Details
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='insured_person_details' AND xtype='U')
CREATE TABLE insured_person_details (
    id                          BIGINT IDENTITY(1,1) PRIMARY KEY,
    master_policy_number        NVARCHAR(100)   NULL,
    certificate_number          NVARCHAR(100)   NOT NULL,
    member_name                 NVARCHAR(255)   NULL,
    member_code                 NVARCHAR(100)   NULL,
    date_of_birth               NVARCHAR(50)    NULL,
    gender                      NVARCHAR(20)    NULL,
    nominee                     NVARCHAR(255)   NULL,
    nominee_relationship        NVARCHAR(100)   NULL,
    sum_insured                 NVARCHAR(50)    NULL,
    ncb_percentage              NVARCHAR(20)    NULL,
    ncb_amount                  NVARCHAR(50)    NULL,
    relationship                NVARCHAR(100)   NULL,
    pre_existing_diseases       NVARCHAR(500)   NULL,
    generated_by_job_id         VARCHAR(36)     NULL,
    created_at                  DATETIME2       NOT NULL DEFAULT GETDATE()
);

CREATE INDEX idx_ipd_cert ON insured_person_details(certificate_number);
CREATE INDEX idx_ipd_policy ON insured_person_details(master_policy_number);
CREATE INDEX idx_ipd_job_id ON insured_person_details(generated_by_job_id);


-- 6. Cover Details
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='cover' AND xtype='U')
CREATE TABLE cover (
    id                          BIGINT IDENTITY(1,1) PRIMARY KEY,
    certificate_number          NVARCHAR(100)   NOT NULL,
    master_policy_number        NVARCHAR(100)   NULL,
    sno                         NVARCHAR(20)    NULL,
    cover_code                  NVARCHAR(50)    NULL,
    type                        NVARCHAR(50)    NULL,
    cover_name                  NVARCHAR(255)   NULL,
    coverage_limit              NVARCHAR(255)   NULL,
    description                 NVARCHAR(1000)  NULL,
    generated_by_job_id         VARCHAR(36)     NULL,
    created_at                  DATETIME2       NOT NULL DEFAULT GETDATE()
);

CREATE INDEX idx_cover_cert ON cover(certificate_number);
CREATE INDEX idx_cover_policy ON cover(master_policy_number);
CREATE INDEX idx_cover_job_id ON cover(generated_by_job_id);


-- 7. Premium Certificate
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='premium_certificate' AND xtype='U')
CREATE TABLE premium_certificate (
    id                          BIGINT IDENTITY(1,1) PRIMARY KEY,
    certificate_number          NVARCHAR(100)   NOT NULL,
    master_policy_number        NVARCHAR(100)   NULL,
    inception_date              NVARCHAR(50)    NULL,
    end_date                    NVARCHAR(50)    NULL,
    premium_amount_in_words     NVARCHAR(500)   NULL,
    generated_by_job_id         VARCHAR(36)     NULL,
    created_at                  DATETIME2       NOT NULL DEFAULT GETDATE()
);

CREATE INDEX idx_premcert_cert ON premium_certificate(certificate_number);
CREATE INDEX idx_premcert_job_id ON premium_certificate(generated_by_job_id);


-- 8. Instrument Details (linked to premium certificate)
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='instrument_detail' AND xtype='U')
CREATE TABLE instrument_detail (
    id                          BIGINT IDENTITY(1,1) PRIMARY KEY,
    certificate_number          NVARCHAR(100)   NOT NULL,
    master_policy_number        NVARCHAR(100)   NULL,
    instrument_number           NVARCHAR(100)   NULL,
    instrument_date             NVARCHAR(50)    NULL,
    amount                      NVARCHAR(50)    NULL,
    name_of_bank                NVARCHAR(255)   NULL,
    generated_by_job_id         VARCHAR(36)     NULL,
    created_at                  DATETIME2       NOT NULL DEFAULT GETDATE()
);

CREATE INDEX idx_instrdet_cert ON instrument_detail(certificate_number);
CREATE INDEX idx_instrdet_job_id ON instrument_detail(generated_by_job_id);


-- 9. Add processing status tracking to PolicyTable
IF COL_LENGTH('PolicyTable', 'PROCESSING_STATUS') IS NULL
    ALTER TABLE PolicyTable ADD PROCESSING_STATUS VARCHAR(20) NULL;
IF COL_LENGTH('PolicyTable', 'STATUS_UPDATED_AT') IS NULL
    ALTER TABLE PolicyTable ADD STATUS_UPDATED_AT DATETIME2 NULL;
IF COL_LENGTH('PolicyTable', 'ERROR_MESSAGE') IS NULL
    ALTER TABLE PolicyTable ADD ERROR_MESSAGE NVARCHAR(2000) NULL;
