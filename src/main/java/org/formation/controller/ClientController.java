package org.formation.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.formation.dto.ClientCreateDto;
import org.formation.dto.ClientDto;
import org.formation.dto.ClientUpdateDto;
import org.formation.service.ClientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
public class ClientController {

	private final ClientService service;

	@GetMapping
	List<ClientDto> clients() {
		return service.allClients();
	}

	@GetMapping("{id}")
	ResponseEntity<ClientDto> client(@PathVariable Long id) {
		return service.getClient(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	ClientDto createClient(@RequestBody @Valid ClientCreateDto dto) {
		return service.createClient(dto);
	}

	@PatchMapping("{id}")
	ResponseEntity<ClientDto> updateClient(@PathVariable Long id, @RequestBody ClientUpdateDto dto) {
		return service.updateClient(id, dto).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("{id}")
	ResponseEntity<Void> deleteClient(@PathVariable Long id) {
		if (service.deleteClient(id)) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
}
