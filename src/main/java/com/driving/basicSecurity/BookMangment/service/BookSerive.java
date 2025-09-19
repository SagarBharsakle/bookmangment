package com.driving.basicSecurity.BookMangment.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.driving.basicSecurity.BookMangment.entity.Book;


public interface BookSerive {

	public Book addNewBook(Book b);

	public List<Book> getAllBook();

	public Book getById(Long id);

	public Book updatedBook(Long id, Book b);

	public String deleteBook(Long id);

}
