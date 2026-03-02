package org.sid.order_service.services;

import org.sid.order_service.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="customer-service")
public interface CustomerClientService {

    @GetMapping("/customers/{id}?projection=fullCustomer")
    public Customer contomerbyId(@PathVariable Long id );

    @GetMapping("/customers?projection=fullCustomer")
    public PagedModel<Customer> allContomers();
}


