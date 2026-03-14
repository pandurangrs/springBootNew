package com.product.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.product.dto.ProductDTO;
import com.product.entity.Category;
import com.product.entity.Product;
import com.product.exception.CategoryNotFoundException;
import com.product.repository.CategoryRepository;
import com.product.repository.ProductRepository;

@ExtendWith(MockitoExtension.class)
public class ProductServiceImplTest {

	@Mock
	private ProductRepository productRepository;

	@Mock
	private CategoryRepository categoryRepository;

	@InjectMocks
	private ProductServiceImpl productService;

	private Product product;
	private ProductDTO productDTO;
	private Category category;

	@BeforeEach
	public void setUp() {
		category = new Category();
		category.setId(1L);
		category.setName("Electronics");

		product = new Product();
		product.setId(1L);
		product.setName("Laptop");
		product.setDescription("High performance laptop");
		product.setPrice(999.99);
		product.setCategory(category);

		productDTO = new ProductDTO();
		productDTO.setId(1L);
		productDTO.setName("Laptop");
		productDTO.setDescription("High performance laptop");
		productDTO.setPrice(999.99);
		productDTO.setCategoryId(1L);
	}

	@Test
	public void testCreateProduct() {
		when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
		when(productRepository.save(any(Product.class))).thenReturn(product);

		ProductDTO result = productService.createProduct(productDTO);

		assertNotNull(result);
		assertEquals("Laptop", result.getName());
		assertEquals(999.99, result.getPrice());
		verify(categoryRepository, times(1)).findById(1L);
		verify(productRepository, times(1)).save(any(Product.class));
	}

	@Test
	public void testCreateProductCategoryNotFound() {
		when(categoryRepository.findById(1L)).thenReturn(Optional.empty());

		assertThrows(CategoryNotFoundException.class, () -> productService.createProduct(productDTO));
		verify(categoryRepository, times(1)).findById(1L);
		verify(productRepository, never()).save(any(Product.class));
	}

	@Test
	public void testGetAllProducts() {
		List<Product> products = List.of(product);
		when(productRepository.findAll()).thenReturn(products);

		List<ProductDTO> result = productService.getAllProducts();

		assertNotNull(result);
		assertEquals(1, result.size());
		assertEquals("Laptop", result.get(0).getName());
		verify(productRepository, times(1)).findAll();
	}

	@Test
	public void testGetProductById() {
		when(productRepository.findById(1L)).thenReturn(Optional.of(product));

		ProductDTO result = productService.getProductById(1L);

		assertNotNull(result);
		assertEquals("Laptop", result.getName());
		assertEquals(999.99, result.getPrice());
		verify(productRepository, times(1)).findById(1L);
	}

	@Test
	public void testGetProductByIdNotFound() {
		when(productRepository.findById(999L)).thenReturn(Optional.empty());

		assertThrows(RuntimeException.class, () -> productService.getProductById(999L));
		verify(productRepository, times(1)).findById(999L);
	}

	@Test
	public void testUpdateProduct() {
		when(productRepository.findById(1L)).thenReturn(Optional.of(product));
		when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
		when(productRepository.save(any(Product.class))).thenReturn(product);

		ProductDTO updatedDTO = new ProductDTO();
		updatedDTO.setName("Desktop");
		updatedDTO.setDescription("Gaming desktop");
		updatedDTO.setPrice(1299.99);
		updatedDTO.setCategoryId(1L);

		ProductDTO result = productService.updateProduct(1L, updatedDTO);

		assertNotNull(result);
		verify(productRepository, times(1)).findById(1L);
		verify(categoryRepository, times(1)).findById(1L);
		verify(productRepository, times(1)).save(any(Product.class));
	}

	@Test
	public void testUpdateProductNotFound() {
		when(productRepository.findById(999L)).thenReturn(Optional.empty());

		assertThrows(RuntimeException.class, () -> productService.updateProduct(999L, productDTO));
		verify(productRepository, times(1)).findById(999L);
		verify(productRepository, never()).save(any(Product.class));
	}

	@Test
	public void testUpdateProductCategoryNotFound() {
		when(productRepository.findById(1L)).thenReturn(Optional.of(product));
		when(categoryRepository.findById(1L)).thenReturn(Optional.empty());

		assertThrows(RuntimeException.class, () -> productService.updateProduct(1L, productDTO));
		verify(productRepository, times(1)).findById(1L);
		verify(categoryRepository, times(1)).findById(1L);
		verify(productRepository, never()).save(any(Product.class));
	}

	@Test
	public void testDeleteProductById() {
		when(productRepository.findById(1L)).thenReturn(Optional.of(product));

		productService.deleteProductById(1L);

		verify(productRepository, times(1)).findById(1L);
		verify(productRepository, times(1)).delete(product);
	}

	@Test
	public void testDeleteProductByIdNotFound() {
		when(productRepository.findById(999L)).thenReturn(Optional.empty());

		assertThrows(RuntimeException.class, () -> productService.deleteProductById(999L));
		verify(productRepository, times(1)).findById(999L);
		verify(productRepository, never()).delete(any(Product.class));
	}
}
