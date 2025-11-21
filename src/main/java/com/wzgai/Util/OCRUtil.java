//package com.wzgai.Util;
//
//import java.io.File;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.regex.Matcher;
//import java.util.regex.Pattern;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import net.sourceforge.tess4j.ITesseract;
//import net.sourceforge.tess4j.Tesseract;
//import net.sourceforge.tess4j.TesseractException;
//
//@Component
//public class OCRUtil {
//
//    @Value("${tesseract.datapath:C:/Program Files/Tesseract-OCR/tessdata}")
//    private String tessdataPath;
//
//    // =============================================
//    // OCR TEXT EXTRACTION
//    // =============================================
//    public String extractTextFromImage(String imagePath) {
//        ITesseract tesseract = new Tesseract();
//        tesseract.setDatapath(tessdataPath);
//        tesseract.setLanguage("eng");
//        tesseract.setPageSegMode(3);
//        tesseract.setTessVariable("tessedit_char_whitelist",
//                "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789/<>-:");
//
//        try {
//            String result = tesseract.doOCR(new File(imagePath));
//            return result != null ? result : "";
//        } catch (TesseractException e) {
//            System.err.println("OCR FAILED: " + e.getMessage());
//            throw new RuntimeException("OCR extraction failed: " + e.getMessage(), e);
//        }
//    }
//
//    // =============================================
//    // DOCUMENT NUMBER EXTRACTOR – RAW OCR ONLY
//    // =============================================
//    public String extractDocumentNumber(String ocrText, String documentType) {
//        if (ocrText == null || ocrText.isBlank()) return null;
//
//        Map<String, java.util.function.BiFunction<String, String, String>> extractors = new HashMap<>();
//
//        // ==================== VISA (MRZ) ====================
//        extractors.put("VISA", (text, type) -> {
//            String[] lines = text.split("\\r?\\n");
//            for (String line : lines) {
//                String cleanLine = line.toUpperCase().trim();
//                // Look for Z + exactly 7 digits in MRZ
//                Matcher m = Pattern.compile("Z[0-9]{7}").matcher(cleanLine);
//                if (m.find()) {
//                    return m.group(); // e.g., Z4253401 or 24253401
//                }
//            }
//            return null;
//        });
//
//        // ==================== PASSPORT ====================
//        extractors.put("PASSPORT", (text, type) -> {
//            String fullText = text.toUpperCase();
//            String[] keywords = {"PASSPORT NO", "PASSPORT #", "PASSPORT NUMBER",
//                                 "PP NO", "PPNO", "PASSPORT:", "NO[\\.]*"};
//            for (String kw : keywords) {
//                String regex = kw + "[\\s:]*([A-Z]{1,2}[0-9]{7,9})";
//                Matcher m = Pattern.compile(regex).matcher(fullText);
//                if (m.find()) {
//                    return m.group(1); 
//                }
//            }
//            // Fallback: direct match
//            Matcher m = Pattern.compile("\\b([A-Z]{1,2}[0-9]{7,9})\\b").matcher(fullText);
//            return m.find() ? m.group(1) : null;
//        });
//
//        // ==================== DRIVING LICENSE ====================
//        extractors.put("DRIVING_LICENSE", (text, type) -> {
//            Matcher m = Pattern.compile("\\b([A-Z]{1,2}[- ]?[0-9A-Z]{6,15})\\b")
//                              .matcher(text.toUpperCase());
//            return m.find() ? m.group().replaceAll("[^A-Z0-9]", "") : null;
//        });
//
//        // ==================== VEHICLE REGISTRATION ====================
//        extractors.put("VEHICLE_REGISTRATION", (text, type) -> {
//            String fullText = text.toUpperCase();
//
//            // 1. Keyword + number
//            String[] keywords = {"REGISTRATION NO", "REGISTRATION #", "REG NO", "NO[\\.]*"};
//            for (String kw : keywords) {
//                String regex = kw + "[\\s:]*([A-Z0-9]{6,15})";
//                Matcher m = Pattern.compile(regex).matcher(fullText);
//                if (m.find()) {
//                    return m.group(1);
//                }
//            }
//
//            // 2. Pure number (6–15 digits)
//            Matcher m = Pattern.compile("\\b([0-9]{6,15})\\b").matcher(fullText);
//            if (m.find()) {
//                return m.group(1);
//            }
//
//            // 3. Old format
//            m = Pattern.compile("\\b([A-Z]{1,3}[- ]?[0-9]{1,4}[- ]?[A-Z]{1,3})\\b").matcher(fullText);
//            return m.find() ? m.group(1).replaceAll("[^A-Z0-9]", "") : null;
//        });
//
//        // Execute
//        var extractor = extractors.get(documentType.toUpperCase());
//        if (extractor == null) return null;
//
//        String raw = extractor.apply(ocrText, documentType);
//        return raw != null ? raw.replaceAll("[^A-Z0-9]", "").trim() : null;
//    }
//}