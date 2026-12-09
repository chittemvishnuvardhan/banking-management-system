package com.banking.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.banking.entity.Account;
import com.banking.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

	private final AccountService accountService;

	public AccountController(AccountService accountService) {
		this.accountService = accountService;
	}

	// 1. Create Account
	@PostMapping
	public ResponseEntity<Account> createAccount(@RequestBody Account account) {
		Account created = accountService.createAccount(account);
		return new ResponseEntity<>(created, HttpStatus.CREATED);
	}

	// 2. Check Balance (requires PIN)
	@GetMapping("/{accountNumber}/balance")
	public ResponseEntity<Double> checkBalance(@PathVariable Long accountNumber, @RequestParam Integer pin) {
		return ResponseEntity.ok(accountService.checkBalance(accountNumber, pin));
	}

	// 3. Deposit Money
	@PutMapping("/{accountNumber}/deposit")
	public ResponseEntity<Account> deposit(@PathVariable Long accountNumber, @RequestParam Double amount) {
		return ResponseEntity.ok(accountService.deposit(accountNumber, amount));
	}

	// 4. Withdraw Money (requires PIN)
	@PutMapping("/{accountNumber}/withdraw")
	public ResponseEntity<Account> withdraw(@PathVariable Long accountNumber, @RequestParam Integer pin, @RequestParam Double amount) {
		return ResponseEntity.ok(accountService.withdraw(accountNumber, pin, amount));
	}

	// 5. List All Accounts
	@GetMapping
	public ResponseEntity<List<Account>> getAllAccounts() {
		return ResponseEntity.ok(accountService.getAllAccounts());
	}

	// 6. Delete Account (requires PIN)
	@DeleteMapping("/{accountNumber}")
	public ResponseEntity<String> deleteAccount(@PathVariable Long accountNumber, @RequestParam Integer pin) {
		accountService.deleteAccount(accountNumber, pin);
		return ResponseEntity.ok("Account deleted successfully");
	}

}
