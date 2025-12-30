package com.tutofox.Banking.App.DAL.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tutofox.Banking.App.DAL.Entity.Transaction;

@Repository

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
	@Query(value = "SELECT * FROM transactions WHERE from_account_id = :accountId ORDER BY created_at DESC", nativeQuery = true)
	List<Transaction> findByFromAccountId(@Param("accountId") Long accountId);

	// All transactions received by an account
	@Query(value = "SELECT * FROM transactions WHERE to_account_id = :accountId ORDER BY created_at DESC", nativeQuery = true)
	List<Transaction> findByToAccountId(@Param("accountId") Long accountId);

	// All transactions related to an account (either from or to)
	@Query(value = """
			SELECT * FROM transactions
			WHERE from_account_id = :accountId OR to_account_id = :accountId
			ORDER BY created_at DESC
			""", nativeQuery = true)
	List<Transaction> findByAccountId(@Param("accountId") Long accountId);

	
	@Query(value = "SELECT * FROM transactions WHERE transaction_type = :type ORDER BY created_at DESC", nativeQuery = true)
	List<Transaction> findByTransactionType(@Param("type") String type);

	@Query(value = "SELECT * FROM transactions WHERE status = :status ORDER BY created_at DESC", nativeQuery = true)
	List<Transaction> findByStatus(@Param("status") String status);

	@Query(value = """
			SELECT * FROM transactions
			WHERE from_account_id = :accountId OR to_account_id = :accountId
			  AND status = :status
			ORDER BY created_at DESC
			""", nativeQuery = true)
	List<Transaction> findByAccountIdAndStatus(@Param("accountId") Long accountId, @Param("status") String status);

	

	@Query(value = """
			SELECT * FROM transactions
			WHERE (from_account_id = :accountId OR to_account_id = :accountId)
			  AND created_at BETWEEN :start AND :end
			ORDER BY created_at DESC
			""", nativeQuery = true)
	List<Transaction> findByAccountIdAndDateRange(@Param("accountId") Long accountId,
			@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);


	@Query(value = """
			SELECT * FROM transactions
			WHERE description LIKE %:keyword%
			ORDER BY created_at DESC
			""", nativeQuery = true)
	List<Transaction> searchByDescription(@Param("keyword") String keyword);

	

	@Query(value = "SELECT * FROM transactions WHERE id = :id", nativeQuery = true)
	Optional<Transaction> findByIdNative(@Param("id") Long id);

}
