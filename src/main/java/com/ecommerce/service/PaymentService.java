package com.ecommerce.service;

import com.ecommerce.entity.Order;
import com.ecommerce.entity.Payment;
import com.ecommerce.entity.PaymentStatus;
import com.ecommerce.repository.PaymentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Async
    public void processPayment(Order order) {
        Payment payment = new Payment();
        payment.setPaymentDate(LocalDateTime.now());
        payment.setStatus(PaymentStatus.INITIATED);
        payment.setOrder(order);

        paymentRepository.save(payment);

        // implement payment logic later
        try{
            Thread.sleep(3000);
            payment.setStatus(PaymentStatus.SUCCESS);
        }
        catch(InterruptedException e) {
            payment.setStatus(PaymentStatus.FAILED);
        }
        paymentRepository.save(payment);
    }

    public Payment getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id).orElseThrow(() -> new RuntimeException("no payment id found"));
        return payment;
    }


}
