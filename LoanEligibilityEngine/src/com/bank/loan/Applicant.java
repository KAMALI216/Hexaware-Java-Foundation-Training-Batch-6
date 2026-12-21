package com.bank.loan;

public record Applicant(
        int id,
        String name,
        int age,
        double income,
        double emi,
        int creditScore,
        String employment,
        int existingLoans
) {}