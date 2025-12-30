package com.tutofox.Banking.App.DAL.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.tutofox.Banking.App.DAL.Entity.Account;

import jakarta.persistence.LockModeType;
@Repository

public interface AccountRepository extends JpaRepository<Account, Long> {

	@Query(value = "SELECT * FROM accounts WHERE account_number = :accountNumber", nativeQuery = true)
	Optional<Account> findByAccountNumber(@Param("accountNumber") String accountNumber);

	// Get all accounts of a user
	@Query(value = "SELECT * FROM accounts WHERE user_id = :userId", nativeQuery = true)
	Account findByUserId(@Param("userId") Long userId);

	@Query(value = "SELECT * FROM accounts WHERE account_type = :type", nativeQuery = true)
	List<Account> findByAccountType(@Param("type") String type);

	@Query(value = "SELECT * FROM accounts WHERE user_id = :userId AND account_type = :type", nativeQuery = true)
	List<Account> findByUserIdAndAccountType(@Param("userId") Long userId, @Param("type") String type);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query(value = "SELECT * FROM accounts WHERE id = :accountId FOR UPDATE", nativeQuery = true)
	Optional<Account> findByIdForUpdate(@Param("accountId") Long accountId);

	@Modifying
	@Transactional
	@Query(value = """
			UPDATE accounts
			SET balance = :balance
			WHERE id = :accountId
			""", nativeQuery = true)
	void updateBalance(@Param("accountId") Long accountId, @Param("balance") BigDecimal balance);

	@Query(value = "SELECT EXISTS (SELECT 1 FROM accounts WHERE account_number = :accountNumber)", nativeQuery = true)
	boolean existsByAccountNumber(@Param("accountNumber") String accountNumber);

	@Query(value = """
			SELECT * FROM accounts
			WHERE account_number LIKE %:keyword%
			""", nativeQuery = true)
	List<Account> searchByAccountNumber(@Param("keyword") String keyword);
}
