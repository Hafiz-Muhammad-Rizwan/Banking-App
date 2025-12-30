package com.tutofox.Banking.App.DAL.DAO;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import com.tutofox.Banking.App.DAL.Entity.Account;

public interface IAccountDAO {

	public Optional<Account> findById( Long accountId);
	public Account getAccountInformation( Long UserId);
	public Account createAccount( Account account);
	List<Account> searchByAccountNumber( String keyword);
	boolean existsByAccountNumber(String accountNumber);
	boolean existsById(Long accountId);
	void updateBalance( Long accountId,  BigDecimal balance);
	Optional<Account> findByIdForUpdate(Long accountId);
	List<Account> findByUserIdAndAccountType(Long userId, String type);
	List<Account> findByAccountType( String type);
	Account findByUserId( Long userId);
	Optional<Account> findByAccountNumber( String accountNumber);
	
	
}
