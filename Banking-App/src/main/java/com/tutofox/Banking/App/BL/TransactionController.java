package com.tutofox.Banking.App.BL;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tutofox.Banking.App.DAL.Entity.TransactionStatus;
import com.tutofox.Banking.App.DTO.TransactionRequestDTO;
import com.tutofox.Banking.App.DTO.TransactionResponseDTO;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

	@Autowired
	private TransactionService transactionService;
	@PostMapping("/transfer")
	public ResponseEntity<?> transferFunds(@RequestBody TransactionRequestDTO transactionRequestdto,@AuthenticationPrincipal String username) {
	    TransactionResponseDTO response = transactionService.createTransaction(transactionRequestdto, username);
	    try {
	    	 if(response.getStatus()==TransactionStatus.SUCCESS) {
	 	        return ResponseEntity.ok(response);
	 	    } else {
	 	        return ResponseEntity.badRequest().body("Transfer failed due to Wrong Account Details" );
	 	    }
	    }catch(Exception e) {
	    	return ResponseEntity.badRequest().body("An error occurred during the transfer: " + e.getMessage());
	    }
	    
	}
}
