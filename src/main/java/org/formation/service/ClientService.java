package org.formation.service;

import java.util.List;
import java.util.Optional;

import org.formation.dto.ClientCreateDto;
import org.formation.dto.ClientDto;
import org.formation.dto.ClientUpdateDto;
import org.formation.entity.Advisor;
import org.formation.entity.BankCard;
import org.formation.entity.Client;
import org.formation.entity.CurrentAccount;
import org.formation.entity.SavingsAccount;
import org.formation.mapper.ClientMapper;
import org.formation.repository.AdvisorRepository;
import org.formation.repository.BankCardRepository;
import org.formation.repository.ClientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;
    private final AdvisorRepository advisorRepository;
    private final BankCardRepository cardRepository;
    private final ClientMapper mapper;

    @Transactional(readOnly = true)
    public List<ClientDto> allClients() {
        return clientRepository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public Optional<ClientDto> getClient(Long id) {
        return clientRepository.findById(id).map(mapper::toDto);
    }

    @Transactional
    public ClientDto createClient(ClientCreateDto dto) {
        Advisor advisor = advisorRepository.findById(dto.advisorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Advisor not found"));

        if (clientRepository.countByAdvisorId(advisor.getId()) >= 10)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This advisor already has 10 clients");

        Client client = mapper.toEntity(dto);
        client.setAdvisor(advisor);
        client.setCurrentAccount(new CurrentAccount("FR" + (int) (Math.random() * 100000000), 0));
        client.setSavingsAccount(new SavingsAccount("FR" + (int) (Math.random() * 100000000), 0));
        Client saved = clientRepository.save(client);

        if (dto.cardType() != null)
            cardRepository.save(new BankCard("4970" + (int) (Math.random() * 100000000), dto.cardType(),
                    saved.getCurrentAccount()));

        return mapper.toDto(saved);
    }

    @Transactional
    public Optional<ClientDto> updateClient(Long id, ClientUpdateDto dto) {
        return clientRepository.findById(id).map(existing -> {
            mapper.updateEntity(existing, dto);
            return mapper.toDto(existing);
        });
    }

    @Transactional
    public boolean deleteClient(Long id) {
        Optional<Client> client = clientRepository.findById(id);
        if (client.isEmpty())
            return false;

        for (BankCard card : cardRepository.findByCurrentAccountId(client.get().getCurrentAccount().getId())) {
            card.setActive(false);
            card.setCurrentAccount(null);
        }

        clientRepository.delete(client.get());
        return true;
    }
}
