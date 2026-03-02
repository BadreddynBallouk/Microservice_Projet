package org.sid.inventory_service;

import org.sid.inventory_service.entities.Product;
import org.sid.inventory_service.repo.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.Random;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}
@Bean
    CommandLineRunner start(ProductRepository productRepository) {
    return args -> {
        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            productRepository.saveAll(List.of(
                    Product.builder()
                            .name("product" + i)
                            .price(1200 + Math.random() * 1000)
                            .quantity(1 + random.nextInt(200)).build()


            ));
        }
    };

}
}
