package com.product.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.product.dto.CategoryDTO;
import com.product.entity.Category;
import com.product.exception.CategoryAlreadyExistException;
import com.product.mapper.CategoryMapper;
import com.product.repository.CategoryRepository;

@Service
public class CategoryServiceImpl implements CategoryService {

//	@Autowired
	private CategoryRepository categoryRepository;

	@Override
	public CategoryDTO createCategory(CategoryDTO categoryDTO) {
		
		Optional<Category> optionalCategory=categoryRepository.findByName(categoryDTO.getName());
		
		if(optionalCategory.isPresent()) {
			throw new CategoryAlreadyExistException("Category already exist with name:"+categoryDTO.getName());
		}

		Category category = CategoryMapper.toEntity(categoryDTO);
		category = categoryRepository.save(category);
		return CategoryMapper.toDTO(category);
	}

	@Override
	public List<CategoryDTO> getAllCategories() {
		return categoryRepository.findAll().stream().map(CategoryMapper::toDTO).toList();
	}

	@Override
	public CategoryDTO getCategoryById(Long id) {

		Category category = categoryRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Category not found with id:" + id));
		return CategoryMapper.toDTO(category);
	}

	@Override
	public CategoryDTO updateCategory(Long id, CategoryDTO categoryDTO) {
		Category category = categoryRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Category not found with id:" + id));
		category.setName(categoryDTO.getName());
		category = categoryRepository.save(category);
		return CategoryMapper.toDTO(category);
	}

	@Override
	public void deleteCategory(Long id) {
		Category category = categoryRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Category not found with id:" + id));
		categoryRepository.delete(category);
	}

}
