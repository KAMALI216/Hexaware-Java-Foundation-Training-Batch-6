package model;

public class MotorPolicy extends Policy
{
    public final int vehicleValue;
    public MotorPolicy(String policyNumber, PolicyStatus status, int vehicleValue) {
        super(policyNumber,status);
        this.vehicleValue=vehicleValue;
    }

    @Override
    public double calculatePremium() {
        return vehicleValue*0.02;
    }
}
