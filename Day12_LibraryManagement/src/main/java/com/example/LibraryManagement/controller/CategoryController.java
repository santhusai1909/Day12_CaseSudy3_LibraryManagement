package com.example.LibraryManagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.LibraryManagement.entity.Category;
import com.example.LibraryManagement.repository.CategoryRepository;

@RestController
@RequestMapping("/api")
public class CategoryController {

	@Autowired
	private CategoryRepository categoryRepository;
	
	@PostMapping("/categories")
	public Category addCategory(@RequestBody Category category) {
		return categoryRepository.save(category);
	}

	@GetMapping("/categories")
	public List<Category> getAllCategories() {
		return categoryRepository.findAll();
	}

	@PutMapping("/categories/{id}")
	public Category updateCategory(@PathVariable Long id, @RequestBody Category categoryDetails) {
		Category category = categoryRepository.findById(id).orElseThrow();
		category.setName(categoryDetails.getName());
		return categoryRepository.save(category);
	}

	@DeleteMapping("/categories/{id}")
	public String deleteCategory(@PathVariable Long id) {
		categoryRepository.deleteById(id);
		return "Deleted Successfully";
	}
}
