package org.paymentforcurrency.service;

import org.paymentforcurrency.model.Currency;
import org.paymentforcurrency.model.PaymentResult;

import java.util.Random;

public class CashierUsd  implements Cashier{

    private final Random random = new Random();

    @Override
    public PaymentResult pay() {
        int amount = random.nextInt(1000) + 1;
        return new PaymentResult(amount, Currency.USD);
    }
}