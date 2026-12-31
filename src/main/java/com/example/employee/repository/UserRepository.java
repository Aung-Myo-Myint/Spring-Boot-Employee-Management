package com.example.employee.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.employee.entities.User;
@Repository
public class UserRepository {
	private final JdbcTemplate jdbcTemplate; //calling the Jdbc template
	
	public UserRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate=jdbcTemplate;
	} //dependency injection
	
	public int register(User user) {
		String sql = "INSERT INTO user(email,password,role) VALUES (?,?,?)";
		
		return jdbcTemplate.update(sql,
				user.getEmail(),
				user.getPassword(),
				user.getRole());
	}
	
	
	
	
	
}
