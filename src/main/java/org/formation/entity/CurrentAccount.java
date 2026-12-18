package org.formation.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class CurrentAccount extends Account {

    private double maxDebt = 1000;

    @OneToMany(mappedBy = "bank_card", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BankCard> cards = new ArrayList<>();

    public CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public boolean canWithdraw(double amount) {
        return getBalance() - amount >= -maxDebt;
    }
}
