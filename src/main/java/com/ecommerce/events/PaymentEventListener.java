package com.ecommerce.events;

import com.ecommerce.repository.PaymentRepository;
import com.ecommerce.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentEventListener {

    private final PaymentService paymentService;

    @Async
    @EventListener
    public void handleOrderPlaced(OrderPlacedEvent event) {
        System.out.println("before consuming the event");
        paymentService.processPayment(event.getOrder());
        System.out.println("after consuming the event");
    }
}
