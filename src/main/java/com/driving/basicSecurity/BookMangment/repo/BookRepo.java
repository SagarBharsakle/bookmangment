package com.driving.basicSecurity.BookMangment.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.driving.basicSecurity.BookMangment.entity.Book;

public interface BookRepo extends JpaRepository<Book,Long>{
	@Modifying
	@Query("UPDATE Book b SET b.title = :title, b.author = :author WHERE b.id = :id")
	int updateBook(@Param("id") Long id,
	               @Param("title") String title,
	               @Param("author") String author);

	   @Query("SELECT b FROM Book b WHERE b.id = :id")
	    Book getByIdCustom(Long id);
}
