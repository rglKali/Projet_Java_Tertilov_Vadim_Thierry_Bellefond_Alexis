package org.formation.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class CurrentAccount extends Account {

    private double maxDebt = 1000;

    public CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public boolean canWithdraw(double amount) {
        return getBalance() - amount >= -maxDebt;
    }
}
