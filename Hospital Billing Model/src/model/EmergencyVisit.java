package model;

import util.Guard;

public class EmergencyVisit extends Visit {

    private final double baseFee;

    private static final double SURCHARGE_RATE = 0.20;

    public EmergencyVisit(String visitId,
                          Patient patient,
                          Doctor doctor,
                          double baseFee) {

        super(visitId, VisitType.EMERGENCY,
                patient, doctor);

        this.baseFee =
                Guard.requireNonNegative(
                        baseFee, "Base fee");
    }

    public double getBaseFee() {
        return baseFee;
    }

    @Override
    public double calculateBill() {

        return baseFee + (baseFee * SURCHARGE_RATE);
    }
}