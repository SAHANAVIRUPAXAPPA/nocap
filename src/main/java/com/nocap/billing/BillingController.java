package com.nocap.billing;

import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/billing")
public class BillingController {

    @PostMapping("/checkout")
    public Map<String, String> checkout() throws Exception {

        SessionCreateParams params =
                SessionCreateParams.builder()
                        .setMode(SessionCreateParams.Mode.SUBSCRIPTION)
                        .setSuccessUrl("http://localhost:8080/billing/success")
                        .setCancelUrl("http://localhost:8080/billing/cancel")
                        .addLineItem(
                                SessionCreateParams.LineItem.builder()
                                        .setQuantity(1L)
                                        .setPrice("price_xxxxxxxxx") // Stripe PRICE ID
                                        .build()
                        )
                        .build();

        Session session = Session.create(params);

        return Map.of("url", session.getUrl());
    }
}
