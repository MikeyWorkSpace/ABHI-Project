
# High-Performance PDF Generator

Enterprise-grade batch PDF generator for insurance certificates, with direct MSSQL database integration and optimized iText templates. No API layer—generates PDFs directly from database values.

## Tech Stack

| Component | Version |
|-----------|---------|
| Spring Boot | 2.7.15 |
| Java | 11+ |
| iText | 7.2.5 |
| Database | MSSQL Server |
| Build Tool | Maven |


## Quick Start

```bash
# Build the app
mvn clean install

# Run batch PDF generation (fetches from DB, outputs to /output)
mvn spring-boot:run
# Or run the JAR
java -jar target/high-performance-pdf-generator-1.0.0.jar
```

Generated PDFs will be saved in the `output/` directory.


## Batch PDF Generation (No API)

This application generates PDFs for all policies found in the database. It fetches policy, insured member, and cover data using Spring Data repositories and outputs a PDF for each policy.

### How it works

1. On startup, the batch runner fetches all policy serial numbers from the database.
2. For each serial number, it loads all related data and generates a PDF using the iText-based template engine.
3. All PDFs are saved to the `output/` directory.

### Example Output

```
output/
├── 12345678_abcd1234.pdf
├── 12345679_efgh5678.pdf
└── ...
```

### Customization

- To change the batch size or output directory, edit the batch runner in `PDFBatchGeneratorApplication.java`.
- To add new templates or change PDF content, update the template classes in `src/main/java/com/pdfgenerator/templates/`.


## Database Schema

The application reads certificate and policy data from MSSQL with the following tables:

| Table | Purpose |
|-------|---------|
| `certificate_master` | Core certificate data (policy holder, dates, premiums, tax) |
| `insured_person_details` | Insured members linked to a certificate |
| `cover` | Coverage sections (base, optional, rider covers) |
| `premium_certificate` | Premium certificate details |
| `instrument_detail` | Payment instrument details |

## Configuration

### application.properties

```properties
# Server
server.port=8080

# MSSQL Database
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=master;encrypt=true;trustServerCertificate=true
spring.datasource.username=admin
spring.datasource.password=<password>

# Hibernate auto-creates tables
spring.jpa.hibernate.ddl-auto=update

# Batch optimization
spring.jpa.properties.hibernate.jdbc.batch_size=50
spring.jpa.properties.hibernate.order_inserts=true
spring.jpa.properties.hibernate.order_updates=true

# HikariCP Connection Pool
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.minimum-idle=5
```


## Project Structure

```
src/main/java/com/pdfgenerator/
├── PDFBatchGeneratorApplication.java   # Batch entry point (main)
├── PDFGenerator.java                   # PDF generation engine (iText)
├── entity/                             # JPA entities
├── models/                             # PDF content/config models
├── repository/                         # Spring Data JPA repositories
├── service/                            # Data fetch, batch, and template services
├── templates/                          # PDF templates
└── utils/                              # PDF/image utilities
```


## Performance

- Hibernate batch fetches for efficient DB reads
- HikariCP connection pool for concurrent DB access
- Dedicated thread pool for PDF generation

---

**Last updated: March 2026 — Now generates PDFs directly from database, no API layer.**
