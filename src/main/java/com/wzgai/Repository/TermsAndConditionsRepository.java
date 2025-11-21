package com.wzgai.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.wzgai.Entity.TermsAndConditions;

@Repository
public interface TermsAndConditionsRepository extends JpaRepository<TermsAndConditions, Long> {

}
