package com.example.paymentservice2025.payment_gateway;

import com.stripe.exception.StripeException;

public interface PaymentGatewayInterface {

    String createPaymentLink(long orderId, long amount) throws Exception;
}
