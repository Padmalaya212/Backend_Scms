package com.scms.service;

import org.springframework.beans.factory.annotation.Autowired;

import com.scms.entity.User;
import com.scms.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

	@Autowired
	private UserRepository userRepository;

    AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean validateLogin(String username, String password) {
        User user = userRepository.findByUsernameAndPassword(username, password);
        return user != null;
    }
}
