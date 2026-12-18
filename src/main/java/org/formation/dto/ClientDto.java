package org.formation.dto;

import org.formation.entity.ClientType;

public record ClientDto(Long id, String lastName, String firstName, String address, String zipCode, String city,
		String phone, ClientType type, Long advisorId, AccountDto currentAccount, AccountDto savingsAccount) {
}
