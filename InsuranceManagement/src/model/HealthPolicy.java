package model;

public class HealthPolicy  extends Policy
{
    public final int insuredValue;
    public HealthPolicy(String policyNumber, PolicyStatus status, int insuredValue) {
        super(policyNumber,status);
        this.insuredValue=insuredValue;
    }

    @Override
    public double calculatePremium() {
        return insuredValue*0.03;
    }
}
