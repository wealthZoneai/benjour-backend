package com.wzgai.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "terms_and_conditions")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TermsAndConditions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String heading;

    @Column(columnDefinition = "TEXT")
    private String conditions;
}
