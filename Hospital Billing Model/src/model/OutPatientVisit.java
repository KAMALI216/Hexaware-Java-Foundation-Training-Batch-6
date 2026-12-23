package model;

import util.Guard;

public class OutPatientVisit extends Visit {

    private final double consultationFee;

    public OutPatientVisit(String visitId,
                           Patient patient,
                           Doctor doctor,
                           double consultationFee) {

        super(visitId, VisitType.OUTPATIENT,
                patient, doctor);

        this.consultationFee =
                Guard.requireNonNegative(
                        consultationFee, "Consultation fee");
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Override
    public double calculateBill() {

        return consultationFee;
    }
}