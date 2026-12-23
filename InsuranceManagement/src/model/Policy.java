package model;

import util.Guard;
import java.util.Objects;

public abstract class Policy implements Reportable {

    private final String policyNumber;
    private PolicyStatus status;

    protected Policy(String policyNumber, PolicyStatus status) {
        this.policyNumber = Guard.validationPolicyNumber(policyNumber);
        this.status = Objects.requireNonNull(status);
    }

    public PolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyStatus status) {
        this.status = Objects.requireNonNull(status);
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public abstract double calculatePremium();

    @Override
    public void printReport() {
        System.out.println(
                policyNumber + " | " +
                        getClass().getSimpleName() + " | " +
                        status + " | Premium: " +
                        calculatePremium()
        );
    }
}