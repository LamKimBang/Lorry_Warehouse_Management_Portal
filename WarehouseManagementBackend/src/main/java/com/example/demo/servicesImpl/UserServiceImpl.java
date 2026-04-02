package com.example.demo.servicesImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.dtos.CompaniesDTO;
import com.example.demo.dtos.UsersDTO;
import com.example.demo.entities.Companies;
import com.example.demo.entities.Users;
import com.example.demo.repositories.UserRepository;
import com.example.demo.services.UserService;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public UsersDTO findByUsername(String username) {
		Users user = userRepository.findByUsername(username);
		return modelMapper.map(user, UsersDTO.class);
	}

	@Override
	public UsersDTO findById(Long id) {
		Users user = userRepository.findById(id).get();
		return modelMapper.map(user, UsersDTO.class);
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Users user = userRepository.findByUsername(username);
		System.out.println("AUTH TRY: " + username);
		System.out.println("ROLE FROM DB = " + user.getRoles().getRoleName());

		return new User(
		        user.getUsername(),
		        user.getPasswordHash(),
		        List.of(new SimpleGrantedAuthority(user.getRoles().getRoleName()))
		    );
	}

}
