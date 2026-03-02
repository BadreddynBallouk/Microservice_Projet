package org.sid.order_service.repo;

import org.sid.order_service.entities.ProductItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface  ProductItemRepository extends JpaRepository<ProductItems,Long > {
}
