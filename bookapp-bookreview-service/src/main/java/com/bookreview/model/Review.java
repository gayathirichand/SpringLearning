package com.bookreview.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Review {
	
	private Integer reviewId;
	private String commenterName;
	private String comments;
	private int ratings;
	private int bookId;
	

}
