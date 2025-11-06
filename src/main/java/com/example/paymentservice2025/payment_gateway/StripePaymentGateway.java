package com.example.paymentservice2025.payment_gateway;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentLink;
import com.stripe.param.PaymentLinkCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StripePaymentGateway implements PaymentGatewayInterface {

    @Value("${stripe.secret.key}")
    private String stripeSecretKey;


    @Override
    public String createPaymentLink(long orderId, long amount) throws StripeException {
        //we are going to call stripe to do our payment
        Stripe.apiKey = stripeSecretKey;
         //Product id will be received from order service
        //Given a product id, fetch its price from stripe
        PaymentLinkCreateParams params =
                PaymentLinkCreateParams.builder()
                        .addLineItem(
                                PaymentLinkCreateParams.LineItem.builder()
                                        .setPrice("price_1SPk6FPDxvRDHXpRZl7XwUdQ")
                                        .setQuantity(1L)
                                        .build()
                        )
                        .setAfterCompletion(PaymentLinkCreateParams.AfterCompletion.builder()
                                .setType(PaymentLinkCreateParams.AfterCompletion.Type.REDIRECT)
                                .setRedirect(
                                        PaymentLinkCreateParams.AfterCompletion.Redirect.builder()
                                                .setUrl("https://www.swiggy.com/")
                                                .build()

                                ).build()
                        )
                        .build();

        PaymentLink paymentLink = PaymentLink.create(params);
        return paymentLink.getUrl();
    }
}
