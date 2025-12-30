package com.tutofox.Banking.App.BL;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tutofox.Banking.App.DAL.Entity.AccountType;
import com.tutofox.Banking.App.DTO.AccountCreateDTO;
import com.tutofox.Banking.App.DTO.SignupRequestDTO;
import com.tutofox.Banking.App.DTO.UserLoginDTO;
import com.tutofox.Banking.App.DTO.UserResponseDTO;
import com.tutofox.Banking.App.DataAccessFacad.DataAccessFacadClass;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class UserAuthentication {

	@Autowired
	private DataAccessFacadClass dataAccessFacade;
	@Autowired
	private JWTToken jwtUtil;
	@Autowired
	private CreateAccount createAccount;
	
	
	@PostMapping("/signup")
	@Transactional
	public ResponseEntity<?> signup(@RequestBody SignupRequestDTO userSignupDTO) {
		
		if(dataAccessFacade.existsByUsername(userSignupDTO.getUsername())) {
			return ResponseEntity.badRequest().body("Username already exists");
		}
		if(dataAccessFacade.existsByEmail(userSignupDTO.getEmail())) {
			return ResponseEntity.badRequest().body("Email already exists");
		}
		dataAccessFacade.Signup(userSignupDTO);
		AccountCreateDTO accountCreateDTO= new AccountCreateDTO();
		UserResponseDTO user= dataAccessFacade.findByUsernameForCreateAccount(userSignupDTO.getUsername()).get();
		String AccountNumber= createAccount.generateAccountNumber();
		accountCreateDTO.setAccountNumber(AccountNumber);
		accountCreateDTO.setAccountType(AccountType.SAVINGS);
		accountCreateDTO.setUserId(user.getId());
		dataAccessFacade.createAccount(accountCreateDTO);
		
		
		
		
		return ResponseEntity.ok(Map.of(
				"success",true,
				"message","User Registered Successfully"
				));
	}
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody UserLoginDTO userLoginDTO) {
	Optional<UserLoginDTO> loginData = dataAccessFacade.findByUsername(userLoginDTO.getUsername());
		if(loginData.isEmpty() || !loginData.get().getPassword().equals(userLoginDTO.getPassword())) {
			return ResponseEntity.status(401).body("Invalid username or password");
		}
		String token = jwtUtil.generateToken(userLoginDTO.getUsername(), "CUSTOMER");

        Map<String, String> response = new HashMap<>();
        response.put("token", token);
        response.put("username", userLoginDTO.getUsername());
        response.put("role","CUSTOMER");
        response.put("message", "Welocome " + userLoginDTO.getUsername() + "! You have logged in successfully.");
		return ResponseEntity.ok(response);
	}
	
}
