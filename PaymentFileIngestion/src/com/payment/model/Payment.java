package com.payment.model;

import java.math.BigDecimal;

public class Payment {

    private final int paymentId;
    private String customerName;
    private BigDecimal amount;
    private PaymentMode paymentMode;

    public Payment(int paymentId, String customerName,
                   BigDecimal amount, PaymentMode paymentMode) {

        this.paymentId = paymentId;
        this.customerName = customerName;
        this.amount = amount;
        this.paymentMode = paymentMode;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public PaymentMode getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(PaymentMode paymentMode) {
        this.paymentMode = paymentMode;
    }

    @Override
    public String toString() {
        return String.format("%d | %s | %.2f | %s",
                paymentId, customerName, amount, paymentMode);
    }
}