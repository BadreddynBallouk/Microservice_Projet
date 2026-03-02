package org.sid.order_service.services;

import org.sid.order_service.model.Customer;
import org.sid.order_service.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="inventory-service")
public interface InventoryClientService {

    @GetMapping("/products/{id}?projection=fullProducts")
    public Product productbyId(@PathVariable Long id );

    @GetMapping("/products?projection=fullProducts")
    public PagedModel<Product> allproducts();
}


