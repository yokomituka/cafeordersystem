package com.example.cafeordersystem.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.cafeordersystem.repository.UserRepository;
import com.example.cafeordersystem.type.UserRole;

@Service
@Transactional(readOnly = true)
public class UserService {

	private final UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public Long getUserCount() {

		return userRepository.count();
	}

	public Long getCustomerCount() {

		return userRepository.countByRole(UserRole.CUSTOMER);
	}

	public Long getAdminCount() {

		return userRepository.countByRole(UserRole.ADMIN);
	}
}
