package com.payment.service;

import com.payment.model.Payment;
import com.payment.model.PaymentFailure;
import com.payment.model.PaymentMode;
import com.payment.exception.*;
import com.payment.util.AuditWriter;

import java.io.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class PaymentService {

    private final List<Payment> successfulPayments;
    private final List<PaymentFailure> failedPayments;

    public PaymentService() {
        successfulPayments = new ArrayList<>();
        failedPayments = new ArrayList<>();
    }

    public List<Payment> getSuccessfulPayments() {
        return successfulPayments;
    }

    public List<PaymentFailure> getFailedPayments() {
        return failedPayments;
    }

    // Task 1: Parse CSV record
    public Payment parsePayment(String line)
            throws ValidationException {

        String[] parts = line.split(",", -1);

        if (parts.length != 4) {
            throw new ValidationException(
                    "Invalid CSV record: " + line);
        }

        int id;
        BigDecimal amount;
        PaymentMode mode;

        // Convert payment ID
        try {
            id = Integer.parseInt(parts[0].trim());

        } catch (NumberFormatException e) {
            throw new ValidationException(
                    "Invalid payment ID: " + parts[0], e);
        }

        String name = parts[1].trim();

        // Convert amount
        try {
            amount = new BigDecimal(parts[2].trim());

        } catch (NumberFormatException e) {
            throw new InvalidAmountException(
                    "Invalid amount: " + parts[2], e);
        }

        // Convert payment mode
        try {
            mode = PaymentMode.valueOf(parts[3].trim());

        } catch (IllegalArgumentException e) {
            throw new ValidationException(
                    "Invalid payment mode: " + parts[3], e);
        }

        validateAmount(amount);

        return new Payment(id, name, amount, mode);
    }

    // Validate payment amount
    public void validateAmount(BigDecimal amount)
            throws InvalidAmountException {

        if (amount == null) {
            throw new InvalidAmountException(
                    "Amount cannot be null");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException(
                    "Amount must be greater than zero");
        }
    }

    // Task 2: Read and process CSV records
    public void loadPayments(String filePath, String auditPath)
            throws IOException {

        successfulPayments.clear();
        failedPayments.clear();

        try (
                BufferedReader reader = new BufferedReader(
                        new FileReader(filePath));

                AuditWriter audit = new AuditWriter(auditPath)
        ) {

            String line;

            // Skip header
            reader.readLine();

            int lineNumber = 1;

            while ((line = reader.readLine()) != null) {

                lineNumber++;

                try {

                    Payment payment = parsePayment(line);

                    successfulPayments.add(payment);

                } catch (ValidationException e) {

                    PaymentFailure failure = new PaymentFailure(
                            lineNumber,
                            line,
                            e.getClass().getSimpleName(),
                            e.getMessage()
                    );

                    failedPayments.add(failure);

                    audit.writeFailure(failure);
                }
            }
        }
    }

    // Task 5: Count failures per error type
    public Map<String, Long> countFailuresByErrorType() {

        return failedPayments.stream()
                .collect(Collectors.groupingBy(
                        PaymentFailure::getErrorType,
                        Collectors.counting()
                ));
    }

    // Task 5: Total amount per payment mode
    public Map<PaymentMode, BigDecimal> totalAmountByMode() {

        return successfulPayments.stream()
                .collect(Collectors.groupingBy(
                        Payment::getPaymentMode,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                Payment::getAmount,
                                BigDecimal::add
                        )
                ));
    }
}