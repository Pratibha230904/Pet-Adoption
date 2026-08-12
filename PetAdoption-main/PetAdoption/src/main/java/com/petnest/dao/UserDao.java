package com.petnest.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.petnest.entities.User;
import java.util.List;


public interface UserDao extends JpaRepository<User, Long> {
	boolean existsByEmail(String email);
	
	Optional<User> findByEmailAndPassword(String email, String password);
	
	Optional<User> findByEmail(String email);
}
