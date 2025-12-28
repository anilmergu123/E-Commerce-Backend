package com.ecommerce.events;

import com.ecommerce.entity.Order;
import org.springframework.context.ApplicationEvent;
import org.springframework.stereotype.Component;

public class OrderPlacedEvent extends ApplicationEvent {

    private final Order order;

    public OrderPlacedEvent(Object source,Order order) {
        super(source);
        this.order = order;
    }

    public Order getOrder() {
        return order;
    }
}
