package org.formation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.formation.entity.ClientType;

public record ClientUpdateDto(@NotBlank(message = "Ne peut être vide") String lastName,
		@NotBlank(message = "Ne peut être vide") String firstName, String address, String zipCode, String city,
		String phone, @NotNull(message = "INDIVIDUAL ou BUSINESS") ClientType type) {
}
