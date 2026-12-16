package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class LoginController {
	
	private final com.example.demo.service.UserService userService;
	
	public LoginController(com.example.demo.service.UserService userService) {
		this.userService = userService;
	}
	
	//ログイン画面表示
	@GetMapping("/login")
	public String loginForm() {
		return "login";
	}
	
	//ユーザー登録画面表示
	@GetMapping("/register")
	public String registerForm() {
	return "register";
	}
	
	//ユーザー登録処理
	@PostMapping("/register")
	public String register(@RequestParam String username,
							@RequestParam String password,
							Model model) {
		
		try {
			userService.register(username, password);
			return "redirect:/login?registered"; //登録成功
			}catch(IllegalArgumentException e){
			model.addAttribute("errorMessage",e.getMessage());
			return "register"; //登録エラー発生、登録画面に戻る
			
		}
		
	}
	
	@GetMapping("/")
	public String index() {
		return "redirect:/books";
	}
	
			
	

}
