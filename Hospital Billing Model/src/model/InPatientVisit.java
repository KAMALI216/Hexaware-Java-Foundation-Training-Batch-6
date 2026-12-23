package model;

import util.Guard;

public class InPatientVisit extends Visit {

    private final int days;
    private final double dailyCharge;

    public InPatientVisit(String visitId,
                          Patient patient,
                          Doctor doctor,
                          int days,
                          double dailyCharge) {

        super(visitId, VisitType.INPATIENT,
                patient, doctor);

        this.days =
                Guard.requirePositive(days, "Days");

        this.dailyCharge =
                Guard.requireNonNegative(
                        dailyCharge, "Daily charge");
    }

    public int getDays() {
        return days;
    }

    public double getDailyCharge() {
        return dailyCharge;
    }

    @Override
    public double calculateBill() {

        return days * dailyCharge;
    }
}