//package com.wzgai.Controller;
//
//import java.util.List;
//import java.util.Map;
//
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.wzgai.Entity.DeliveryBoyDocument;
//import com.wzgai.Service.DeliveryBoyDocumentService;
//
//import lombok.RequiredArgsConstructor;
//
//@RestController
//@RequestMapping("/DeliveryBoy/documents")
//@RequiredArgsConstructor
//public class DeliveryBoyDocumentController {
//
//    private final DeliveryBoyDocumentService documentService;
//
//    private ResponseEntity<?> handleUpload(Runnable uploadTask, String docType) {
//        try {
//            uploadTask.run();
//            return ResponseEntity.ok().build(); // Should not reach here
//        } catch (Exception e) {
//            return ResponseEntity.status(500).body(
//                Map.of(
//                    "error", docType + " upload failed",
//                    "message", getUserFriendlyMessage(e),
//                    "details", e.getMessage()
//                )
//            );
//        }
//    }
//
//    private String getUserFriendlyMessage(Exception e) {
//        String msg = e.getMessage();
//        if (msg.contains("OCR")) {
//            return "Could not read text from image. Please upload a clear, well-lit photo.";
//        }
//        if (msg.contains("Number mismatch")) {
//            return "Document number does not match. Please check and upload the correct document.";
//        }
//        return "Upload failed. Please try again.";
//    }
//
//    @PostMapping("/upload/passport")
//    public ResponseEntity<?> uploadPassport(
//            @RequestParam Long deliveryBoyId,
//            @RequestParam String passportNumber,
//            @RequestParam MultipartFile file) {
//
//        try {
//            DeliveryBoyDocument result = documentService.uploadPassport(deliveryBoyId, passportNumber, file);
//            return ResponseEntity.ok(result);
//        } catch (Exception e) {
//            return handleError(e, "Passport");
//        }
//    }
//
//    @PostMapping("/upload/visa")
//    public ResponseEntity<?> uploadVisa(
//            @RequestParam Long deliveryBoyId,
//            @RequestParam String visaNumber,
//            @RequestParam MultipartFile file) {
//
//        try {
//            DeliveryBoyDocument result = documentService.uploadVisa(deliveryBoyId, visaNumber, file);
//            return ResponseEntity.ok(result);
//        } catch (Exception e) {
//            return handleError(e, "Visa");
//        }
//    }
//
//    @PostMapping("/upload/license")
//    public ResponseEntity<?> uploadDrivingLicense(
//            @RequestParam Long deliveryBoyId,
//            @RequestParam String licenseNumber,
//            @RequestParam MultipartFile file) {
//
//        try {
//            DeliveryBoyDocument result = documentService.uploadDrivingLicense(deliveryBoyId, licenseNumber, file);
//            return ResponseEntity.ok(result);
//        } catch (Exception e) {
//            return handleError(e, "Driving License");
//        }
//    }
//
//    @PostMapping("/upload/vehicleRegistration")
//    public ResponseEntity<?> uploadVehicleRegistration(
//            @RequestParam Long deliveryBoyId,
//            @RequestParam String vehicleRegNumber,
//            @RequestParam MultipartFile file) {
//
//        try {
//            DeliveryBoyDocument result = documentService.uploadVehicleRegistration(deliveryBoyId, vehicleRegNumber, file);
//            return ResponseEntity.ok(result);
//        } catch (Exception e) {
//            return handleError(e, "Vehicle Registration");
//        }
//    }
//
//    private ResponseEntity<?> handleError(Exception e, String docType) {
//        return ResponseEntity.status(500).body(
//            Map.of(
//                "error", docType + " upload failed",
//                "message", getUserFriendlyMessage(e),
//                "details", e.getMessage()
//            )
//        );
//    }
//    
//    
//
//    @GetMapping("/verified/{deliveryBoyId}")
//    public ResponseEntity<?> getVerifiedDocuments(@PathVariable Long deliveryBoyId) {
//        try {
//            List<DeliveryBoyDocument> verifiedDocs = documentService.getVerifiedDocuments(deliveryBoyId);
//            return ResponseEntity.ok(verifiedDocs);
//        } catch (Exception e) {
//            return ResponseEntity.status(404).body(
//                Map.of(
//                    "error", "No verified documents",
//                    "message", "No verified documents found for delivery boy ID: " + deliveryBoyId,
//                    "deliveryBoyId", deliveryBoyId
//                )
//            );
//        }
//    }
//}

package com.wzgai.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.wzgai.Entity.DeliveryBoyDocument;
import com.wzgai.Entity.DocumentStatus;
import com.wzgai.Entity.DocumentType;
import com.wzgai.Service.DeliveryBoyDocumentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/DeliveryBoy/documents")
@RequiredArgsConstructor
public class DeliveryBoyDocumentController {

    private final DeliveryBoyDocumentService service;

    // API 1: Submit Document
    @PostMapping("/submit")
    public ResponseEntity<?> submitDocument(
            @RequestParam Long deliveryBoyId,
            @RequestParam DocumentType documentType,
            @RequestParam String documentNumber,
            @RequestParam MultipartFile file) {

        try {
            DeliveryBoyDocument result = service.submitDocument(
                    deliveryBoyId, documentType, documentNumber, file);

            return ResponseEntity.ok(Map.of(
                    "message", "Document submitted successfully",
                    "document", result
            ));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                    "error", "Submission failed",
                    "message", e.getMessage()
            ));
        }
    }

    // API 2: Update Status (Admin Only)
    @PutMapping("/updateDocumentStatus")
    public ResponseEntity<?> updateStatus(
            @RequestParam Long documentId,
            @RequestParam DocumentStatus status,
            @RequestParam(required = false) String remarks) {

        try {
            DeliveryBoyDocument updated = service.updateDocumentStatus(documentId, status, remarks);
            return ResponseEntity.ok(Map.of(
                    "message", "Status updated to " + status,
                    "document", updated
            ));
        } catch (Exception e) {
            return ResponseEntity.status(404).body(Map.of(
                    "error", "Update failed",
                    "message", e.getMessage()
            ));
        }
    }
    
 // GET: All documents for a delivery boy
    @GetMapping("/GetAllDocumets-deliveryboy")
    public ResponseEntity<?> getDocumentsByDeliveryBoyId(@RequestParam Long deliveryBoyId) {
        try {
            List<DeliveryBoyDocument> docs = service.getDocumentsByDeliveryBoyId(deliveryBoyId);

            if (docs.isEmpty()) {
                return ResponseEntity.ok(Map.of(
                    "message", "No documents found for delivery boy ID: " + deliveryBoyId,
                    "deliveryBoyId", deliveryBoyId,
                    "documents", List.of()
                ));
            }

            return ResponseEntity.ok(Map.of(
                "message", "Documents retrieved successfully",
                "deliveryBoyId", deliveryBoyId,
                "count", docs.size(),
                "documents", docs
            ));

        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                "error", "Failed to fetch documents",
                "message", e.getMessage()
            ));
        }
    }
    
    
 // GET: All documents (Admin)
    @GetMapping("/GetAllDeliveryBoyDocuments")
    public ResponseEntity<?> getAllDocuments() {
        try {
            List<DeliveryBoyDocument> docs = service.getAllDocuments();
            return ResponseEntity.ok(Map.of(
                "message", "All documents retrieved",
                "totalCount", docs.size(),
                "documents", docs
            ));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                "error", "Failed to fetch all documents",
                "message", e.getMessage()
            ));
        }
    }

    // GET: Approved or Not Approved
    @GetMapping("/by-status")
    public ResponseEntity<?> getDocumentsByStatus(@RequestParam String status) {
        try {
            List<DeliveryBoyDocument> docs = service.getDocumentsByApprovalStatus(status);

            String message = switch (status.toLowerCase()) {
                case "approved" -> "Approved documents retrieved";
                case "rejected" -> "Rejected documents retrieved";
                case "not_approved" -> "Not approved documents retrieved";
                default -> "Documents retrieved";
            };

            return ResponseEntity.ok(Map.of(
                "message", message,
                "count", docs.size(),
                "status", status,
                "documents", docs
            ));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of(
                "error", "Invalid parameter",
                "message", e.getMessage(),
                "validValues", List.of("approved", "rejected", "not_approved")
            ));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                "error", "Server error",
                "message", e.getMessage()
            ));
        }
    }
}

//get all documents 
//get all approved and not approved


