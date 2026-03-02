package org.sid.order_service;

import org.sid.order_service.entities.Order;
import org.sid.order_service.entities.ProductItems;
import org.sid.order_service.enums.OrderStatus;
import org.sid.order_service.model.Customer;
import org.sid.order_service.model.Product;
import org.sid.order_service.repo.OrderRepository;
import org.sid.order_service.repo.ProductItemRepository;
import org.sid.order_service.services.CustomerClientService;
import org.sid.order_service.services.InventoryClientService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class OrderServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderServiceApplication.class, args);
	}
    @Bean
    CommandLineRunner start(OrderRepository orderRepository,
                            ProductItemRepository productItemRepository,
                            CustomerClientService customerClientService,
                            InventoryClientService inventoryClientService){
        return args->{
            List<Customer> customers=customerClientService.allContomers().getContent().stream().toList();
            List<Product> products= inventoryClientService.allproducts().getContent().stream().toList();
            Long customerId= 1L;
            Random random=new Random();
            Customer customer=customerClientService.contomerbyId(customerId);
            for (int i=0;i<20;i++){
                Order order=Order.builder()
                        .customerId(customers.get(random.nextInt(customers.size())).getId())
                        .status(Math.random()>0.5? OrderStatus.PENDING:OrderStatus.CREATED)
                        .createAt(new Date())
                        .build();
                Order saveOrder=orderRepository.save(order);
                for(int j=0;j<products.size();j++){
                    if(Math.random()>0.70){
                        ProductItems productItems=ProductItems.builder()
                                .order(saveOrder)
                                .productId(products.get(j).getId())
                                .price(products.get(j).getPrice())
                                .quantity(products.get(j).getQuantity())
                                .discount(Math.random())
                                .build();
                        productItemRepository.save(productItems);

                    }
                }


            }



        };

    }


}
