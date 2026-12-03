package com.bookreview.service;

import java.util.List;
import java.util.stream.Stream;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.bookreview.model.Book;
import com.bookreview.model.Review;
import com.bookreview.util.ReviewDetails;

@Service
public class BookReviewServiceImpl implements IBookReviewService {

	// make api call to book catalog service
	private String BASEURL = "http://BOOK-CATALOG-SERVICE/book-catalog-service/v1/bookcatalog";

	// inbult class RestTemplate
	private RestTemplate restTemplate;
	private ReviewDetails reviewDetails;

	public BookReviewServiceImpl(RestTemplate restTemplate, ReviewDetails reviewDetails) {
		super();
		this.restTemplate = restTemplate;
		this.reviewDetails = reviewDetails;
	}

	@Override
	public List<Review> getReviewsByBookId(int bookId) {
		// get book by bookId from catalog service
//		http://localhost:8081/book-catalog-service/v1/bookcatalog/bookId/1 
		String url = BASEURL.concat("/bookId/") + bookId;
		ResponseEntity<Book> bookResponse = restTemplate.getForEntity(url, Book.class);
		Book book = bookResponse.getBody();
//	    iterate through the reviews filter and get the new list 
		return reviewDetails.showReviews().stream().filter(review -> review.getBookId() == book.getBookId()).toList();
	}

	@Override
	public List<Book> getBookByRating(int rating) {
//		 make an api call to catalog service to get the list of books
//		 get all books from catalog service
//		http://localhost:8081/book-catalog-service/v1/bookcatalog
		ResponseEntity<Book[]> bookResponse = (ResponseEntity) restTemplate.getForEntity(BASEURL, Book[].class);
		Book[] books = bookResponse.getBody();
//	    iterate through the reviewlist to get the bookIds are greater than 4 filter,map method
//     get only the book id where rating is greater than 4 
		List<Integer> bookIds = reviewDetails.showReviews().stream().filter(review -> review.getRatings() >= 4)
				.map(review -> review.getBookId()).toList();

		// iterate through the books check for matching book id / filter by matching
		// book id
		return Stream.of(books).filter(book -> bookIds.contains(book.getBookId())).toList();

	}

	@Override
	public List<String> getTitlesByAuthRating(String author, int rating) {
		ResponseEntity<Book[]> bookResponse = (ResponseEntity) restTemplate.getForEntity(BASEURL, Book[].class);
		Book[] books = bookResponse.getBody();
		List<Integer> bookIds = reviewDetails.showReviews().stream().filter(review -> review.getRatings() >= 4)
				.map(review -> review.getBookId()).toList();

		return Stream.of(books).filter(book -> book.getAuthor().equals(author))
				.filter(book -> bookIds.contains(book.getBookId())).map(book -> book.getTitle()).toList();
	}

}
