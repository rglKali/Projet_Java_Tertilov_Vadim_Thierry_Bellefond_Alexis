package org.formation.repository;

import org.formation.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
	boolean existsByAccountNumber(String accountNumber);
}
