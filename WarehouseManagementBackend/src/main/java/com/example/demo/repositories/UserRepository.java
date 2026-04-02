package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.Users;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {

	@Query("FROM Users WHERE username = :username")
	public Users findByUsername(String username);

}
