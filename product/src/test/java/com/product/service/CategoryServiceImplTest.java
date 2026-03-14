package com.product.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.product.dto.CategoryDTO;
import com.product.entity.Category;
import com.product.exception.CategoryAlreadyExistException;
import com.product.repository.CategoryRepository;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceImplTest {
	
	@Mock
	private CategoryRepository categoryRepository;
	
	@InjectMocks
	private CategoryServiceImpl categoryService;
	
	private Category category;
	
	private CategoryDTO categoryDTO;

	@BeforeEach
	void setUp() {
		category = new Category();
		category.setId(1L);
		category.setName("test");
		
		categoryDTO = new CategoryDTO();
		categoryDTO.setId(1L);
		categoryDTO.setName("test");
	}

	@AfterEach
	void tearDown() {

	}

	@Test
	void createCategory_createCategoryShouldbeCreated() {
		when(categoryRepository.findByName(categoryDTO.getName())).thenReturn(Optional.empty());
		when(categoryRepository.save(any(Category.class))).thenReturn(category);
		CategoryDTO savedCategoryDTO = categoryService.createCategory(categoryDTO);
		assertNotNull(savedCategoryDTO);
		assertEquals(categoryDTO.getName(), savedCategoryDTO.getName());
	}

	@Test
	void createCategory_ShouldThrowException_WhenCategoryAlreadyExist() {
		when(categoryRepository.findByName(categoryDTO.getName())).thenReturn(Optional.of(category));
		assertThrows(CategoryAlreadyExistException.class, () -> categoryService.createCategory(categoryDTO));
		verify(categoryRepository,times(0)).save(any(Category.class));
	}
}
