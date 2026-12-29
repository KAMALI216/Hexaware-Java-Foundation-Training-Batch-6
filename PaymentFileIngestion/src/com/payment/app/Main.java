package com.payment.app;

import com.payment.service.PaymentService;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        PaymentService service = new PaymentService();

        try {

            service.loadPayments("payments.csv", "audit.txt");

            System.out.println("Successful payments:");
            System.out.println(service.getSuccessfulPayments());

            System.out.println("Failed payments:");
            System.out.println(service.getFailedPayments());

            System.out.println("Failure summary:");
            System.out.println(service.countFailuresByErrorType());

            System.out.println("Total amount by payment mode:");
            System.out.println(service.totalAmountByMode());

        } catch (IOException e) {

            System.out.println("File processing failed: "
                    + e.getMessage());
        }
    }
}