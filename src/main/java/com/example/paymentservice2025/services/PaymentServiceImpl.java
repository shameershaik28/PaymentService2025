package com.example.paymentservice2025.services;

import com.example.paymentservice2025.payment_gateway.PaymentGatewayInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService{

    @Autowired
   private PaymentGatewayInterface pgi;

    @Override
    public String CreatePaymentLink(long orderId) throws Exception {
        //call  Get/orders/{orderId} and fetch order info
        long amount = 1000;
        return pgi.createPaymentLink(orderId, amount);
    }
}
