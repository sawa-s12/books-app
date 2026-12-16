package com.example.demo.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@Controller
@RequestMapping("/admin/users")
public class AdminUserController {
	
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	public AdminUserController(UserRepository userRepository,PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}
	
	//ユーザー一覧
	@GetMapping
	public String listUsers(Model model) {
		model.addAttribute("users",userRepository.findAll());
		return "admin/user-list";
	}
	
	//編集画面
	@GetMapping("/edit/{id}")
	public String editUserForm(@PathVariable Long id, Model model) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("ユーザーが見つかりません　ID："+ id));
		model.addAttribute("user",user);
		return "admin/user-edit";	}
	
	
	//編集:更新
	@PostMapping("/update/{id}")
	public String updateUser(@PathVariable Long id,
							 @RequestParam String username,
							 @RequestParam String role,
							 @RequestParam(required = false) String password) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("無効なユーザーID:" +id));
		
		user.setUsername(username);
		user.setRole(role);
		
		//パスワードに新しい入力があった場合ハッシュ化して更新
		if(password != null && !password.isBlank()) {
			user.setPassword(passwordEncoder.encode(password));
		}
		
		userRepository.save(user);
		return "redirect:/admin/users";
	}

}
