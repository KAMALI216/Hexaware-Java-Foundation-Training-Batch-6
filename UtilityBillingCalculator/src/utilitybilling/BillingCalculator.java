
package utilitybilling;

public class BillingCalculator {

    // Calculate electricity bill based on consumption slabs
    public static double calculateSlabBill(int units) {

        double bill = 0;

        if (units <= 100) {
            bill = units * 1.50;
        }
        else if (units <= 200) {
            bill = (100 * 1.50)
                    + (units - 100) * 2.50;
        }
        else if (units <= 400) {
            bill = (100 * 1.50)
                    + (100 * 2.50)
                    + (units - 200) * 4.00;
        }
        else {
            bill = (100 * 1.50)
                    + (100 * 2.50)
                    + (200 * 4.00)
                    + (units - 400) * 6.00;
        }

        return bill;
    }

    // Determine fixed charge using switch expression
    public static double getFixedCharge(String category) {

        return switch (category.toLowerCase()) {
            case "domestic" -> 50;
            case "commercial" -> 150;
            case "industrial" -> 300;
            default -> throw new IllegalArgumentException(
                    "Invalid consumer category");
        };
    }

    // Calculate final bill with surcharge and rebate
    public static double calculateFinalBill(
            double bill,
            boolean latePayment,
            boolean onlinePayment) {

        double surcharge = 0;
        double rebate = 0;

        if (latePayment) {
            surcharge = bill * 0.05;
        }

        if (onlinePayment) {
            rebate = bill * 0.02;
        }

        // Multiplication is evaluated before addition/subtraction.
        // Parentheses make the intended calculation clear.
        double finalBill = bill + (surcharge) - (rebate);

        return finalBill;
    }
}
