package com.tutofox.Banking.App.DAL.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.tutofox.Banking.App.DAL.Entity.User;
import com.tutofox.Banking.App.DAL.Repository.UserRepository;

@Component
public class UserDAO implements IUserDAO {

	@Autowired
	private UserRepository userRepository;
	@Override
    public User Signup(User user) {
        return userRepository.save(user);
    }
	@Override
	public User findById(Long userId) {
		return userRepository.findById(userId).orElse(null);
	}
	@Override
	public Optional<User> findByUsernameForCreateAccount(String username) {
		return userRepository.findByUsername(username);
	}

	@Override
	public Optional<User> findByUsername(String username) {
		
		return userRepository.findByUsername(username);
	}

	@Override
	public Optional<User> findByEmail(String email) {
		return userRepository.findByEmail(email);
	}

	@Override
	public boolean existsByUsername(String username) {
		return userRepository.existsByUsername(username);
	}

	@Override
	public boolean existsByEmail(String email) {
		return userRepository.existsByEmail(email);
	}

	@Override
	public List<User> findByRole(String role) {
		return userRepository.findByRole(role);
	}
	

}
