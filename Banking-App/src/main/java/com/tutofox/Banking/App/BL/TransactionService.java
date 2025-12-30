package com.tutofox.Banking.App.BL;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tutofox.Banking.App.DAL.Entity.Account;
import com.tutofox.Banking.App.DTO.AccountResponseDTO;
import com.tutofox.Banking.App.DTO.TransactionRequestDTO;
import com.tutofox.Banking.App.DTO.TransactionResponseDTO;
import com.tutofox.Banking.App.DTO.UserResponseDTO;
import com.tutofox.Banking.App.DataAccessFacad.DataAccessFacadClass;

@Service
public class TransactionService {

	@Autowired
	private DataAccessFacadClass dataAccessFacad;

	public TransactionResponseDTO createTransaction(TransactionRequestDTO requestDTO, String username) {

		// 1️⃣ Get sender user
		try {
			UserResponseDTO senderUser = dataAccessFacad.findByUsernameForCreateAccount(username)
					.orElseThrow(() -> new IllegalArgumentException("Sender user does not exist."));

			// 2️⃣ Get sender account
			AccountResponseDTO senderAccount = dataAccessFacad.findByUserId(senderUser.getId());

			if (senderAccount == null) {
				throw new IllegalArgumentException("Sender does not have an account.");
			}

			// Set sender account ID internally
			requestDTO.setFromAccountId(senderAccount.getId());

			// 3️⃣ Validate receiver account number
			if (requestDTO.getToAccountId() == null || requestDTO.getToAccountId().trim().isEmpty()) {
				throw new IllegalArgumentException("Receiver account number is required.");
			}

			// Validate receiver account exists (facade will set the Account entity)
			Optional<Account>  RecieverAccount=dataAccessFacad.findByAccountNumber(requestDTO.getToAccountId());
			if (!RecieverAccount.isPresent()) {
				throw new IllegalArgumentException("Receiver account does not exist.");
			}

			// 4️⃣ Validate amount
			BigDecimal amount = requestDTO.getAmount();
			if (amount.compareTo(BigDecimal.ZERO) <= 0) {
				throw new IllegalArgumentException("Transaction amount must be greater than zero.");
			}

			// 5️⃣ Check sender balance
			BigDecimal senderBalance = dataAccessFacad.findById(senderAccount.getId());

			if (amount.compareTo(senderBalance) > 0) {
				throw new IllegalArgumentException("Insufficient funds.");
			}
	         
			// Update sender balance (subtract amount)
			senderBalance = senderBalance.subtract(amount);
			dataAccessFacad.updateBalance(senderAccount.getId(), senderBalance);
			
			// Update receiver balance (add amount)
			BigDecimal receiverBalance = dataAccessFacad.findById(RecieverAccount.get().getId());
			receiverBalance = receiverBalance.add(amount);
			dataAccessFacad.updateBalance(RecieverAccount.get().getId(), receiverBalance);
			
			System.out.println("Sender Account Id: " + senderAccount.getId());
			System.out.println("Receiver Account Id: " + RecieverAccount.get().getId());
	        

			requestDTO.setStatus(com.tutofox.Banking.App.DAL.Entity.TransactionStatus.SUCCESS);
			// 6️⃣ Create transaction
//			AuditLogResponseDTO auditresponseDTO = new AuditLogResponseDTO();
//			auditresponseDTO.setEntityType("Transaction");
//			auditresponseDTO.setPerformedBy(requestDTO.getFromAccountId());
//			auditresponseDTO.setAction("CREATE");
//			auditresponseDTO.setDetails("Transaction created from account number "
//					+ requestDTO.getFromAccountId() + " to account number " + requestDTO.getToAccountId()
//					+ " for amount " + requestDTO.getAmount());
//			auditresponseDTO.setTimestamp(java.time.LocalDateTime.now());
//			dataAccessFacad.saveAuditLog(auditresponseDTO);
			return dataAccessFacad.createTransaction(requestDTO);
		}catch (Exception e) {
			requestDTO.setStatus(com.tutofox.Banking.App.DAL.Entity.TransactionStatus.FAILED);
			return dataAccessFacad.createTransaction(requestDTO);
		}
		
	}
}
