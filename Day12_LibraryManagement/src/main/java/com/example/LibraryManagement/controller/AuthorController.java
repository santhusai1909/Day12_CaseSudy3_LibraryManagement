package com.example.LibraryManagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.LibraryManagement.entity.Author;
import com.example.LibraryManagement.repository.AuthorRepository;

@RestController
@RequestMapping("/api")
public class AuthorController {

	
	@Autowired
	private AuthorRepository authorRepository;
	
	@PostMapping("/authors")
	public Author addAuthor(@RequestBody Author author) {
		return authorRepository.save(author);
	}

	@GetMapping("/authors")
	public List<Author> getAllAuthors() {
		return authorRepository.findAll();
	}

	@PutMapping("/authors/{id}")
	public Author updateAuthor(@PathVariable Long id, @RequestBody Author authorDetails) {
		Author author = authorRepository.findById(id).orElseThrow();
		author.setName(authorDetails.getName());
		return authorRepository.save(author);
	}

	@DeleteMapping("/authors/{id}")
	public String deleteAuthor(@PathVariable Long id) {
		authorRepository.deleteById(id);
		return "Deleted Successfully";
	}


}
