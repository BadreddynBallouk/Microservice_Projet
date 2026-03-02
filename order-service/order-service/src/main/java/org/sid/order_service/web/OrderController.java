package org.sid.order_service.web;

import org.sid.order_service.entities.Order;
import org.sid.order_service.model.Customer;
import org.sid.order_service.model.Product;
import org.sid.order_service.repo.OrderRepository;
import org.sid.order_service.repo.ProductItemRepository;
import org.sid.order_service.services.CustomerClientService;
import org.sid.order_service.services.InventoryClientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    private OrderRepository orderRepository;
    private ProductItemRepository productItemRepository;
    private CustomerClientService customerClientService;
    private InventoryClientService inventoryClientService;

    public OrderController(OrderRepository orderRepository, ProductItemRepository productItemRepository, CustomerClientService customerClientService, InventoryClientService inventoryClientService) {
        this.orderRepository = orderRepository;
        this.productItemRepository = productItemRepository;
        this.customerClientService = customerClientService;
        this.inventoryClientService = inventoryClientService;
    }
    @GetMapping("/fullOrder/{id}")
    public Order order(@PathVariable Long id ){
        Order order = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));         Customer customer=customerClientService.contomerbyId(id);
         order.setCustomer(customer);
         order.getProductItems().forEach(pi->{
             Product product = inventoryClientService.productbyId(pi.getProductId());

             pi.setProduct(product);
         });
         return order;


    };

}
