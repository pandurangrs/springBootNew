package com.product.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.product.dto.ProductDTO;
import com.product.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;


@Tag(name = "Product Controller", description = "CREATE | READ | UPDATE | DELETE for product REST API")
@RestController
@RequestMapping("/api/products/")
@AllArgsConstructor
public class ProductController {

	private final ProductService productService;

	// create product
	@PreAuthorize("hasAuthority('ROLE_SELLER')")
	@ApiResponse(responseCode = "201", description = "Product created successfully")
	@Operation(summary = "Create a new product", description = "Create a new product with the provided details")
	@PostMapping("product") 
	public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO productDTO) {
		ProductDTO createdProduct = productService.createProduct(productDTO);
		return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
	}

	// get products
	@Operation(summary = "Get all products", description = "Get a list of all products")
	@GetMapping()
	public ResponseEntity<List<ProductDTO>> getAllProducts() {
		List<ProductDTO> products = productService.getAllProducts();
		return new ResponseEntity<>(products, HttpStatus.OK);
	}

	// get product by id
	@Operation(summary = "Get product by ID", description = "Get a product by its unique ID")
	@GetMapping("product/{id}")
	public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
		ProductDTO product = productService.getProductById(id);
		return new ResponseEntity<>(product, HttpStatus.OK);
	}

	// update product
	@Operation(summary = "Update product by ID", description = "Update an existing product by its unique ID")
	@PutMapping("product/{id}")
	public ResponseEntity<ProductDTO> updateProduct(@PathVariable Long id, @RequestBody ProductDTO productDTO) {
		ProductDTO updatedProduct = productService.updateProduct(id, productDTO);
		return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
	}

	// delete product by id
	@PreAuthorize("hasAuthority('ROLE_SELLER')")
	@Operation(summary = "Delete product by ID", description = "Delete an existing product by its unique ID")
	@DeleteMapping("product/{id}")
	public ResponseEntity<String> deleteProductById(@PathVariable Long id) {
		productService.deleteProductById(id);
		return new ResponseEntity<>("Product deleted successfully", HttpStatus.OK);
	}
}
