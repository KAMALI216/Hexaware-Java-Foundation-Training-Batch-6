package model;

import util.Guard;
import java.util.Objects;

public abstract class Visit {

    private final String visitId;
    private final VisitType visitType;
    private final Patient patient;
    private final Doctor doctor;

    protected Visit(String visitId, VisitType visitType,
                    Patient patient, Doctor doctor) {

        this.visitId =
                Guard.requireText(visitId, "Visit ID");

        this.visitType =
                Objects.requireNonNull(visitType);

        this.patient =
                Objects.requireNonNull(patient);

        this.doctor =
                Objects.requireNonNull(doctor);
    }

    public String getVisitId() {
        return visitId;
    }

    public VisitType getVisitType() {
        return visitType;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }


    public abstract double calculateBill();


    public double calculateBill(double discountPercentage) {

        double discount =
                Guard.requirePercentage(discountPercentage);

        double bill = calculateBill();

        return bill - (bill * discount / 100);
    }


    public void printInvoice() {

        System.out.printf(
                "%s | %-10s | %-10s | %-12s | %-12s | Rs. %.2f%n",
                visitId,visitType,patient.getName(),doctor.getName(),doctor.getDepartment(), calculateBill()
        );
    }
}