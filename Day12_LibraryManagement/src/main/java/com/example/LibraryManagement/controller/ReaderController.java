package com.example.LibraryManagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.LibraryManagement.entity.Reader;
import com.example.LibraryManagement.repository.ReaderRepository;

@RestController
@RequestMapping("/api")
public class ReaderController {

	@Autowired
	private ReaderRepository readerRepository;
	
	@PostMapping("/readers")
	public Reader addReader(@RequestBody Reader reader) {
		return readerRepository.save(reader);
	}

	@GetMapping("/readers")
	public List<Reader> getAllReaders() {
		return readerRepository.findAll();
	}

	@PutMapping("/readers/{id}")
	public Reader updateReader(@PathVariable Long id, @RequestBody Reader readerDetails) {
		Reader reader = readerRepository.findById(id).orElseThrow();
		reader.setName(readerDetails.getName());
		reader.setEmail(readerDetails.getEmail());
		return readerRepository.save(reader);
	}

	@DeleteMapping("/readers/{id}")
	public String deleteReader(@PathVariable Long id) {
		readerRepository.deleteById(id);
		return "Deleted Successfully";
	}

}
