package com.example.LibraryManagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.LibraryManagement.entity.Book;
import com.example.LibraryManagement.repository.BookRepository;

@RestController
@RequestMapping("/api")
public class BookController {
	
	@Autowired
	private BookRepository bookRepository;

	@PostMapping("/books")
	public Book addBook(@RequestBody Book book) {
		return bookRepository.save(book);
	}

	@GetMapping("/books")
	public List<Book> getAllBooks() {
		return bookRepository.findAll();
	}

	@PutMapping("/books/{id}")
	public Book updateBook(@PathVariable Long id, @RequestBody Book bookDetails) {
		Book book = bookRepository.findById(id).orElseThrow();
		book.setTitle(bookDetails.getTitle());
		book.setPublishDate(bookDetails.getPublishDate());
		book.setReader(bookDetails.getReader());
		book.setCategory(bookDetails.getCategory());
		book.setAuthor(bookDetails.getAuthor());
		return bookRepository.save(book);
	}

	@DeleteMapping("/books/{id}")
	public String deleteBook(@PathVariable Long id) {
		bookRepository.deleteById(id);
		return "Deleted Successfully";
	}




}
