package com.abdx.inventory_service;

import com.abdx.inventory_service.entities.Product;
import com.abdx.inventory_service.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.UUID;

@Slf4j
@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(ProductRepository productRepository) {
		return args -> {
			productRepository.save(Product.builder().id(UUID.randomUUID().toString()).name("Product 1").price(100).quantity(5).build());
			productRepository.save(Product.builder().id(UUID.randomUUID().toString()).name("Product 2").price(200).quantity(2).build());
			productRepository.save(Product.builder().id(UUID.randomUUID().toString()).name("Product 3").price(400).quantity(8).build());

			log.info("Products Created");
		};
	}
}
