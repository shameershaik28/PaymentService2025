package com.example.paymentservice2025.payment_gateway;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class RazorpayPaymentGateway implements PaymentGatewayInterface {

    @Value("${razorpay.api.key}")
    private String apiKey;

    @Value("${razorpay.api.secret}")
    private String apiSecret;

    @Override
    public String createPaymentLink(long orderId, long amount) throws Exception {
        long amountInPaise = amount * 100L; // Razorpay expects paise

        RazorpayClient razorpayClient = new RazorpayClient(apiKey, apiSecret);

        JSONObject paymentLinkRequest = new JSONObject();
        paymentLinkRequest.put("amount", amountInPaise);
        paymentLinkRequest.put("currency", "INR");
        paymentLinkRequest.put("reference_id", "ORDER_" + orderId);
        paymentLinkRequest.put("description", "Payment for order #" + orderId);

        // Keep only notes
        JSONObject notes = new JSONObject();
        notes.put("order_id", orderId);
        paymentLinkRequest.put("notes", notes);

        // Redirect to Netflix 🎬
        paymentLinkRequest.put("callback_url", "https://www.netflix.com/");
        paymentLinkRequest.put("callback_method", "get");
        // must be lowercase

        PaymentLink paymentLink = razorpayClient.paymentLink.create(paymentLinkRequest);
        return paymentLink.get("short_url").toString();
    }
}
