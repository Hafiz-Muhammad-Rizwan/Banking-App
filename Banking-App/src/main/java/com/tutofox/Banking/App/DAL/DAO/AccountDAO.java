package com.tutofox.Banking.App.DAL.DAO;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.tutofox.Banking.App.DAL.Entity.Account;
import com.tutofox.Banking.App.DAL.Repository.AccountRepository;

@Component
public class AccountDAO implements IAccountDAO {

	@Autowired
	private AccountRepository accountRepository;
	
	@Override
	public Account getAccountInformation(Long UserId) {
		return accountRepository.findByUserId(UserId);
	}
	@Override
	public boolean existsById(Long accountId) {
		return accountRepository.existsById(accountId);
	}
	@Override
	public Optional<Account> findById(Long accountId) {
		return accountRepository.findById(accountId);
	}
	@Override
	public List<Account> searchByAccountNumber(String keyword) {
		return accountRepository.searchByAccountNumber(keyword);
	}
	@Override
	public Account createAccount(Account account) {
		return accountRepository.save(account);
	}

	@Override
	public boolean existsByAccountNumber(String accountNumber) {
		return accountRepository.existsByAccountNumber(accountNumber);
	}

	@Override
	public void updateBalance(Long accountId, BigDecimal balance) {
		accountRepository.updateBalance(accountId, balance);
		
	}

	@Override
	public Optional<Account> findByIdForUpdate(Long accountId) {
		return accountRepository.findByIdForUpdate(accountId);
	}

	@Override
	public List<Account> findByUserIdAndAccountType(Long userId, String type) {
		return accountRepository.findByUserIdAndAccountType(userId, type);
	}

	@Override
	public List<Account> findByAccountType(String type) {
		return accountRepository.findByAccountType(type);
	}

	@Override
	public Account findByUserId(Long userId) {
		return accountRepository.findByUserId(userId);
	}

	@Override
	public Optional<Account> findByAccountNumber(String accountNumber) {
		return accountRepository.findByAccountNumber(accountNumber);
	}
	

}
