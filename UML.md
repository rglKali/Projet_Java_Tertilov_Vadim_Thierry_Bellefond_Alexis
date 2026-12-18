```mermaid
classDiagram
    class Agency {
        String id
        LocalDate creationDate
    }
    class Manager {
        Long id
        String lastName
        String firstName
    }
    class Advisor {
        Long id
        String lastName
        String firstName
    }
    class Client {
        Long id
        String lastName
        String firstName
        String address
        String zipCode
        String city
        String phone
        ClientType type
        totalBalance() double
    }
    class Account {
        <<abstract>>
        Long id
        String accountNumber
        double balance
        LocalDate openingDate
        canWithdraw(double amount) boolean
    }
    class CurrentAccount {
        double maxDebt = 1000
    }
    class SavingsAccount {
        double rate = 0.03
    }
    class BankCard {
        Long id
        String cardNumber
        CardType type
        boolean active
    }
    class Investment {
        Long id
        StockExchange stockExchange
        double amount
        LocalDate date
    }
    class Transaction {
        Long id
        String fromAccountNumber
        String toAccountNumber
        double amount
        LocalDateTime date
    }
    class ClientType {
        <<enumeration>>
        INDIVIDUAL
        BUSINESS
    }
    class CardType {
        <<enumeration>>
        VISA_ELECTRON
        VISA_PREMIER
    }
    class StockExchange {
        <<enumeration>>
        PARIS
        NEW_YORK
        TOKYO
    }

    Agency "1" *-- "0..1" Manager
    Agency "1" -- "*" Advisor
    Advisor "1" -- "0..10" Client
    Client "1" -- "1" CurrentAccount
    Client "1" -- "1" SavingsAccount
    Account <|-- CurrentAccount
    Account <|-- SavingsAccount
    CurrentAccount "1" -- "*" BankCard
    Client "1" -- "*" Investment
```
