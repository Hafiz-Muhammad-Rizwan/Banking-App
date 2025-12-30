package com.tutofox.Banking.App.DAL.DAO;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.tutofox.Banking.App.DAL.Entity.Transaction;
import com.tutofox.Banking.App.DAL.Repository.TransactionRepository;

@Component
public class TransactionDAO implements ITransactionDAO {

	@Autowired
	private TransactionRepository transactionRepository;
	
	@Override
	public Transaction createTransaction(Transaction transaction) {
		return transactionRepository.save(transaction);
	}
	@Override
	public List<Transaction> findByFromAccountId(Long accountId) {
		return transactionRepository.findByFromAccountId(accountId);
	}

	@Override
	public List<Transaction> findByToAccountId(Long accountId) {
		return transactionRepository.findByToAccountId(accountId);
	}

	@Override
	public List<Transaction> findByAccountId(Long accountId) {
		return transactionRepository.findByAccountId(accountId);
	}

	@Override
	public List<Transaction> findByTransactionType(String type) {
		return transactionRepository.findByTransactionType(type);
	}

	@Override
	public List<Transaction> findByStatus(String status) {
		return transactionRepository.findByStatus(status);
	}

	@Override
	public List<Transaction> findByAccountIdAndStatus(Long accountId, String status) {
		return transactionRepository.findByAccountIdAndStatus(accountId, status);
	}

	@Override
	public List<Transaction> findByAccountIdAndDateRange(Long accountId, LocalDateTime start, LocalDateTime end) {
		return transactionRepository.findByAccountIdAndDateRange(accountId, start, end);
	}

	@Override
	public List<Transaction> searchByDescription(String keyword) {
		return transactionRepository.searchByDescription(keyword);
	}

	@Override
	public Optional<Transaction> findByIdNative(Long id) {
		return transactionRepository.findByIdNative(id);
	}

}
