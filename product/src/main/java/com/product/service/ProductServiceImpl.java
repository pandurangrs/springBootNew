package com.product.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.product.dto.ProductDTO;
import com.product.entity.Category;
import com.product.entity.Product;
import com.product.exception.CategoryNotFoundException;
import com.product.mapper.ProductMapper;
import com.product.repository.CategoryRepository;
import com.product.repository.ProductRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

	private final ProductRepository productRepository;

	private final CategoryRepository categoryRepository;

	@Override
	public ProductDTO createProduct(ProductDTO productDTO) {

		Category category = categoryRepository.findById(productDTO.getCategoryId())
				.orElseThrow(() -> new CategoryNotFoundException("Category not found with id: " + productDTO.getCategoryId()));

		// Convert DTO to entity
		Product product = ProductMapper.toEntity(productDTO, category);

		product = productRepository.save(product);

		// Convert entity to DTO
		return ProductMapper.toDTO(product);
	}

	@Override
	public List<ProductDTO> getAllProducts() {

		return productRepository.findAll().stream().map(ProductMapper::toDTO).toList();
	}

	@Override
	public ProductDTO getProductById(Long id) {

		return productRepository.findById(id).map(ProductMapper::toDTO)
				.orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
	}

	@Override
	public ProductDTO updateProduct(Long id, ProductDTO productDTO) {
		Product existingProduct = productRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
		Category category = categoryRepository.findById(productDTO.getCategoryId())
				.orElseThrow(() -> new RuntimeException("Category not found with id: " + productDTO.getCategoryId()));

		existingProduct.setName(productDTO.getName());
		existingProduct.setDescription(productDTO.getDescription());
		existingProduct.setPrice(productDTO.getPrice());
		existingProduct.setCategory(category);
		Product product = productRepository.save(existingProduct);
		return ProductMapper.toDTO(product);
	}

	@Override
	public void deleteProductById(Long id) {
		Product existingProduct = productRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
		existingProduct.setCategory(null);
		productRepository.delete(existingProduct);
	}

}
