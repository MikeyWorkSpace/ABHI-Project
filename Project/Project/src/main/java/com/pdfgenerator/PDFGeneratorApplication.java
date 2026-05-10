package com.pdfgenerator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import com.pdfgenerator.service.TemplateGenerationService;
import com.pdfgenerator.service.PDFDataService;

/**
 * Spring Boot Application entry point
 * Enables REST API for PDF generation
 */
@SpringBootApplication
public class PDFGeneratorApplication {
    public static void main(String[] args) {
        SpringApplication.run(PDFGeneratorApplication.class, args);
    }

    /**
     * CommandLineRunner to generate PDFs from database table data on startup
     */
    @Bean
    public CommandLineRunner generatePdfsOnStartup(TemplateGenerationService templateGenerationService, PDFDataService pdfDataService) {
        return args -> {
            System.out.println("[PDFGenerator] Generating PDFs from database table data on startup...");
            var allSerialNumbers = pdfDataService.getAllPolicySerialNumbers();
            var countOfData = pdfDataService.countPendingSerialNumbers();
            System.out.println("Total records with PENDING status: " + countOfData);
            templateGenerationService.generateAllPdfsBatch(allSerialNumbers);
            System.out.println("[PDFGenerator] Batch PDF generation triggered for all records.");
        };
    }
}
