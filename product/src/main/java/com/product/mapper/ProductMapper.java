package com.product.mapper;

import com.product.dto.ProductDTO;
import com.product.entity.Product;

public class ProductMapper {

	// Dto to entity
	public static Product toEntity(ProductDTO productDTO) {
		Product product = new Product();
		product.setId(productDTO.getId());
		product.setName(productDTO.getName());
		product.setDescription(productDTO.getDescription());
		product.setPrice(productDTO.getPrice());

		return product;
	} 

	// Entity to Dto
	public static ProductDTO toDTO(Product product) {
		return new ProductDTO(product.getId(), product.getName(), product.getDescription(), product.getPrice(),
				CategoryMapper.toDTO(product.getCategory()));
	}
}
