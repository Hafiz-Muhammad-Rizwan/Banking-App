package com.tutofox.Banking.App.DAL.DAO;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.tutofox.Banking.App.DAL.Entity.Transaction;

public interface ITransactionDAO {

	Transaction createTransaction(Transaction transaction);
	List<Transaction> findByFromAccountId(Long accountId);

	List<Transaction> findByToAccountId(Long accountId);

	List<Transaction> findByAccountId(Long accountId);

	List<Transaction> findByTransactionType(String type);

	List<Transaction> findByStatus(String status);

	List<Transaction> findByAccountIdAndStatus(Long accountId, String status);

	List<Transaction> findByAccountIdAndDateRange(Long accountId, LocalDateTime start, LocalDateTime end);

	List<Transaction> searchByDescription(String keyword);

	Optional<Transaction> findByIdNative(Long id);

}
