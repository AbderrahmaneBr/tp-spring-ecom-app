package com.abdx.customer_service;

import com.abdx.customer_service.config.CustomerConfigParams;
import com.abdx.customer_service.entities.Customer;
import com.abdx.customer_service.repository.CustomerRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@Slf4j
@SpringBootApplication
@ConfigurationPropertiesScan
@EnableConfigurationProperties(CustomerConfigParams.class)
public class CustomerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(CustomerRepository customerRepository) {
		return args -> {
			customerRepository.save(Customer.builder().email("inmemuser1@gmail.com").name("inmemuser1").build());
			customerRepository.save(Customer.builder().email("inmemuser2@gmail.com").name("inmemuser2").build());
			customerRepository.save(Customer.builder().email("inmemuser3@gmail.com").name("inmemuser3").build());
			log.info("Users inserted"); 
		};
	}
}
