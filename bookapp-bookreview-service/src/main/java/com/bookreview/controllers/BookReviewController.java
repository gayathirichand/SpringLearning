package com.bookreview.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookreview.model.Book;
import com.bookreview.model.Review;
import com.bookreview.service.IBookReviewService;

@RestController
@RequestMapping("/book-review-service/v1")
public class BookReviewController {

	@Autowired
	IBookReviewService bookReviewService;

//	get all reviews for a book by book id
//	http://localhost:8082/book-review-service/v1/bookreview/bookId/1 
	@GetMapping("/bookreview/bookId/{bookId}")
	ResponseEntity<List<Review>> getReviewsByBookId(@PathVariable int bookId) {
		List<Review> reviews = bookReviewService.getReviewsByBookId(bookId);

		return ResponseEntity.ok(reviews);
	}
//	http://localhost:8082/book-review-service/v1/bookreview/rating/4 
	//get list of books where rating is >4
	@GetMapping("/bookreview/rating/{rating}")
	ResponseEntity<List<Book>> getBookByRating(@PathVariable int rating) {
		List<Book> books = bookReviewService.getBookByRating(rating);

		return ResponseEntity.ok(books);
	}
//	http://localhost:8082/book-review-service/v1/bookreview/author/Tech/rating/4
	// get the titles of books by author where rating is >4
	@GetMapping("/bookreview/author/{author}/rating/{rating}")
	ResponseEntity<List<String>> getTitlesByAuthRating(@PathVariable String author, @PathVariable int rating) {
		List<String> titles = bookReviewService.getTitlesByAuthRating(author, rating);

		return ResponseEntity.ok(titles);
	}
}
