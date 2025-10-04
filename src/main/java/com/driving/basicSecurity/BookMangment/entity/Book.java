package com.driving.basicSecurity.BookMangment.entity;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;

@Entity
public class Book {

	@Id
	private String id; // (Long, auto-generated)ś

	private String title; // (String, required, min length 3)

	private String author; // (String, required)

	private double price; // (Double, must be > 0)
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String publishedDate;

	@PrePersist
	public void generateBook_Id() {
		// Generate random 6-digit number or use sequence logic
		int randomPart = (int) (Math.random() * 900000) + 100000;
		this.id = "book_id" + randomPart;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getPublishedDate() {
		return publishedDate;
	}

	public void setPublishedDate(String publishedDate) {
		this.publishedDate = publishedDate;
	}

}
