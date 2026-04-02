package com.example.demo.services;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.example.demo.dtos.CompaniesDTO;
import com.example.demo.dtos.UsersDTO;

public interface UserService extends UserDetailsService {

	public UsersDTO findById(Long id);
	
	public UsersDTO findByUsername(String username);

}
