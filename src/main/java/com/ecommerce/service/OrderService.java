package com.ecommerce.service;

import com.ecommerce.entity.*;
import com.ecommerce.events.OrderPlacedEvent;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.OrderRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final PaymentService paymentService;
    private final ApplicationEventPublisher eventPublisher;

    public OrderService(OrderRepository orderRepository,CartRepository cartRepository,PaymentService paymentService,ApplicationEventPublisher eventPublisher) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.paymentService = paymentService;
        this.eventPublisher = eventPublisher;
    }

    @Transactional//Checkout must be transactional to guarantee consistency.
    public Order placeOrder(Long cartId) {

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        if(cart.getCartItems().isEmpty()) {
            throw new RuntimeException("Cart has no items");
        }
        for(CartItem cartItem : cart.getCartItems()) {
            Product product = cartItem.getProduct();
            if(cartItem.getQuantity() > product.getStock()) {
                throw new RuntimeException("Cart has no items in stock"+product.getName());
            }
            product.setStock(product.getStock() - cartItem.getQuantity());
        }

        Order order = new Order();
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.CREATED);

        for(CartItem cartItem : cart.getCartItems()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            order.addItem(orderItem); // set both the entity sync will work
        }
        Order savedOrder = orderRepository.save(order);

        cart.getCartItems().clear();
        System.out.println("before raising event "+savedOrder.getId());
        eventPublisher.publishEvent(new OrderPlacedEvent(this,savedOrder));
        System.out.println("after raising event "+savedOrder.getId());
//      paymentService.processPayment(savedOrder); -> handled by listener
        return savedOrder;
    }

    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
    }


    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}


/*We don’t explicitly call delete on the database. When orphanRemoval = true is enabled, Hibernate automatically deletes child entities that are removed from the parent collection at transaction commit time.
        orphanRemoval = true is the ONLY thing that tells Hibernate
        “when a child is removed from a collection → DELETE it from DB”.
        Without it:
        Removing from collection ≠ deleting from DB
        cartItemRepository.deleteAll(cart.getItems());
        Clear in-memory list
        cart.getItems().clear();
*/