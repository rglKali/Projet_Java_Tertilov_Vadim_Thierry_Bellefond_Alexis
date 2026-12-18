package org.formation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.formation.entity.CardType;
import org.formation.entity.ClientType;

public record ClientCreateDto(@NotBlank(message = "Ne peut être vide") String lastName,
		@NotBlank(message = "Ne peut être vide") String firstName, String address, String zipCode, String city,
		String phone, @NotNull(message = "INDIVIDUAL ou BUSINESS") ClientType type,
		@NotNull(message = "id required") Long advisorId, CardType cardType) {
}
