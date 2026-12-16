package com.example.demo.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {
	
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	
	//新規登録
	@Transactional
	public User register(String username, String rawPassword) {
		String trimmedUsername = username.trim();
		
		if(userRepository.existsByUsername(trimmedUsername)) {
			throw new IllegalArgumentException("既に使われているユーザー名です");
			
		}
		
		User user = new User();
		user.setUsername(trimmedUsername);
		user.setPassword(passwordEncoder.encode(rawPassword));
		user.setRole("ROLE_USER");
		
		return userRepository.save(user);
	}
	
	//管理画面：一覧取得
	@Transactional(readOnly = true)
	public List<User> findAll(){
		return userRepository.findAll();
	}
	
	
	
	//管理画面：削除
	@Transactional
	public void deleteById(Long id) {
		userRepository.deleteById(id);
	}
}
