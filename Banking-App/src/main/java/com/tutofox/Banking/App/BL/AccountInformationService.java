package com.tutofox.Banking.App.BL;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tutofox.Banking.App.DTO.AccountInformationDTO;
import com.tutofox.Banking.App.DTO.AccountResponseDTO;
import com.tutofox.Banking.App.DataAccessFacad.DataAccessFacadClass;

@Service
public class AccountInformationService {

	@Autowired
	private DataAccessFacadClass dataAccessFacad;
	
	// For Account Information
	public AccountInformationDTO getAccountInformation(String username) {
		try {
			Long UserId=dataAccessFacad.findByUsernameForCreateAccount(username).get().getId();
			AccountInformationDTO account=dataAccessFacad.getAccountInformation(UserId);
		    return account;
		}catch(Exception e) {
			return null;
		}
		
	}
	public BigDecimal getAccountBalance(String username) {
		Long UserId=dataAccessFacad.findByUsernameForCreateAccount(username).get().getId();
		AccountResponseDTO account=dataAccessFacad.findByUserId(UserId);
	    return account.getBalance();
	}
	
}
