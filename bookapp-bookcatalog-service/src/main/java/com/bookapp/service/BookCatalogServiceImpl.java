package com.bookapp.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bookapp.model.Book;
import com.bookapp.util.BookDetails;

@Service
public class BookCatalogServiceImpl implements IBookCatlaogService {
	
	private BookDetails bookDetails;
	

	public BookCatalogServiceImpl(BookDetails bookDetails) {
		super();
		this.bookDetails = bookDetails;
	}

	@Override
	public List<Book> getAll() {
		return bookDetails.showBooks();
	}

	@Override
	public List<Book> getByCategory(String category) {
		return bookDetails.showBooks().stream()
				.filter(book->book.getCategory().equals(category))
				.collect(Collectors.toList());
	}

	@Override
	public Optional<Book> getById(int bookId) {
		return bookDetails.showBooks().stream()
				.filter(book->book.getBookId()==bookId)
				.findFirst();
	}

}
