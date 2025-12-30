package com.tutofox.Banking.App.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.tutofox.Banking.App.DAL.Entity.AccountType;

public class AccountInformationDTO {

	private String accountNumber;
	private AccountType accountType;
	private BigDecimal balance;
	private LocalDateTime createdAt;

	// ===== Getters =====

	public String getAccountNumber() {
		return accountNumber;
	}

	public AccountType getAccountType() {
		return accountType;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	// ===== Setters =====

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public void setAccountType(AccountType accountType) {
		this.accountType = accountType;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

}
