package app;

import model.*;

public class Main {

    public static void main(String[] args) {


        Patient p1 = new Patient(1, "Anita", 25);
        Patient p2 = new Patient(2, "Rahul", 35);
        Patient p3 = new Patient(3, "Priya", 28);
        Patient p4 = new Patient(4, "Arun", 42);
        Patient p5 = new Patient(5, "Divya", 30);
        Patient p6 = new Patient(6, "Karthik", 50);


        Doctor d1 = new Doctor(101, "Dr. Kumar", "Cardiology");

        Doctor d2 = new Doctor(102, "Dr. Ravi", "Orthopedics");

        Doctor d3 = new Doctor(103, "Dr. Meena", "General");


        Visit[] visits = {

                new OutPatientVisit("V101", p1, d1, 500),
                new InPatientVisit("V102", p2, d2, 3, 2000),
                new EmergencyVisit("V103", p3, d3, 1000),
                new OutPatientVisit("V104", p4, d2, 700),
               new InPatientVisit("V105", p5, d1, 5, 2500),
                new EmergencyVisit("V106", p6, d3, 2000)
        };

        System.out.println("HOSPITAL BILL SUMMARY");

        double totalBill = 0;


        for (Visit visit : visits) {

            visit.printInvoice();

            totalBill += visit.calculateBill();
        }

        System.out.printf(
                "%nTotal Hospital Bill: Rs. %.2f%n",
                totalBill);

        // Method overloading demonstration
        System.out.println("\nDiscount");

        System.out.printf(
                "Original Bill: Rs. %.2f%n",
                visits[0].calculateBill());

        System.out.printf(
                "After 10%% Discount: Rs. %.2f%n",
                visits[0].calculateBill(10));


        String[] departments = {
                "Cardiology",
                "Orthopedics",
                "General"
        };

        String[] months = {
                "January", "February", "March"
        };


        int[] visitMonths = {0, 0, 1, 1, 2, 2};

        double[][] monthlyTotals =
                new double[departments.length][months.length];


        for (int i = 0; i < visits.length; i++) {

            String department =
                    visits[i].getDoctor().getDepartment();

            for (int j = 0; j < departments.length; j++) {

                if (departments[j].equals(department)) {

                    monthlyTotals[j][visitMonths[i]] +=
                            visits[i].calculateBill();

                    break;
                }
            }
        }

        System.out.println("\n DEPARTMENT-WISE MONTHLY TOTALS");

        double grandTotal = 0;

        for (int i = 0; i < monthlyTotals.length; i++) {

            double departmentTotal = 0;

            System.out.println("\n" + departments[i]);

            for (int j = 0; j < monthlyTotals[i].length; j++) {

                System.out.printf(
                        "%s : Rs. %.2f%n",
                        months[j],
                        monthlyTotals[i][j]);

                departmentTotal += monthlyTotals[i][j];
            }

            System.out.printf(
                    "Department Total: Rs. %.2f%n",
                    departmentTotal);

            grandTotal += departmentTotal;
        }

        System.out.printf(
                "%nGrand Total: Rs. %.2f%n",
                grandTotal);
    }
}