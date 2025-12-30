package com.tutofox.Banking.App.BL;

import java.security.SecureRandom;

import org.springframework.stereotype.Component;

@Component
public class CreateAccount {

	public String generateAccountNumber() {
	    String bankCode = "001";
	    String branchCode = "101";
	    String random = String.valueOf(
	        1000000000L + new SecureRandom().nextLong(9000000000L)
	    );

	    return bankCode + branchCode + random;
	}
}
