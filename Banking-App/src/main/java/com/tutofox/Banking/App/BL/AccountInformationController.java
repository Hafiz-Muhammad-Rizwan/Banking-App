package com.tutofox.Banking.App.BL;

import java.math.BigDecimal;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tutofox.Banking.App.DTO.AccountInformationDTO;

@RestController
@RequestMapping("/account")
public class AccountInformationController {

	@Autowired
	private AccountInformationService accountInformationService;

	@GetMapping("/getaccountinfo")
	public ResponseEntity<?> getAccountInformation(@AuthenticationPrincipal String username) {
		AccountInformationDTO accountInfo = accountInformationService.getAccountInformation(username);
		if (accountInfo != null) {
			return ResponseEntity.ok(accountInfo);
		} else {
			return ResponseEntity.badRequest().body("Account Information Not Found");
		}
	}

	@GetMapping("/getaccountbalance")
	private ResponseEntity<?> getAccountAccountBalance(@AuthenticationPrincipal String username) {
		BigDecimal balance = accountInformationService.getAccountBalance(username);
		if (balance != null) {
			HashMap<String, BigDecimal> response = new HashMap<>();
			response.put("balance", balance);
			return ResponseEntity.ok(response);
		} else {
			return ResponseEntity.badRequest().body("Account Balance Not Found");
		}

	}

}
