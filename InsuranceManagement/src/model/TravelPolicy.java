package model;

public class TravelPolicy extends Policy
{
    public final int travelDays;
    public TravelPolicy(String policyNumber, PolicyStatus status, int travelDays) {
        super(policyNumber,status);
        this.travelDays=travelDays;
    }

    @Override
    public double calculatePremium() {
        return travelDays*0.200;
    }
}
