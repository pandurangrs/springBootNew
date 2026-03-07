package com.product.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;

@Tag(name = "Category Controller", description = "CREATE | READ | UPDATE | DELETE for Category REST API")

@RestController
@RequestMapping("/api/categories")
@AllArgsConstructor
public class CategoryController {

	private final CategoryService categoryService;

	// create category
	@PreAuthorize("hasAuthority('ROLE_ADMIN')")
	@ApiResponse(responseCode = "201", description = "Category created successfully")
	@Operation(summary = "Create a new category", description = "Create a new category with the provided details")
	@PostMapping("category")
	public ResponseEntity<CategoryDTO> createCategory(@RequestBody CategoryDTO categoryDTO) {
		CategoryDTO categoryDto = categoryService.createCategory(categoryDTO);
		return new ResponseEntity<>(categoryDto, HttpStatus.CREATED);
	}

	// get categories
	@Operation(summary = "Get all categories", description = "Get a list of all categories")
	@GetMapping("category")
	public ResponseEntity<List<CategoryDTO>> getAllCategories() {
		List<CategoryDTO> categories = categoryService.getAllCategories();
		return new ResponseEntity<>(categories, HttpStatus.OK);
	}

	// get category by id
	@Operation(summary = "Get category by ID", description = "Get a category by its unique ID")
	@GetMapping("category/{id}")
	public ResponseEntity<CategoryDTO> getCategoryById(@PathVariable Long id) {
		CategoryDTO categoryDto = categoryService.getCategoryById(id);
		return new ResponseEntity<>(categoryDto, HttpStatus.OK);
	}

	// update category
	@Operation(summary = "Update category by ID", description = "Update an existing category by its unique ID")
	@PutMapping("category/{id}")
	public ResponseEntity<CategoryDTO> updateCategory(@PathVariable Long id, @RequestBody CategoryDTO categoryDTO) {
		CategoryDTO categoryDto = categoryService.updateCategory(id, categoryDTO);
		return new ResponseEntity<>(categoryDto, HttpStatus.OK);
	}

	// delete category by id
	@PreAuthorize("hasAuthority('ROLE_ADMIN')")
	@Operation(summary = "Delete category by ID", description = "Delete an existing category by its unique ID")
	@DeleteMapping("category/{id}")
	public ResponseEntity<String> deleteCategory(@PathVariable Long id) {
		categoryService.deleteCategory(id);
		return new ResponseEntity<>("Category deleted successfully", HttpStatus.OK);
	}

}
