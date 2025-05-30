
package com.example.payment.api;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record PaymentDTO(
        @NotNull Long loanId,
        @NotNull @Min(1) BigDecimal amount
) {}
