package org.formation.dto;

import org.formation.entity.ClientType;

public record ClientUpdateDto(String lastName, String firstName, String address, String zipCode, String city,
		String phone, ClientType type) {
}
