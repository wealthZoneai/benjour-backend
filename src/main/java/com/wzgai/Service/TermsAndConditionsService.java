package com.wzgai.Service;
 
import java.util.List;
import org.springframework.stereotype.Service;
import com.wzgai.Entity.TermsAndConditions;
import com.wzgai.Repository.TermsAndConditionsRepository;
import lombok.RequiredArgsConstructor;
 
@Service
@RequiredArgsConstructor
public class TermsAndConditionsService {
 
    private final TermsAndConditionsRepository repo;
 
    public TermsAndConditions createTerms(TermsAndConditions tnc) {
        return repo.save(tnc);
    }
 
    public List<TermsAndConditions> getAllTerms() {
        return repo.findAll();
    }
    
    public TermsAndConditions getById(Long id) {
        return repo.findById(id).orElse(null);
    }
 
    public TermsAndConditions updateTerms(Long id, TermsAndConditions updatedTerms) {
        return repo.findById(id).map(existing -> {
            if(updatedTerms.getHeading()!=null) {  // value!=null  
            	existing.setHeading(updatedTerms.getHeading());
            }
            if(updatedTerms.getConditions()!=null) {
                existing.setConditions(updatedTerms.getConditions());
            }
            return repo.save(existing);
        }).orElse(null);
    }
 
    public boolean deleteTerms(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
 
}
 
 