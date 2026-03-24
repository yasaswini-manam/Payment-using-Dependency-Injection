
package com.codespace.payments;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class PaymentsApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(PaymentsApplication.class, args);

        PaymentManager pm = context.getBean(PaymentManager.class);

        pm.processPayment(500);
    }
}