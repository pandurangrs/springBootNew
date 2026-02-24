package com.product.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.product.dto.CategoryDTO;
import com.product.service.CategoryService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/categories")
@AllArgsConstructor
public class CategoryController {

	private final CategoryService categoryService;

	// create category
	@PostMapping("category")
	public ResponseEntity<CategoryDTO> createCategory(@RequestBody CategoryDTO categoryDTO) {
		CategoryDTO categoryDto = categoryService.createCategory(categoryDTO);
		return new ResponseEntity<>(categoryDto, HttpStatus.CREATED);
	}

	// get categories
	@GetMapping("category")
	public ResponseEntity<List<CategoryDTO>> getAllCategories() {
		List<CategoryDTO> categories = categoryService.getAllCategories();
		return new ResponseEntity<>(categories, HttpStatus.OK);
	}

	// get category by id
	@GetMapping("category/{id}")
	public ResponseEntity<CategoryDTO> getCategoryById(@PathVariable Long id) {
		CategoryDTO categoryDto = categoryService.getCategoryById(id);
		return new ResponseEntity<>(categoryDto, HttpStatus.OK);
	}

	// update category
	@PutMapping("category/{id}")
	public ResponseEntity<CategoryDTO> updateCategory(@PathVariable Long id, @RequestBody CategoryDTO categoryDTO) {
		CategoryDTO categoryDto = categoryService.updateCategory(id, categoryDTO);
		return new ResponseEntity<>(categoryDto, HttpStatus.OK);
	}

	// delete category by id
	@DeleteMapping("category/{id}")
	public ResponseEntity<String> deleteCategory(@PathVariable Long id) {
		categoryService.deleteCategory(id);
		return new ResponseEntity<>("Category deleted successfully", HttpStatus.OK);
	}

}
