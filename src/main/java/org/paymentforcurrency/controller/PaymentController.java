package org.paymentforcurrency.controller;

import org.paymentforcurrency.model.PaymentResult;
import org.paymentforcurrency.service.Cashier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    private final Cashier cashier;

    public PaymentController(Cashier cashier) {
        this.cashier = cashier;
    }

    @PostMapping("/pay")
    public PaymentResult pay() {
        return cashier.pay();
    }
}