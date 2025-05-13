
package com.example.borrower.api;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record BorrowerDTO(
        @NotBlank String name,
        @Email String email,
        @NotBlank String ssnMasked
) {}
