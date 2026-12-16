package com.example.demo.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Book;
import com.example.demo.entity.User;
import com.example.demo.repository.BookRepository;
import com.example.demo.repository.UserRepository;

@Controller
@RequestMapping("/books")
public class BookController {
	
	private final BookRepository bookRepository;
	private final UserRepository userRepository;
	
	
	private BookController(BookRepository bookRepository, UserRepository userRepository) {
		this.bookRepository = bookRepository;
		this.userRepository = userRepository;
	}
	
	//書籍一覧と登録フォームの表示
	@GetMapping 
	public String listBooks(@AuthenticationPrincipal UserDetails userDetails, Model model) {
		User currentUser = userRepository.findByUsername(userDetails.getUsername())
				.orElseThrow(() -> new IllegalArgumentException("ユーザーが見つかりません"));
		
		model.addAttribute("books",bookRepository.findByUser(currentUser));
		return "books";
	}
	
	//書籍の登録処理
	@PostMapping("/add")
	public String addBook(@RequestParam String title,
						  @RequestParam String author,
						  @AuthenticationPrincipal UserDetails userDetails) {
		User currentUser = userRepository.findByUsername(userDetails.getUsername())
				.orElseThrow(() -> new IllegalArgumentException("ユーザーが見つかりません"));
				
		
		Book book = new Book();
		book.setTitle(title);
		book.setAuthor(author);
		book.setUser(currentUser);
		bookRepository.save(book);
		return "redirect:/books";
	}
	
	//書籍の削除
	@PostMapping("/delete/{id}")
	public String deleteBook(@PathVariable Long id,
							 @AuthenticationPrincipal UserDetails userDetails) {
		Book book = bookRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("書籍が見つかりません"));
		
		if(book.getUser() != null && book.getUser().getUsername().equals(userDetails.getUsername())) {
		
		bookRepository.delete(book);
		}
		return "redirect:/books";
	}
	

}
