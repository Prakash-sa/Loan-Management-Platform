
package com.example.loan.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Loan {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Long borrowerId;

    @NotNull
    private BigDecimal principal;

    private int creditScore;

    private String creditGrade;

    @Builder.Default
    private OffsetDateTime createdAt = OffsetDateTime.now();
}
