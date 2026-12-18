package org.formation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class BankCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cardNumber;
    @Enumerated(EnumType.STRING)
    private CardType type;
    private boolean active = true;

    @ManyToOne(fetch = FetchType.LAZY)
    private CurrentAccount currentAccount;

    public BankCard(String cardNumber, CardType type, CurrentAccount currentAccount) {
        this.cardNumber = cardNumber;
        this.type = type;
        this.currentAccount = currentAccount;
    }
}
