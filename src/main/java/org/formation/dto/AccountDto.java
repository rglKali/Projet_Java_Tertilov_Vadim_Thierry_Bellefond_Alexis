package org.formation.dto;

import java.time.LocalDate;

public record AccountDto(Long id, String accountNumber, double balance, LocalDate openingDate) {
}
