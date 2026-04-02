package com.example.demo.services;

import com.example.demo.entities.LoginResult;
import com.example.demo.entities.Products;
import com.example.demo.entities.Users;

public interface UserService {

	public Users findById(Long id);
	
	public Users findByUsername(String username);

	public LoginResult login(String username, String password);

	public void logout();

}
