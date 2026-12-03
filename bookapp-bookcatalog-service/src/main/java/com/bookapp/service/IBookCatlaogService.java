package com.bookapp.service;

import java.util.List;
import java.util.Optional;

import com.bookapp.model.Book;


public interface IBookCatlaogService {
	
	
	public List<Book> getAll();
	public List<Book> getByCategory(String category);
	public Optional<Book> getById(int bookId);

	

}
