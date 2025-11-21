package com.wzgai.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wzgai.Entity.Faq;
import com.wzgai.Service.FaqService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/FAQ")
@RequiredArgsConstructor
public class FaqController {

    private final FaqService faqService;

    
    @PostMapping("/SaveFaq")
    public ResponseEntity<Faq> addFaq(@RequestBody Faq faq) {
        return ResponseEntity.ok(faqService.addFaq(faq));
    }

    
    @GetMapping("/GetAll")
    public ResponseEntity<List<Faq>> getAllFaq() {
        return ResponseEntity.ok(faqService.getAll());
    }

   
    @GetMapping("/GetById/{id}")
    public ResponseEntity<Faq> getFaqById(@PathVariable Long id) {
        return ResponseEntity.ok(faqService.getById(id));
    }

   
    @PutMapping("/UpdateById/{id}")
    public ResponseEntity<Faq> updateFaq(@PathVariable Long id, @RequestBody Faq faq) {
        return ResponseEntity.ok(faqService.updateFaq(id, faq));
    }

    
    @DeleteMapping("/DeleteById/{id}")
    public ResponseEntity<String> deleteFaq(@PathVariable Long id) {
        faqService.deleteFaq(id);
        return ResponseEntity.ok("FAQ deleted successfully");
    }
}
