package com.tutofox.Banking.App.DataAccessFacad;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.tutofox.Banking.App.DAL.DAO.IAccountDAO;
import com.tutofox.Banking.App.DAL.DAO.IAuditLogDAO;
import com.tutofox.Banking.App.DAL.DAO.ITransactionDAO;
import com.tutofox.Banking.App.DAL.DAO.IUserDAO;
import com.tutofox.Banking.App.DAL.Entity.Account;
import com.tutofox.Banking.App.DAL.Entity.AuditLog;
import com.tutofox.Banking.App.DAL.Entity.Transaction;
import com.tutofox.Banking.App.DAL.Entity.User;
import com.tutofox.Banking.App.DTO.AccountCreateDTO;
import com.tutofox.Banking.App.DTO.AccountInformationDTO;
import com.tutofox.Banking.App.DTO.AccountResponseDTO;
import com.tutofox.Banking.App.DTO.AuditLogResponseDTO;
import com.tutofox.Banking.App.DTO.SignupRequestDTO;
import com.tutofox.Banking.App.DTO.TransactionRequestDTO;
import com.tutofox.Banking.App.DTO.TransactionResponseDTO;
import com.tutofox.Banking.App.DTO.UserLoginDTO;
import com.tutofox.Banking.App.DTO.UserResponseDTO;

import jakarta.transaction.Transactional;

@Component
public class DataAccessFacadClass {
	@Autowired
	private IUserDAO userDAO;
	@Autowired
	private IAccountDAO accountDAO;
	@Autowired
	private ITransactionDAO transactionDAO;
	@Autowired
	private IAuditLogDAO auditLogDAO;

	
	public User Signup(SignupRequestDTO request) {
		
		User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(com.tutofox.Banking.App.DAL.Entity.Role.CUSTOMER); // Set default role
		return userDAO.Signup(user);
	}
	public BigDecimal findById(Long accountId) {
		return accountDAO.findById(accountId)
				.map(Account::getBalance)
				.orElse(BigDecimal.ZERO);
	}
	public boolean existsById(Long accountId) {
		return accountDAO.existsById(accountId);
	}

	public AccountInformationDTO getAccountInformation(Long UserId) {
		Account account = accountDAO.getAccountInformation(UserId);
		if (account == null) {
			return null; // or throw an exception
		}
		AccountInformationDTO dto = new AccountInformationDTO();
		dto.setAccountNumber(account.getAccountNumber());
		dto.setAccountType(account.getAccountType());
		dto.setBalance(account.getBalance());
		dto.setCreatedAt(account.getCreatedAt());
		return dto;
	}
	@Transactional
	public AccountResponseDTO createAccount(AccountCreateDTO accountDTO) {

	    // 1️⃣ Fetch User entity
	    User user = userDAO.findById(accountDTO.getUserId());

	    // 2️⃣ Create Account entity
	    Account account = new Account();
	    account.setUser(user); 
	    account.setAccountType(accountDTO.getAccountType());
	    account.setAccountNumber(accountDTO.getAccountNumber());
	    account.setBalance(BigDecimal.ZERO);

	
	    Account savedAccount = accountDAO.createAccount(account);

	  
	    return mapAccountToDTO(savedAccount);
	}
	public void saveAuditLog(AuditLogResponseDTO log) {
		AuditLog logEntity = new AuditLog();
	    logEntity.setEntityType(log.getEntityType());
	    logEntity.setEntityId(log.getEntityId());
	    logEntity.setAction(log.getAction());
	    logEntity.setPerformedBy(log.getPerformedBy());
	    logEntity.setDetails(log.getDetails());
	    logEntity.setTimestamp(log.getTimestamp());
		auditLogDAO.saveAuditLog(logEntity);
		
	}
	@Transactional
	public TransactionResponseDTO createTransaction(TransactionRequestDTO transaction) {
		
		Transaction tx = new Transaction();
	    tx.setFromAccount(
	        transaction.getFromAccountId() != null
	            ? accountDAO.findById(transaction.getFromAccountId()).orElse(null)
	            : null
	    );
	    tx.setToAccount(
	        transaction.getToAccountId() != null
	            ? accountDAO.findByAccountNumber(transaction.getToAccountId()).orElse(null)
	            : null
	    );
	    tx.setAmount(transaction.getAmount());
	    tx.setTransactionType(transaction.getTransactionType());
	    tx.setStatus(transaction.getStatus());
	    tx.setDescription(transaction.getDescription());
		Transaction savedTransaction = transactionDAO.createTransaction(tx);
	    return mapTransactionToDTO(savedTransaction);
	}

	public Optional<UserLoginDTO> findByUsername(String username) {
		UserLoginDTO dto = new UserLoginDTO();
	    return userDAO.findByUsername(username)
	            .map(user -> {
	                dto.setUsername(user.getUsername());
	                dto.setPassword(user.getPassword());
	                return dto;
	            });
	}
	public Optional<UserResponseDTO> findByUsernameForCreateAccount(String username) {
		return userDAO.findByUsername(username)
	            .map(this::mapUserToDTO);
	}

	
	public Optional<User> findByEmail(String email) {
		
		return userDAO.findByEmail(email);
	}

	
	public boolean existsByUsername(String username) {
		
		return userDAO.existsByUsername(username);
	}

	
	public boolean existsByEmail(String email) {
		
		return userDAO.existsByEmail(email);
	}

	
	public List<User> findByRole(String role) {
		// TODO Auto-generated method stub
		return userDAO.findByRole(role);
	}

	
	public List<Account> searchByAccountNumber(String keyword) {
		// TODO Auto-generated method stub
		return accountDAO.searchByAccountNumber(keyword);
	}

	
	public boolean existsByAccountNumber(String accountNumber) {
		// TODO Auto-generated method stub
		return accountDAO.existsByAccountNumber(accountNumber);
	}

	
	public void updateBalance(Long accountId, BigDecimal balance) {
		accountDAO.updateBalance(accountId, balance);
		
	}

	
	public Optional<Account> findByIdForUpdate(Long accountId) {
		// TODO Auto-generated method stub
		return accountDAO.findByIdForUpdate(accountId);
	}

	
	public List<Account> findByUserIdAndAccountType(Long userId, String type) {
		// TODO Auto-generated method stub
		return accountDAO.findByUserIdAndAccountType(userId, type);
	}

	
	public List<Account> findByAccountType(String type) {
		// TODO Auto-generated method stub
		return accountDAO.findByAccountType(type);
	}

	
	public AccountResponseDTO findByUserId(Long userId) {
		return mapAccountToDTO(accountDAO.findByUserId(userId));      
	}

	
	public Optional<Account> findByAccountNumber(String accountNumber) {
		
		return accountDAO.findByAccountNumber(accountNumber);
	}

	
	public List<Transaction> findByFromAccountId(Long accountId) {
		// TODO Auto-generated method stub
		return transactionDAO.findByFromAccountId(accountId);
	}

	
	public List<Transaction> findByToAccountId(Long accountId) {
		// TODO Auto-generated method stub
		return transactionDAO.findByToAccountId(accountId);
	}

	
	public List<TransactionResponseDTO> findByAccountId(Long accountId) {
		return transactionDAO.findByAccountId(accountId)
	            .stream()
	            .map(this::mapTransactionToDTO)
	            .toList();
	}

	
	public List<Transaction> findByTransactionType(String type) {
		// TODO Auto-generated method stub
		return transactionDAO.findByTransactionType(type);
	}

	
	public List<Transaction> findByStatus(String status) {
		// TODO Auto-generated method stub
		return transactionDAO.findByStatus(status);
	}

	
	public List<Transaction> findByAccountIdAndStatus(Long accountId, String status) {
		// TODO Auto-generated method stub
		return transactionDAO.findByAccountIdAndStatus(accountId, status);
	}

	
	public List<Transaction> findByAccountIdAndDateRange(Long accountId, LocalDateTime start, LocalDateTime end) {
		// TODO Auto-generated method stub
		return transactionDAO.findByAccountIdAndDateRange(accountId, start, end);
	}

	
	public List<Transaction> searchByDescription(String keyword) {
		// TODO Auto-generated method stub
		return transactionDAO.searchByDescription(keyword);
	}

	
	public Optional<Transaction> findByIdNative(Long id) {
		// TODO Auto-generated method stub
		return transactionDAO.findByIdNative(id);
	}

	
	public List<AuditLogResponseDTO> findByEntity(String entityType, Long entityId) {
		return auditLogDAO.findByEntity(entityType, entityId)
	            .stream()
	            .map(this::mapAuditLogToDTO)
	            .toList();
	}

	
	public List<AuditLog> findByPerformedBy(Long userId) {
		// TODO Auto-generated method stub
		return auditLogDAO.findByPerformedBy(userId);
	}

	
	public List<AuditLog> findByAction(String action) {
		// TODO Auto-generated method stub
		return auditLogDAO.findByAction(action);
	}

	
	public List<AuditLog> findByEntityType(String entityType) {
		// TODO Auto-generated method stub
		return auditLogDAO.findByEntityType(entityType);
	}

	
	public List<AuditLog> searchByDetails(String keyword) {
		// TODO Auto-generated method stub
		return auditLogDAO.searchByDetails(keyword);
	}
	
	private UserResponseDTO mapUserToDTO(User user) {
	    UserResponseDTO dto = new UserResponseDTO();
	    dto.setId(user.getId());
	    dto.setUsername(user.getUsername());
	    dto.setEmail(user.getEmail());
	    dto.setRole(user.getRole());
	    dto.setCreatedAt(user.getCreatedAt());
	    return dto;
	}
	private AccountResponseDTO mapAccountToDTO(Account account) {
		AccountResponseDTO dto = new AccountResponseDTO();
	    dto.setId(account.getId());
	   
	    dto.setAccountNumber(account.getAccountNumber());
	    dto.setAccountType(account.getAccountType());
	    dto.setBalance(account.getBalance());
	    dto.setCreatedAt(account.getCreatedAt());
	    
	    return dto;
	}
	private TransactionResponseDTO mapTransactionToDTO(Transaction tx) {
		TransactionResponseDTO dto = new TransactionResponseDTO();
	    dto.setId(tx.getId());
	    dto.setFromAccountId(
	        tx.getFromAccount() != null ? tx.getFromAccount().getId() : null
	    );
	    dto.setToAccountId(
	        tx.getToAccount() != null ? tx.getToAccount().getId() : null
	    );
	    dto.setAmount(tx.getAmount());
	    dto.setTransactionType(tx.getTransactionType());
	    dto.setStatus(tx.getStatus());
	    dto.setDescription(tx.getDescription());
	    dto.setCreatedAt(tx.getCreatedAt());
	    return dto;
	}
	private AuditLogResponseDTO mapAuditLogToDTO(AuditLog log) {
		AuditLogResponseDTO dto = new AuditLogResponseDTO();
	    dto.setId(log.getId());
	    dto.setEntityType(log.getEntityType());
	    dto.setEntityId(log.getEntityId());
	    dto.setAction(log.getAction());
	    dto.setPerformedBy(log.getPerformedBy());
	    dto.setDetails(log.getDetails());
	    dto.setTimestamp(log.getTimestamp());
	    return dto;
	}


	

	


}
