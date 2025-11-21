//package com.wzgai.Entity;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.EnumType;
//import jakarta.persistence.Enumerated;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//@Entity
//@Getter
//@Setter
//@AllArgsConstructor
//@NoArgsConstructor
//@Builder
//public class DeliveryBoyDocument {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private Long deliveryBoyId;
//
//    @Enumerated(EnumType.STRING)
//    private DocumentType documentType; // PASSPORT, VISA, AADHAR, LICENSE
//
//    private String documentNumber;     // extracted by OCR
//
//    private String documentImageUrl;   // stored path
//
//    private String verificationRemarks; // admin remarks (verified/rejected/pending)
//    
//    @Column(nullable = false)
//    private String status; // APPROVED | NOT_VERIFIED
//
//}


package com.wzgai.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DeliveryBoyDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long deliveryBoyId;

    @Enumerated(EnumType.STRING)
    private DocumentType documentType; // PASSPORT, VISA, LICENSE, etc.

    private String documentNumber;

    private String documentImageUrl; // Local file path: K:/BenjourImageStorage/...

    private String verificationRemarks;

    // UPDATED: Use enum + default value
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private DocumentStatus status = DocumentStatus.PENDING_VERIFICATION;
}


