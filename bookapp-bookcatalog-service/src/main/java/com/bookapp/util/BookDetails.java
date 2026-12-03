package com.bookapp.util;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import com.bookapp.model.Book;

@Component
public class BookDetails {

	public List<Book> showBooks(){
		return Arrays.asList(
				new Book("Java",1,"Kathy","Tech",700),
				new Book("Angular",2,"Kevin","Tech",1700),
				new Book("Leadership",3,"Robin","Selfhelp",480),
				new Book("5 AM Club",4,"Robin","Tech",400),
				new Book("Secret",5,"Rhonda","Selfhelp",870));
	}

}
