package com.bookreview.util;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import com.bookreview.model.Review;

@Component
public class ReviewDetails {
	
	
	public List<Review>  showReviews (){
		return Arrays.asList(
				new Review(10,"Akash","Good",5,1),
				new Review(11,"Akhil","Ok",2,1),
				new Review(12,"Jo","Msut Read",4,2),
				new Review(13,"Bhanu","Excellent",5,3),
				new Review(14,"Shiva","Good",5,1),
				new Review(15,"John","Not Worth",2,4),
				new Review(16,"Hari","Good",5,5),
				new Review(17,"Sri","Excellent",5,4),
				new Review(18,"Priya","Good",5,1),
				new Review(19,"Sheila","Good",5,2),
				new Review(20,"Akash","Good",3,2));
	}

}
