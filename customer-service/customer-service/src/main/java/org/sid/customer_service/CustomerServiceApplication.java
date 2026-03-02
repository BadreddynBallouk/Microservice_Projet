package org.sid.customer_service;

import org.sid.customer_service.entites.Customer;
import org.sid.customer_service.repo.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import lombok.Builder;


import java.util.List;

@SpringBootApplication
public class CustomerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerServiceApplication.class, args);
	}
@Bean
CommandLineRunner start(CustomerRepository customerRepository){
        return args->{
            customerRepository.saveAll(List.of(
                    Customer.builder().name("badre1").email("bbb2@gmail.com").build(),
                    Customer.builder().name("badre2").email("bbb3@gmail.com").build(),
                    Customer.builder().name("badre3").email("bb3b2@gmail.com").build()

            ));
            customerRepository.findAll().forEach(System.out::println);


    };

    }
}
