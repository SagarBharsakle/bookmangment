package com.driving.basicSecurity.BookMangment.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.driving.basicSecurity.BookMangment.entity.Book;
import com.driving.basicSecurity.BookMangment.repo.BookRepo;
@Service
public class BookServiceImp implements BookSerive {

	@Autowired
	private BookRepo bookrepo;

	@Override
	public Book addNewBook(Book b) {
		Book save = bookrepo.save(b);
		return save;
	}

	@Override
	public List<Book> getAllBook() {
		List<Book> findAll = bookrepo.findAll();
		return findAll;
	}

	@Override
	public Book getById(Long id) {
		Optional<Book> findById = bookrepo.findById(id);
		findById.ifPresentOrElse((book) -> System.out.println("Book:" + book),
				() -> System.out.println("Book notFound"));
		return findById.orElse(null);
	}

	@Override
	public Book updatedBook(Long id, Book b) {
		Book existing = bookrepo.getByIdCustom(id);
		existing.setAuthor(b.getAuthor());
		existing.setPrice(b.getPrice());
		existing.setTitle(b.getTitle());
		existing.setPublishedDate(b.getPublishedDate());
		return bookrepo.save(existing);
	}

	@Override
	public String deleteBook(Long id) {
		bookrepo.deleteById(id);
		return "Book is detlete Sucessfully";
	}

}
