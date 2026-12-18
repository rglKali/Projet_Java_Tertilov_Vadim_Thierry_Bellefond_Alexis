package org.formation.service;

import lombok.RequiredArgsConstructor;
import org.formation.dto.TransferDto;
import org.formation.entity.Account;
import org.formation.entity.Transaction;
import org.formation.exception.BusinessException;
import org.formation.repository.AccountRepository;
import org.formation.repository.TransactionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TransferService {

	private final AccountRepository accountRepository;
	private final TransactionRepository transactionRepository;

	@Transactional
	public void transfer(TransferDto dto) {
		if (dto.fromAccountNumber().equals(dto.toAccountNumber()))
			throw new BusinessException("Source and target accounts must differ");

		Account from = find(dto.fromAccountNumber());
		Account to = find(dto.toAccountNumber());

		if (!from.canWithdraw(dto.amount()))
			throw new BusinessException("Insufficient funds");

		from.setBalance(from.getBalance() - dto.amount());
		to.setBalance(to.getBalance() + dto.amount());

		transactionRepository.save(new Transaction(dto.fromAccountNumber(), dto.toAccountNumber(), dto.amount()));
	}

	@Transactional(readOnly = true)
	public Page<Transaction> transactions(Pageable pageable) {
		return transactionRepository.findAll(pageable);
	}

	private Account find(String accountNumber) {
		return accountRepository.findByAccountNumber(accountNumber)
				.orElseThrow(() -> new BusinessException("Account " + accountNumber + " not found"));
	}
}
