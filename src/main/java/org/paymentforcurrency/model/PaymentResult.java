package org.paymentforcurrency.model;

public class PaymentResult {

    private int amount;
    private Currency currency;

    public PaymentResult(int amount, Currency currency) {
        this.amount = amount;
        this.currency = currency;
    }

    public int getAmount() {
        return amount;
    }

    public Currency getCurrency() {
        return currency;
    }
}
