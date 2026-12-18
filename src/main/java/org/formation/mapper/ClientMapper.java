package org.formation.mapper;

import org.formation.dto.AccountDto;
import org.formation.dto.ClientCreateDto;
import org.formation.dto.ClientDto;
import org.formation.dto.ClientUpdateDto;
import org.formation.entity.Account;
import org.formation.entity.Client;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface ClientMapper {

	@Mapping(target = "advisorId", source = "advisor.id")
	ClientDto toDto(Client client);

	AccountDto toDto(Account account);

	Client toEntity(ClientCreateDto dto);

	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	void updateEntity(@MappingTarget Client client, ClientUpdateDto dto);
}
