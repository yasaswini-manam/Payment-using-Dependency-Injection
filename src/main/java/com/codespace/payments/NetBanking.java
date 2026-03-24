package com.codespace.payments;

import org.springframework.stereotype.Service;

@Service("netbankingPayment")
public class NetBanking implements PaymentService {

    @Override
    public void pay(double amount) {
        System.out.println("Payment done using NetBanking: " + amount);
    }
}