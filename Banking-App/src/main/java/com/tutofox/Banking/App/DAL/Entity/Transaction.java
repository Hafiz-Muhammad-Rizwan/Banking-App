package com.tutofox.Banking.App.DAL.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "transactions")
public class Transaction {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "from_account_id")
	private Account fromAccount;

	@ManyToOne
	@JoinColumn(name = "to_account_id")
	private Account toAccount;

	@Column(nullable = false, precision = 15, scale = 2)
	private BigDecimal amount;

	@Enumerated(EnumType.STRING)
	@Column(name = "transaction_type", nullable = false)
	private TransactionType transactionType;

	@Enumerated(EnumType.STRING)
	private TransactionStatus status = TransactionStatus.SUCCESS;

	@Column(length = 255)
	private String description;

	@Column(name = "created_at", updatable = false)
	private LocalDateTime createdAt;

	@PrePersist
	protected void onCreate() {
		createdAt = LocalDateTime.now();
	}
	// ===== Getters =====
	public Long getId() {
		return id;
	}
	public Account getFromAccount() {
		return fromAccount;
	}
	public Account getToAccount() {
		return toAccount;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public TransactionType getTransactionType() {
		return transactionType;
	}
	public TransactionStatus getStatus() {
		return status;
	}
	public String getDescription() {
		return description;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	// ===== Setters =====
	public void setId(Long id) {
		this.id = id;
	}
	public void setFromAccount(Account fromAccount) {
		this.fromAccount = fromAccount;
	}
	public void setToAccount(Account toAccount) {
		this.toAccount = toAccount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public void setTransactionType(TransactionType transactionType) {
		this.transactionType = transactionType;
	}
	public void setStatus(TransactionStatus status) {
		this.status = status;
	}
	public void setDescription(String description) {
		this.description = description;
	}
}