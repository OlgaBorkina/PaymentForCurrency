package org.paymentforcurrency.config;

import org.paymentforcurrency.service.Cashier;
import org.paymentforcurrency.service.CashierEur;
import org.paymentforcurrency.service.CashierUsd;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CashierConfiguration {

    @Bean
    @ConditionalOnProperty(name = "cashier.currency", havingValue = "usd")
    public Cashier cashierUsd() {
        return new CashierUsd();
    }

    @Bean
    @ConditionalOnProperty(name = "cashier.currency", havingValue = "eur")
    public Cashier cashierEur() {
        return new CashierEur();
    }
}
