package com.wzgai.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wzgai.Entity.TermsAndConditions;
import com.wzgai.Service.TermsAndConditionsService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/TermsAndConditions")
@RequiredArgsConstructor
public class TermsAndConditionsController {

    private final TermsAndConditionsService service;

    // POST API - Create Terms and Conditions
    @PostMapping("/saveConditions")
    public ResponseEntity<TermsAndConditions> createTerms(@RequestBody TermsAndConditions tnc) {
        TermsAndConditions saved = service.createTerms(tnc);
        return ResponseEntity.ok(saved);
    }

    // GET API - Get All Terms and Conditions
    @GetMapping("/GetAllTermsAndConditions")
    public ResponseEntity<List<TermsAndConditions>> getAllTerms() {
        return ResponseEntity.ok(service.getAllTerms());
    }
    
 // GET BY ID
    @GetMapping("/GetById/{id}")
    public ResponseEntity<TermsAndConditions> getTermsById(@PathVariable Long id) {
        TermsAndConditions tnc = service.getById(id);
        if (tnc == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(tnc);
    }

    // UPDATE BY ID
    @PutMapping("/UpdateById/{id}")
    public ResponseEntity<TermsAndConditions> updateTerms(
            @PathVariable Long id,
            @RequestBody TermsAndConditions updatedTerms) {

        TermsAndConditions tnc = service.updateTerms(id, updatedTerms);

        if (tnc == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(tnc);
    }

    // DELETE BY ID
    @DeleteMapping("/DeleteById/{id}")
    public ResponseEntity<String> deleteTerms(@PathVariable Long id) {
        boolean deleted = service.deleteTerms(id);

        if (!deleted) {
            return ResponseEntity.status(404).body("Terms and Conditions not found");
        }

        return ResponseEntity.ok("Deleted Successfully");
    }

}
