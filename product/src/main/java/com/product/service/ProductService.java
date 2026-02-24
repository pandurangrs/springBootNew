package com.product.service;

import java.util.List;

import com.product.dto.ProductDTO;

public interface ProductService {
	// create product
	ProductDTO createProduct(ProductDTO productDTO);
	
	//get all products
	List<ProductDTO> getAllProducts();

	// get product by id
	ProductDTO getProductById(Long id);

	// update product
	ProductDTO updateProduct(Long id, ProductDTO productDTO);

	// delete product by id
	void deleteProductById(Long id);

}
