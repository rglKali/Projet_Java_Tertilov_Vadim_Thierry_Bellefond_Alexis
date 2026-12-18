package org.formation.config;

import lombok.RequiredArgsConstructor;
import org.formation.entity.Advisor;
import org.formation.entity.Agency;
import org.formation.entity.BankCard;
import org.formation.entity.CardType;
import org.formation.entity.Client;
import org.formation.entity.ClientType;
import org.formation.entity.CurrentAccount;
import org.formation.entity.Manager;
import org.formation.entity.SavingsAccount;
import org.formation.repository.AdvisorRepository;
import org.formation.repository.AgencyRepository;
import org.formation.repository.BankCardRepository;
import org.formation.repository.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataInit implements CommandLineRunner {

    private final AgencyRepository agencyRepository;
    private final AdvisorRepository advisorRepository;
    private final ClientRepository clientRepository;
    private final BankCardRepository cardRepository;

    @Override
    public void run(String... args) {
        Agency paris = agencyRepository
                .save(new Agency("PAR01", LocalDate.of(2010, 3, 15), new Manager("Durand", "Martine")));
        Agency lyon = agencyRepository
                .save(new Agency("LYO02", LocalDate.of(2018, 9, 1), new Manager("Benali", "Karim")));

        Advisor vadim = advisorRepository.save(new Advisor("Vadim", "Vadim", paris));
        Advisor alexis = advisorRepository.save(new Advisor("Alexis", "Alexis", paris));
        Advisor youri = advisorRepository.save(new Advisor("Youri", "Youri", lyon));

        Client louis = new Client("Luois", "Luois", "12 place du Concorde", "99123", "Paris", "012938123",
                ClientType.INDIVIDUAL, vadim);
        louis.setCurrentAccount(new CurrentAccount("C0001", 2523));
        louis.setSavingsAccount(new SavingsAccount("S0001", 12398));
        clientRepository.save(louis);

        Client sophie = new Client("Sophie", "Sophie", "3 avenue du Louvre", "75016", "Paris", "12O319239",
                ClientType.INDIVIDUAL, alexis);
        sophie.setCurrentAccount(new CurrentAccount("C0002", 1238));
        sophie.setSavingsAccount(new SavingsAccount("S0002", 9999999));
        clientRepository.save(sophie);

        Client marie = new Client("Marie", "Marie", "8 place du Monde", "69992", "Lyon", "1209381209",
                ClientType.BUSINESS, youri);
        marie.setCurrentAccount(new CurrentAccount("C0003", -800));
        marie.setSavingsAccount(new SavingsAccount("S0003", 0));
        clientRepository.save(marie);

        cardRepository.save(new BankCard("4970100000000001", CardType.VISA_ELECTRON, louis.getCurrentAccount()));
        cardRepository.save(new BankCard("4970100000000002", CardType.VISA_PREMIER, sophie.getCurrentAccount()));
    }
}
