package com.product.mapper;

import com.product.dto.CategoryDTO;
import com.product.entity.Category;

public class CategoryMapper {

	// Entity to Dto
	public static CategoryDTO toDTO(Category category) {
		if (category == null) {
			return null;
		}

		CategoryDTO categoryDTO = new CategoryDTO();
		categoryDTO.setId(category.getId());
		categoryDTO.setName(category.getName());
		
		categoryDTO.setProducts(category.getProducts().stream().map(ProductMapper::toDTO).toList());
		return categoryDTO;
	}

	// Dto to entity
	public static Category toEntity(CategoryDTO categoryDTO) {
		Category category = new Category();
		category.setName(categoryDTO.getName());
		return category;
	}
}
