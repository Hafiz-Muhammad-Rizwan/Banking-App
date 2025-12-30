package com.tutofox.Banking.App.DTO;

import java.math.BigDecimal;

import com.tutofox.Banking.App.DAL.Entity.TransactionStatus;
import com.tutofox.Banking.App.DAL.Entity.TransactionType;

public class TransactionRequestDTO {

    private Long fromAccountId;           // User's account ID
    private String toAccountNumber;       // Recipient's account number
    private BigDecimal amount;            // Amount to transfer
    private String description;           // Optional description
    private TransactionType transactionType; // TRANSFER, DEPOSIT, WITHDRAWAL
    private TransactionStatus status; // SUCCESS, FAILED, PENDING
    // ===== Getters =====
    public Long getFromAccountId() {
        return fromAccountId;
    }
    public String getToAccountId() {
        return toAccountNumber;
    }
    public BigDecimal getAmount() {
        return amount;
    }
    public String getDescription() {
        return description;
    }
    public TransactionType getTransactionType() {
        return transactionType;
    }
    public TransactionStatus getStatus() {
		return status;
	}

    // ===== Setters =====
    public void setFromAccountId(Long fromAccountId) {
        this.fromAccountId = fromAccountId;
    }
    public void setToAccountNumber(String toAccountNumber) {
        this.toAccountNumber = toAccountNumber;
    }
    public void setToAccountId(String toAccountId) {
        this.toAccountNumber = toAccountId; // Maps toAccountId to toAccountNumber field
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }
    public void setStatus(TransactionStatus status) {
    	this.status = status;
    }
}
