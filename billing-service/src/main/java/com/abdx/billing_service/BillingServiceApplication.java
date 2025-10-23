package com.abdx.billing_service;

import com.abdx.billing_service.entities.Bill;
import com.abdx.billing_service.entities.ProductItem;
import com.abdx.billing_service.feign.CustomerRestClient;
import com.abdx.billing_service.feign.ProductRestClient;
import com.abdx.billing_service.model.Customer;
import com.abdx.billing_service.model.Product;
import com.abdx.billing_service.repository.BillRepository;
import com.abdx.billing_service.repository.ProductItemRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Collection;
import java.util.Date;
import java.util.Random;

@Slf4j
@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(BillingServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(BillRepository billRepository, ProductItemRepository productItemRepository, ProductRestClient productRestClient, CustomerRestClient customerRestClient) {
		Collection<Customer> customers = customerRestClient.findAllCustomers().getContent();
		Collection<Product> products = productRestClient.findAllProducts().getContent();

		return args -> {
			customers.forEach(customer -> {
				Bill bill = Bill.builder()
						.billingDate(new Date())
						.customerId(customer.getId())
						.build();
				billRepository.save(bill);

				products.forEach(product -> {
					ProductItem productItem = ProductItem.builder()
							.bill(bill)
							.productId(product.getId())
							.quantity(Math.abs(new Random().nextInt() % 100))
							.unitPrice(product.getPrice())
							.build();

					productItemRepository.save(productItem);
				});

			});
		};
	}
}
