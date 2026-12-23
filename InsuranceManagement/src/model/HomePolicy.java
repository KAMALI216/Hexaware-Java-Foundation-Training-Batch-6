package model;

public class  HomePolicy extends Policy
{
    public final int propertyValue;
    protected HomePolicy(String policyNumber,PolicyStatus status,int propertyValue) {
        super(policyNumber,status);
        this.propertyValue=propertyValue;
    }

    @Override
    public double calculatePremium() {
        return propertyValue*0.02;
    }
}
