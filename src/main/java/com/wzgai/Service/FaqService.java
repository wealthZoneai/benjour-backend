package com.wzgai.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.wzgai.Entity.Faq;
import com.wzgai.Repository.FaqRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FaqService {

    private final FaqRepository faqRepository;

    public Faq addFaq(Faq faq) {
        return faqRepository.save(faq);
    }

    public List<Faq> getAll() {
        return faqRepository.findAll();
    }

    public Faq getById(Long id) {
        return faqRepository.findById(id).orElse(null);
    }

    public Faq updateFaq(Long id, Faq updatedFaq) {
        Faq existing = faqRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setQuestion(updatedFaq.getQuestion());
            existing.setAnswer(updatedFaq.getAnswer());
            return faqRepository.save(existing);
        }
        return null;
    }

    public void deleteFaq(Long id) {
        faqRepository.deleteById(id);
    }
}
