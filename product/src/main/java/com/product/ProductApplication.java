package com.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(info = @Info(title = "Product Service REST API Documentation",
version = "1.0", description = "Product Service REST API Documentation",
contact = @Contact(name = "Pandurang R. Shinde Full Stack Java Developer",
email = "pandurangshinde190@gmail.com")),
externalDocs=@ExternalDocumentation(description = "Product Service REST API Documentation",
url = "http://localhost:8081/v3/api-docs")
)
@SpringBootApplication
public class ProductApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductApplication.class, args);
		System.out.println("Product Service is running...");
	}

}
