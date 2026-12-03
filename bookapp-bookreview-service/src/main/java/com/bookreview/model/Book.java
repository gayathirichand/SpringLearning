package com.bookreview.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Book {

	private String title;
	private Integer bookId;
	private String author;
	private String category;
	private double price;
	
}
