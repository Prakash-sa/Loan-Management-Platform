
package com.example.loan.api;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record LoanDTO(
        @NotNull Long borrowerId,
        @NotNull @Min(1000) BigDecimal principal
) {}
