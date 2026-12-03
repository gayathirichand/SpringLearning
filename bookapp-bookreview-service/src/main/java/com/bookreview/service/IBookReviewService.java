package com.bookreview.service;

import java.util.List;

import com.bookreview.model.Book;
import com.bookreview.model.Review;

public interface IBookReviewService {

	List<Review> getReviewsByBookId(int bookId);

	List<Book> getBookByRating(int rating);

	List<String> getTitlesByAuthRating(String author, int rating);
}
