package com.bank.loan;

public class Main {

    record LoanOffer(double interestRate, String product) {}

    public static void main(String[] args) {

        var applicants = new Applicant[] {

                new Applicant(101, "Arun", 25, 50000, 12000, 780, "Salaried", 1),
                new Applicant(102, "Bala", 30, 60000, 15000, 720, "Salaried", 0),
                new Applicant(103, "Charan", 45, 40000, 10000, 680, "Self-employed", 2),
                new Applicant(104, "Divya", 19, 50000, 10000, 800, "Salaried", 0),
                new Applicant(105, "Ezhil", 35, 20000, 10000, 750, "Salaried", 1),
                new Applicant(106, "Farhan", 40, 70000, 15000, 760, "Contract", 0),
                new Applicant(107, "Gokul", 28, 80000, 20000, 810, "Salaried", 1),
                new Applicant(108, "Hari", -5, 50000, 10000, 700, "Salaried", 0),
                new Applicant(109, "Indhu", 32, 50000, 10000, 900, "Salaried", 0),
                new Applicant(110, "Jeeva", 50, 45000, 10000, 740, "Self-employed", 1)
        };

        int approvedCount = 0;
        int dailyLimit = 3;

        System.out.println("LOAN ELIGIBILITY REPORT");

        System.out.printf("%-5s %-10s %-12s %-12s %-15s %-15s%n",
                "ID", "Name", "Credit Score", "Interest", "Product", "Decision");

        System.out.println(" ");

        for (var a : applicants) {

            // Invalid record validation
            if (a.age() < 0 || a.income() <= 0 ||
                    a.emi() < 0 || a.creditScore() < 0 ||
                    a.creditScore() > 900 || a.existingLoans() < 0) {

                System.out.println(a.id() + " - Invalid applicant");
                continue;
            }

            // Rule 1: Age eligibility
            boolean ageEligible = a.age() >= 21 && a.age() <= 60;

            // Rule 2: Income to EMI ratio
            boolean incomeEligible =
                    a.emi() > 0 && a.income() / a.emi() >= 3;

            // Rule 3: Credit score
            boolean creditEligible = a.creditScore() >= 650;

            // Rule 4: Employment type
            boolean employmentEligible =
                    a.employment().equals("Salaried") ||
                            a.employment().equals("Self-employed");

            // Rule 5: Existing loan limit
            boolean loanEligible = a.existingLoans() <= 2;

            // Enhanced switch expression with pattern matching
            Object score = a.creditScore();

            var offer = switch (score) {

                case Integer s when s >= 750 ->
                        new LoanOffer(8.5, "Premium Loan");

                case Integer s when s >= 700 ->
                        new LoanOffer(10.0, "Standard Loan");

                case Integer s when s >= 650 ->
                        new LoanOffer(12.0, "Basic Loan");

                case Integer s ->
                        new LoanOffer(0.0, "Not Eligible");

                default ->
                        new LoanOffer(0.0, "Invalid Score");
            };

            // Rule 6: Final decision using nested if
            String decision;

            if (ageEligible) {

                if (incomeEligible && creditEligible) {

                    if (employmentEligible && loanEligible) {
                        decision = "APPROVED";
                        approvedCount++;
                    } else {
                        decision = "REJECTED";
                    }

                } else {
                    decision = "REJECTED";
                }

            } else {
                decision = "REJECTED";
            }

            // Print decision table
            System.out.printf("%-5d %-10s %-12d %-12.2f %-15s %-15s%n",
                    a.id(), a.name(), a.creditScore(),
                    offer.interestRate(), offer.product(), decision);

            // Stop after daily approval limit
            if (approvedCount >= dailyLimit) {
                System.out.println("\nDaily approval limit reached!");
                break;
            }
        }

        System.out.println("\nTotal Approved Loans: " + approvedCount);
    }
}