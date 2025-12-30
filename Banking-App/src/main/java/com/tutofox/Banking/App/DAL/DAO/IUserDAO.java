package com.tutofox.Banking.App.DAL.DAO;

import java.util.List;
import java.util.Optional;

import com.tutofox.Banking.App.DAL.Entity.User;

public interface IUserDAO {

	public User Signup(User user);
	public User findById(Long userId);
	public Optional<User> findByUsernameForCreateAccount(String username);
	public Optional<User> findByUsername(String username);

	public Optional<User> findByEmail(String email);

	public boolean existsByUsername(String username);

	public boolean existsByEmail(String email);

	public List<User> findByRole(String role);
}
