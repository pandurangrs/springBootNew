package com.product.mapper;

import com.product.dto.ProductDTO;
import com.product.entity.Category;
import com.product.entity.Product;

public class ProductMapper {

	// Dto to entity
	public static Product toEntity(ProductDTO productDTO,Category category) {
		Product product = new Product();
		product.setId(productDTO.getId());
		product.setName(productDTO.getName());
		product.setDescription(productDTO.getDescription());
		product.setPrice(productDTO.getPrice());
		product.setCategory(category);
		return product;
	} 

	// Entity to Dto
	public static ProductDTO toDTO(Product product) {
		return new ProductDTO(product.getId(), product.getName(), product.getDescription(), product.getPrice(),
				product.getCategory().getId());
	}
}
