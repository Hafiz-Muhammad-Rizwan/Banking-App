package com.tutofox.Banking.App.DTO;

import com.tutofox.Banking.App.DAL.Entity.AccountType;

public class AccountCreateDTO {

    private Long userId;
    private AccountType accountType;
    private String AccountNumber;

    // ===== Getters =====
    public Long getUserId() {
        return userId;
    }

    public AccountType getAccountType() {
        return accountType;
    }
    public String getAccountNumber() {
		return AccountNumber;
	}

    // ===== Setters =====
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }
    public void setAccountNumber(String accountNumber) {
    	this.AccountNumber = accountNumber;
    }
}
