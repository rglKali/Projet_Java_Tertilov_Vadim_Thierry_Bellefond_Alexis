package org.formation.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String lastName;
    private String firstName;
    private String address;
    private String zipCode;
    private String city;
    private String phone;
    @Enumerated(EnumType.STRING)
    private ClientType type;

    @ManyToOne
    private Advisor advisor;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private CurrentAccount currentAccount;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private SavingsAccount savingsAccount;

    public Client(String lastName, String firstName, String address, String zipCode, String city,
                  String phone, ClientType type, Advisor advisor) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.address = address;
        this.zipCode = zipCode;
        this.city = city;
        this.phone = phone;
        this.type = type;
        this.advisor = advisor;
    }

    public double totalBalance() {
        return currentAccount.getBalance() + savingsAccount.getBalance();
    }
}
