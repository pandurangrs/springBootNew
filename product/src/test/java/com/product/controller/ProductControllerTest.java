package com.product.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.product.dto.ProductDTO;
import com.product.exception.CategoryNotFoundException;
import com.product.service.ProductService;

@SpringBootTest
@AutoConfigureMockMvc
public class ProductControllerTest {

 @Autowired
 private MockMvc mockMvc;

 @MockBean
 private ProductService productService;

 @Autowired
 private ObjectMapper objectMapper;

 private ProductDTO productDTO;

 @BeforeEach
 public void setUp() {
  productDTO = new ProductDTO();
  productDTO.setId(1L);
  productDTO.setName("Laptop");
  productDTO.setDescription("High performance laptop");
  productDTO.setPrice(999.99);
  productDTO.setCategoryId(1L);
 }

 @Test
 @WithMockUser(roles = "SELLER")
 public void testCreateProduct() throws Exception {
  when(productService.createProduct(any(ProductDTO.class))).thenReturn(productDTO);

  mockMvc.perform(post("/api/products/product")
    .contentType(MediaType.APPLICATION_JSON)
    .content(objectMapper.writeValueAsString(productDTO)))
   .andExpect(status().isCreated())
   .andExpect(jsonPath("$.id").value(1L))
   .andExpect(jsonPath("$.name").value("Laptop"))
   .andExpect(jsonPath("$.price").value(999.99));

  verify(productService, times(1)).createProduct(any(ProductDTO.class));
 }

// @Test
// @WithMockUser(roles = "USER")
// public void testCreateProductUnauthorized() throws Exception {
//  mockMvc.perform(post("/api/products/product")
//    .contentType(MediaType.APPLICATION_JSON)
//    .content(objectMapper.writeValueAsString(productDTO)))
//   .andExpect(status().isForbidden());
//
//  verify(productService, never()).createProduct(any(ProductDTO.class));
// }
//
// @Test
// @WithMockUser(roles = "SELLER")
// public void testCreateProductCategoryNotFound() throws Exception {
//  when(productService.createProduct(any(ProductDTO.class)))
//   .thenThrow(new CategoryNotFoundException("Category not found"));
//
//  mockMvc.perform(post("/api/products/product")
//    .contentType(MediaType.APPLICATION_JSON)
//    .content(objectMapper.writeValueAsString(productDTO)))
//   .andExpect(status().isNotFound());
//
//  verify(productService, times(1)).createProduct(any(ProductDTO.class));
// }
//
// @Test
// @WithMockUser(roles = "USER")
// public void testGetAllProducts() throws Exception {
//  List<ProductDTO> products = List.of(productDTO);
//  when(productService.getAllProducts()).thenReturn(products);
//
//  mockMvc.perform(get("/api/products/")
//    .contentType(MediaType.APPLICATION_JSON))
//   .andExpect(status().isOk())
//   .andExpect(jsonPath("$[0].id").value(1L))
//   .andExpect(jsonPath("$[0].name").value("Laptop"))
//   .andExpect(jsonPath("$[0].price").value(999.99));
//
//  verify(productService, times(1)).getAllProducts();
// }
//
// @Test
// @WithMockUser(roles = "USER")
// public void testGetAllProductsEmpty() throws Exception {
//  when(productService.getAllProducts()).thenReturn(List.of());
//
//  mockMvc.perform(get("/api/products/")
//    .contentType(MediaType.APPLICATION_JSON))
//   .andExpect(status().isOk())
//   .andExpect(jsonPath("$").isArray())
//   .andExpect(jsonPath("$.length()").value(0));
//
//  verify(productService, times(1)).getAllProducts();
// }
//
// @Test
// @WithMockUser(roles = "USER")
// public void testGetProductById() throws Exception {
//  when(productService.getProductById(1L)).thenReturn(productDTO);
//
//  mockMvc.perform(get("/api/products/product/1")
//    .contentType(MediaType.APPLICATION_JSON))
//   .andExpect(status().isOk())
//   .andExpect(jsonPath("$.id").value(1L))
//   .andExpect(jsonPath("$.name").value("Laptop"))
//   .andExpect(jsonPath("$.description").value("High performance laptop"));
//
//  verify(productService, times(1)).getProductById(1L);
// }
//
// @Test
// @WithMockUser(roles = "USER")
// public void testGetProductByIdNotFound() throws Exception {
//  when(productService.getProductById(999L))
//   .thenThrow(new RuntimeException("Product not found with id: 999"));
//
//  mockMvc.perform(get("/api/products/product/999")
//    .contentType(MediaType.APPLICATION_JSON))
//   .andExpect(status().isInternalServerError());
//
//  verify(productService, times(1)).getProductById(999L);
// }
//
// @Test
// @WithMockUser(roles = "USER")
// public void testUpdateProduct() throws Exception {
//  ProductDTO updatedDTO = new ProductDTO();
//  updatedDTO.setId(1L);
//  updatedDTO.setName("Desktop");
//  updatedDTO.setDescription("Gaming desktop");
//  updatedDTO.setPrice(1299.99);
//  updatedDTO.setCategoryId(1L);
//
//  when(productService.updateProduct(1L, updatedDTO)).thenReturn(updatedDTO);
//
//  mockMvc.perform(put("/api/products/product/1")
//    .contentType(MediaType.APPLICATION_JSON)
//    .content(objectMapper.writeValueAsString(updatedDTO)))
//   .andExpect(status().isOk())
//   .andExpect(jsonPath("$.name").value("Desktop"))
//   .andExpect(jsonPath("$.price").value(1299.99));
//
//  verify(productService, times(1)).updateProduct(1L, updatedDTO);
// }
//
// @Test
// @WithMockUser(roles = "USER")
// public void testUpdateProductNotFound() throws Exception {
//  when(productService.updateProduct(999L, productDTO))
//   .thenThrow(new RuntimeException("Product not found with id: 999"));
//
//  mockMvc.perform(put("/api/products/product/999")
//    .contentType(MediaType.APPLICATION_JSON)
//    .content(objectMapper.writeValueAsString(productDTO)))
//   .andExpect(status().isInternalServerError());
//
//  verify(productService, times(1)).updateProduct(999L, productDTO);
// }
//
// @Test
// @WithMockUser(roles = "SELLER")
// public void testDeleteProduct() throws Exception {
//  doNothing().when(productService).deleteProductById(1L);
//
//  mockMvc.perform(delete("/api/products/product/1")
//    .contentType(MediaType.APPLICATION_JSON))
//   .andExpect(status().isOk())
//   .andExpect(content().string("Product deleted successfully"));
//
//  verify(productService, times(1)).deleteProductById(1L);
// }
//
// @Test
// @WithMockUser(roles = "USER")
// public void testDeleteProductUnauthorized() throws Exception {
//  mockMvc.perform(delete("/api/products/product/1")
//    .contentType(MediaType.APPLICATION_JSON))
//   .andExpect(status().isForbidden());
//
//  verify(productService, never()).deleteProductById(1L);
// }
//
// @Test
// @WithMockUser(roles = "SELLER")
// public void testDeleteProductNotFound() throws Exception {
//  doThrow(new RuntimeException("Product not found with id: 999"))
//   .when(productService).deleteProductById(999L);
//
//  mockMvc.perform(delete("/api/products/product/999")
//    .contentType(MediaType.APPLICATION_JSON))
//   .andExpect(status().isInternalServerError());
//
//  verify(productService, times(1)).deleteProductById(999L);
// }
}
