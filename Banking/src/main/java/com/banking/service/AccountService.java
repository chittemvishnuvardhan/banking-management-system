package com.banking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.banking.entity.Account;
import com.banking.repository.AccountRepository;

import jakarta.transaction.Transactional;

@Service
public class AccountService {

	private final AccountRepository accountRepository;

	public AccountService(AccountRepository accountRepository) {
		this.accountRepository = accountRepository;
	}

	// 1. Create Account
	@Transactional
	public Account createAccount(Account account) {
		if (account.getName() == null || account.getName().isBlank()) {
			throw new IllegalArgumentException("Name is required");
		}
		if (account.getPin() == null) {
			throw new IllegalArgumentException("PIN is required");
		}
		if (account.getBalance() == null) {
			account.setBalance(0.0);
		}

		// Save first so MySQL generates the auto-increment ID
		Account saved = accountRepository.save(account);

		// Assign 11-digit accountNumber (10000000001, 10000000002, ...) and update
		saved.setAccountNumber(10_000_000_000L + saved.getId());
		return accountRepository.save(saved);
	}

	// 2. Check Balance (requires PIN)
	public Double checkBalance(Long accountNumber, Integer pin) {
		Account account = getVerifiedAccount(accountNumber, pin);
		return account.getBalance();
	}

	// 3. Deposit Money
	@Transactional
	public Account deposit(Long accountNumber, Double amount) {
		if (amount == null || amount <= 0) {
			throw new IllegalArgumentException("Deposit amount must be greater than zero");
		}
		Account account = getAccountByNumber(accountNumber);
		account.setBalance(account.getBalance() + amount);
		return accountRepository.save(account);
	}

	// 4. Withdraw Money (requires PIN)
	@Transactional
	public Account withdraw(Long accountNumber, Integer pin, Double amount) {
		if (amount == null || amount <= 0) {
			throw new IllegalArgumentException("Withdrawal amount must be greater than zero");
		}
		Account account = getVerifiedAccount(accountNumber, pin);
		if (account.getBalance() < amount) {
			throw new RuntimeException("Insufficient balance");
		}
		account.setBalance(account.getBalance() - amount);
		return accountRepository.save(account);
	}

	// 5. List All Accounts
	public List<Account> getAllAccounts() {
		return accountRepository.findAll();
	}

	// 6. Delete Account (requires PIN)
	@Transactional
	public void deleteAccount(Long accountNumber, Integer pin) {
		Account account = getVerifiedAccount(accountNumber, pin);
		accountRepository.delete(account);
	}

	// Helper: Find account by 11-digit account number
	private Account getAccountByNumber(Long accountNumber) {
		Optional<Account> optionalAccount = accountRepository.findByAccountNumber(accountNumber);
		if (optionalAccount.isPresent()) {
			return optionalAccount.get();
		} else {
			throw new RuntimeException("Account not found: " + accountNumber);
		}
	}

	// Helper: Find account and verify PIN
	private Account getVerifiedAccount(Long accountNumber, Integer pin) {
		Account account = getAccountByNumber(accountNumber);
		if (pin == null || !account.getPin().equals(pin)) {
			throw new RuntimeException("Invalid PIN");
		}
		return account;
	}

}
