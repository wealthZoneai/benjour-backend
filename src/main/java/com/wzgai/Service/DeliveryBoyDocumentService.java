//package com.wzgai.Service;
//
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//import java.util.List;
//import java.util.Map;
//
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.wzgai.Entity.DeliveryBoyDocument;
//import com.wzgai.Entity.DocumentType;
//import com.wzgai.Repository.DeliveryBoyDocumentRepository;
//import com.wzgai.Util.OCRUtil;
//
//import lombok.RequiredArgsConstructor;
//
//@Service
//@RequiredArgsConstructor
//public class DeliveryBoyDocumentService {
//
//    private final DeliveryBoyDocumentRepository repository;
//    private final OCRUtil ocrUtil;
//
//    private DeliveryBoyDocument handleDocumentUpload(DocumentType type,
//                                                     Long deliveryBoyId,
//                                                     String number,
//                                                     MultipartFile file) throws Exception {
//
//        DeliveryBoyDocument existingDocument =
//                repository.findByDeliveryBoyIdAndDocumentType(deliveryBoyId, type);
//
//        Path uploadDir = Paths.get("K:/BenjourImageStorage");
//        Files.createDirectories(uploadDir);
//
//        String storedFileName = type + "_" + System.currentTimeMillis() + "_" + file.getOriginalFilename();
//        Path savedPath = uploadDir.resolve(storedFileName);
//
//        DeliveryBoyDocument result = null;
//        boolean fileSaved = false;
//
//        try {
//            // Save file
//            Files.write(savedPath, file.getBytes());
//            fileSaved = true;
//
//            // OCR & Extract
//            String ocrText = ocrUtil.extractTextFromImage(savedPath.toString());
//            String extractedNumber = ocrUtil.extractDocumentNumber(ocrText, type.toString());
//
//            // ✅ FIXED: Clean input properly
//            String cleanedExtracted = extractedNumber != null ? extractedNumber.replaceAll("[^A-Z0-9]", "") : null;
//            String cleanedInput = number.replaceAll("[^A-Z0-9]", "");
//
//            // DEBUG LOGS
//            System.out.println("=== OCR DEBUG: " + type + " ===");
//            System.out.println("Raw OCR Text: " + ocrText);
//            System.out.println("Extracted: '" + extractedNumber + "'");
//            System.out.println("Cleaned OCR: '" + cleanedExtracted + "'");
//            System.out.println("Cleaned Input: '" + cleanedInput + "'");
//            System.out.println("Match: " + (cleanedExtracted != null && cleanedExtracted.equalsIgnoreCase(cleanedInput)));
//            System.out.println("=======================");
//
//            boolean matched = cleanedExtracted != null && cleanedExtracted.equalsIgnoreCase(cleanedInput);
//
//            if (!matched) {
//                result = DeliveryBoyDocument.builder()
//                        .deliveryBoyId(deliveryBoyId)
//                        .documentType(type)
//                        .documentNumber(number)
//                        .status("NOT_VERIFIED")
//                        .verificationRemarks(
//                            cleanedExtracted == null
//                                ? "Number not found in document. Please upload correct " + type.name() + "."
//                                : "Number mismatch: OCR extracted '" + cleanedExtracted + "', expected '" + cleanedInput + "'"
//                        )
//                        .build();
//                return result; // File will be deleted in finally
//            }
//
//            // Success: Update or create
//            if (existingDocument != null) {
//                if (existingDocument.getDocumentImageUrl() != null) {
//                    Files.deleteIfExists(Paths.get(existingDocument.getDocumentImageUrl()));
//                }
//                existingDocument.setDocumentNumber(number);
//                existingDocument.setDocumentImageUrl(savedPath.toString());
//                existingDocument.setStatus("VERIFIED");
//                existingDocument.setVerificationRemarks("Document Verified via OCR");
//                result = repository.save(existingDocument);
//            } else {
//                DeliveryBoyDocument newDoc = DeliveryBoyDocument.builder()
//                        .deliveryBoyId(deliveryBoyId)
//                        .documentType(type)
//                        .documentNumber(number)
//                        .documentImageUrl(savedPath.toString())
//                        .status("VERIFIED")
//                        .verificationRemarks("Document Verified via OCR")
//                        .build();
//                result = repository.save(newDoc);
//            }
//
//            return result;
//
//        } catch (Exception e) {
//            if (fileSaved) {
//                Files.deleteIfExists(savedPath);
//            }
//            throw e;
//        } finally {
//            if (result != null && "NOT_VERIFIED".equals(result.getStatus()) && fileSaved) {
//                Files.deleteIfExists(savedPath);
//            }
//        }
//    }
//
//    // INDIVIDUAL APIs
//    public DeliveryBoyDocument uploadPassport(Long id, String number, MultipartFile file) throws Exception {
//        return handleDocumentUpload(DocumentType.PASSPORT, id, number, file);
//    }
//
//    public DeliveryBoyDocument uploadVisa(Long id, String number, MultipartFile file) throws Exception {
//        return handleDocumentUpload(DocumentType.VISA, id, number, file);
//    }
//
//    public DeliveryBoyDocument uploadDrivingLicense(Long id, String number, MultipartFile file) throws Exception {
//        return handleDocumentUpload(DocumentType.DRIVING_LICENSE, id, number, file);
//    }
//
//    public DeliveryBoyDocument uploadVehicleRegistration(Long id, String number, MultipartFile file) throws Exception {
//        return handleDocumentUpload(DocumentType.VEHICLE_REGISTRATION, id, number, file);
//    }
//
//    public List<DeliveryBoyDocument> getVerifiedDocuments(Long deliveryBoyId) {
//        List<DeliveryBoyDocument> verifiedDocs = repository.findVerifiedDocumentsByDeliveryBoyId(deliveryBoyId);
//        if (verifiedDocs.isEmpty()) {
//            throw new RuntimeException("No verified documents found for delivery boy ID: " + deliveryBoyId);
//        }
//        return verifiedDocs;
//    }
//}

package com.wzgai.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.wzgai.Entity.DeliveryBoyDocument;
import com.wzgai.Entity.DocumentStatus;
import com.wzgai.Entity.DocumentType;
import com.wzgai.Repository.DeliveryBoyDocumentRepository;
import com.wzgai.Util.FileUploadUtility;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DeliveryBoyDocumentService {

    private final DeliveryBoyDocumentRepository repository;
    private final FileUploadUtility fileUploadUtility;

    // API 1: Submit Document
    public DeliveryBoyDocument submitDocument(
            Long deliveryBoyId,
            DocumentType documentType,
            String documentNumber,
            MultipartFile file) {

        String folder = "deliveryboy_" + deliveryBoyId;
        String imagePath = fileUploadUtility.uploadFile(file, folder);

        DeliveryBoyDocument doc = DeliveryBoyDocument.builder()
                .deliveryBoyId(deliveryBoyId)
                .documentType(documentType)
                .documentNumber(documentNumber)
                .documentImageUrl(imagePath)
                .status(DocumentStatus.PENDING_VERIFICATION)
                .verificationRemarks("Awaiting admin verification")
                .build();

        return repository.save(doc);
    }

    // API 2: Update Status
    public DeliveryBoyDocument updateDocumentStatus(
            Long documentId,
            DocumentStatus status,
            String remarks) {

        DeliveryBoyDocument doc = repository.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Document not found: " + documentId));

        doc.setStatus(status);
        doc.setVerificationRemarks(remarks != null ? remarks : getDefaultRemark(status));
        return repository.save(doc);
    }

    private String getDefaultRemark(DocumentStatus status) {
        return switch (status) {
            case APPROVED -> "Document approved by admin";
            case REJECTED -> "Document rejected by admin";
            default -> "Status updated";
        };
    }
    
 // Get all documents for a delivery boy
    public List<DeliveryBoyDocument> getDocumentsByDeliveryBoyId(Long deliveryBoyId) {
        return repository.findByDeliveryBoyId(deliveryBoyId);
    }
    
 // GET ALL DOCUMENTS
    public List<DeliveryBoyDocument> getAllDocuments() {
        return repository.findAll();
    }

    // GET APPROVED OR NOT APPROVED
 // GET APPROVED, REJECTED, OR NOT_APPROVED
    public List<DeliveryBoyDocument> getDocumentsByApprovalStatus(String statusParam) {
        return switch (statusParam.toLowerCase()) {
            case "approved" -> repository.findByStatus(DocumentStatus.APPROVED);
            case "rejected" -> repository.findByStatus(DocumentStatus.REJECTED);
            case "not_approved" -> repository.findByStatusNot(DocumentStatus.APPROVED);
            default -> throw new IllegalArgumentException(
                "Invalid status. Use 'approved', 'rejected', or 'not_approved'");
        };
    }
    
    
}
