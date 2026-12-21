
package utilitybilling;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.println("     UTILITY BILLING SYSTEM");


        // Get consumer details
        System.out.print("Enter Consumer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Consumer Category (Domestic/Commercial/Industrial): ");
        String category = sc.nextLine();

        System.out.print("Enter Electricity Units Consumed: ");
        int units = sc.nextInt();

        System.out.print("Is payment late? (true/false): ");
        boolean latePayment = sc.nextBoolean();

        System.out.print("Is payment online? (true/false): ");
        boolean onlinePayment = sc.nextBoolean();

        // Calculate slab bill
        double slabBill = BillingCalculator.calculateSlabBill(units);

        // Calculate fixed charge
        double fixedCharge =
                BillingCalculator.getFixedCharge(category);

        double totalBill = slabBill + fixedCharge;

        // Apply surcharge and rebate
        double finalBill =
                BillingCalculator.calculateFinalBill(
                        totalBill, latePayment, onlinePayment);

        // Display bill details
        System.out.println("\n========== BILL DETAILS ==========");
        System.out.println("Consumer Name: " + name);
        System.out.println("Category: " + category);
        System.out.println("Units Consumed: " + units);
        System.out.println("Slab Amount: Rs." + slabBill);
        System.out.println("Fixed Charge: Rs." + fixedCharge);
        System.out.println("Bill Before Adjustments: Rs." + totalBill);
        System.out.println("Final Bill: Rs." + finalBill);

        // Task 4: Generate 12-month statement using for loop
        System.out.println("\n 12 MONTH STATEMENT ");

        for (int month = 1; month <= 12; month++) {

            System.out.println("Month " + month
                    + " - Consumption: " + units
                    + " units, Bill: Rs." + finalBill);
        }

        // Task 4: Read meter readings until user enters 0
        System.out.println("\nMETER READING");

        int reading;

        do {
            System.out.print(
                    "Enter meter reading (0 to stop): ");

            reading = sc.nextInt();

            if (reading != 0) {
                System.out.println(
                        "Meter reading recorded: " + reading);
            }

        } while (reading != 0);

        System.out.println("Meter reading process completed.");

        // Task 5: Primitive casting examples
        System.out.println("\nPRIMITIVE CASTING");

        // Integer division
        int a = 10;
        int b = 3;

        System.out.println("Integer Division: " + (a / b));

        // Correct handling using double
        double result = (double) a / b;

        System.out.println("Correct Division: " + result);

        // Integer overflow
        int maxValue = Integer.MAX_VALUE;

        System.out.println("Before Overflow: " + maxValue);
        System.out.println("After Overflow: " + (maxValue + 1));

        // Correct handling using long
        long correctValue = (long) maxValue + 1;

        System.out.println("Correct Overflow Handling: "
                + correctValue);

        // Double to int conversion
        double amount = 125.75;

        int convertedAmount = (int) amount;

        System.out.println("Original Double: " + amount);
        System.out.println("Converted Integer: "
                + convertedAmount);

        sc.close();
    }
}
