package org.formation.repository;

import java.util.List;

import org.formation.entity.BankCard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankCardRepository extends JpaRepository<BankCard, Long> {
    List<BankCard> findByCurrentAccountId(Long currentAccountId);
}
