package com.bookapp.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookapp.model.Book;
import com.bookapp.service.IBookCatlaogService;

@RestController
@RequestMapping("/book-catalog-service/v1")
public class BookCatalogController {
	@Autowired
	private IBookCatlaogService bookCatlaogService;

	
//	http://localhost:8081/book-catalog-service/v1/bookcatalog        (Method is GET)
	@GetMapping("/bookcatalog")
	ResponseEntity<List<Book>> viewAll() {
		List<Book> books = bookCatlaogService.getAll();
		return ResponseEntity.ok(books);
	}

//	http://localhost:8081/book-catalog-service/v1/bookcatalog/category/Tech        (Method is GET)
	@GetMapping("/bookcatalog/category/{category}")
	ResponseEntity<List<Book>> viewByCategory(@PathVariable String category) {
		List<Book> books = bookCatlaogService.getByCategory(category);
		return ResponseEntity.ok(books);

	}

//	http://localhost:8081/book-catalog-service/v1/bookcatalog/bookId/1        (Method is GET)
	@GetMapping("/bookcatalog/bookId/{bookId}")
	ResponseEntity<Book> viewById(@PathVariable int bookId) {
		Optional<Book> bookopt = bookCatlaogService.getById(bookId);
		if (bookopt.isPresent()) {
			Book book = bookopt.get();
			return ResponseEntity.ok(book);
		} else {
			return null;
		}

	}
}
