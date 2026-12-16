package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Book;
import com.example.demo.entity.User;

public interface  BookRepository extends JpaRepository<Book, Long>{
	
	List<Book> findByUser(User user);

}
