package com.product;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import lombok.extern.slf4j.Slf4j;

@OpenAPIDefinition(info = @Info(title = "Product Service REST API Documentation",
version = "1.0", description = "Product Service REST API Documentation",
contact = @Contact(name = "Pandurang R. Shinde Full Stack Java Developer",
email = "pandurangshinde190@gmail.com")),
externalDocs=@ExternalDocumentation(description = "Product Service REST API Documentation",
url = "http://localhost:8081/v3/api-docs")
)
@SpringBootApplication
@Slf4j
public class ProductApplication {
	
//	private static final Logger logger=LoggerFactory.getLogger(ProductApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(ProductApplication.class, args);
		System.out.println("Product Service is running...");
		
		String name="Pandurang R. Shinde";
		log.info("Product Service is running Successfully... {}",name);
//		logger.warn("Product Service is warn Successfully...");
//		logger.debug("Product Service is debug Successfully...");
//		logger.error("Product Service is error Successfully...");
//		logger.trace("Product Service is trace Successfully...");
		
	}

}
