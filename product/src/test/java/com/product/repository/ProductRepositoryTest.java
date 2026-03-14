package com.product.repository;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.product.entity.Category;
import com.product.entity.Product;

@DataJpaTest
public class ProductRepositoryTest {

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private CategoryRepository categoryRepository;

	private Product product;
	private Category category;

	@BeforeEach
	public void setUp() {
		category = new Category();
		category.setName("Electronics");
		categoryRepository.save(category);

		product = new Product();
		product.setName("Laptop");
		product.setDescription("High performance laptop");
		product.setPrice(999.99);
		product.setCategory(category);
		productRepository.save(product);
	}

	@AfterEach
	public void tearDown() {

	}

	@Test
	public void testSaveProduct() {

		Product savedProduct = productRepository.save(product);
		assertNotNull(savedProduct.getId());
		assertEquals("Laptop", savedProduct.getName());
		assertEquals(999.99, savedProduct.getPrice());
	}

	@Test
	public void testFindProductById() {
		Product savedProduct = productRepository.save(product);
		Product foundProduct = productRepository.findById(savedProduct.getId()).orElse(null);
		assertNotNull(foundProduct);
		assertEquals("Laptop", foundProduct.getName());
	}

	@Test
	public void testFindAllProducts() {
		productRepository.save(product);
		assertEquals(1, productRepository.findAll().size());
	}

	@Test
	public void testUpdateProduct() {
		Product savedProduct = productRepository.save(product);
		savedProduct.setPrice(1099.99);
		Product updatedProduct = productRepository.save(savedProduct);
		assertEquals(1099.99, updatedProduct.getPrice());
	}

	@Test
	public void testDeleteProduct() {
		Product savedProduct = productRepository.save(product);
		productRepository.deleteById(savedProduct.getId());
		assertFalse(productRepository.existsById(savedProduct.getId()));
	}

	@Test
	public void testProductNotFound() {
		assertFalse(productRepository.findById(999L).isPresent());
	}
}
