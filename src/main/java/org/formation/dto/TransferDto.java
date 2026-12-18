package org.formation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record TransferDto(
        @NotBlank(message = "Source account is required")
        String fromAccountNumber,
        @NotBlank(message = "Target account is required")
        String toAccountNumber,
        @Positive(message = "Amount must be positive")
        double amount
) { }
