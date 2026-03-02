package org.sid.inventory_service.entities;

import org.springframework.context.annotation.Profile;
import org.springframework.data.rest.core.config.Projection;

@Projection(name="fullProducts",types=Product.class)
public interface productProjection {
    public Long getId();
    public String getName();
    public double getPrice();
    public int getQuantity();
}
