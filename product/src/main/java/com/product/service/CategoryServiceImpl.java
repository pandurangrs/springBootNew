package com.product.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.product.dto.CategoryDTO;
import com.product.entity.Category;
import com.product.mapper.CategoryMapper;
import com.product.repository.CategoryRepository;

@Service
public class CategoryServiceImpl implements CategoryService {
	
	
	@Autowired
	private CategoryRepository categoryRepository;

	@Override
	public CategoryDTO createCategory(CategoryDTO categoryDTO) {
		
		Category category=CategoryMapper.toEntity(categoryDTO);
		category=categoryRepository.save(category);
		return CategoryMapper.toDTO(category);
	}

	@Override
	public List<CategoryDTO> getAllCategories() {
		return null;
	}

	@Override
	public CategoryDTO getCategoryById(Long id) {
		return null;
	}

	@Override
	public CategoryDTO updateCategory(Long id, CategoryDTO categoryDTO) {
		return null;
	}

	@Override
	public void deleteCategory(Long id) {

	}

}
