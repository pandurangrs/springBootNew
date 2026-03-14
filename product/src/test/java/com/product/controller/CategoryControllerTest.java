package com.product.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import static org.mockito.ArgumentMatchers.any;

import com.product.dto.CategoryDTO;
import com.product.service.CategoryServiceImpl;

@ExtendWith(MockitoExtension.class)
public class CategoryControllerTest {

	@Mock
	private CategoryServiceImpl categoryService;

	@InjectMocks
	private CategoryController categoryController;

	private MockMvc mockMvc;

	@BeforeEach
	void setUp() {
		mockMvc = MockMvcBuilders.standaloneSetup(categoryController).build();
		
		
	}

	@AfterEach
	void tearDown() {

	}

	@Test
	void getAllCategories_getAllCategoriesShouldReturnListOfCategoryDTO() throws Exception {
		CategoryDTO categoryDTO1 = new CategoryDTO();
		categoryDTO1.setId(1L);
		categoryDTO1.setName("test1");
		List<CategoryDTO> categoryList = List.of(categoryDTO1);
		when(categoryService.getAllCategories()).thenReturn(List.of(categoryDTO1));

		mockMvc.perform(get("/api/categories/category")).andExpect(status().isOk())
				.andExpect(jsonPath("$.size()").value(categoryList.size()))
				.andExpect(jsonPath("$[0].name").value(categoryDTO1.getName()));

	}

	@Test
	void createCategory_createCategoryShouldReturnCreatedCategoryDTO() throws Exception {
		CategoryDTO categoryDTO = new CategoryDTO();
		categoryDTO.setId(1L);
		categoryDTO.setName("test1");
		
		when(categoryService.createCategory(any(CategoryDTO.class))).thenReturn(categoryDTO);
		mockMvc.perform(post("/api/categories/category")
		.contentType(MediaType.APPLICATION_JSON)
		.content("{\"id\":1,\"name\":\"test1\"}"))
		.andExpect(status().isCreated())
		.andExpect(jsonPath("$.name").value(categoryDTO.getName()));
		

	}
}
