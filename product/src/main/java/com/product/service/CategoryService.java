package com.product.service;

import java.util.List;

import com.product.dto.CategoryDTO;

public interface CategoryService {
	// create Category
	CategoryDTO createCategory(CategoryDTO categoryDTO);

	// get all category
	List<CategoryDTO> getAllCategories();

	// get category by id
	CategoryDTO getCategoryById(Long id);

	// update category
	CategoryDTO updateCategory(Long id, CategoryDTO categoryDTO);
	// delete category

	void deleteCategory(Long id);

}
