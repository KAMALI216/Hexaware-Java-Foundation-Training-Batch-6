

import model.MotorPolicy;
import model.HealthPolicy;
import model.TravelPolicy;
import model.Policy;
import model.PolicyStatus;

public class Main {

    public static void main(String[] args) {

        Policy[] policies = {

                new MotorPolicy("POL-001", PolicyStatus.ACTIVE, 500000),

                new HealthPolicy("POL-002", PolicyStatus.ACTIVE, 200000),

                new TravelPolicy("POL-003", PolicyStatus.ACTIVE, 5),

                new MotorPolicy("POL-004", PolicyStatus.DRAFT, 300000),

                new HealthPolicy("POL-005", PolicyStatus.ACTIVE, 100000),

                new TravelPolicy("POL-006", PolicyStatus.LAPSED, 10),

                new MotorPolicy("POL-007", PolicyStatus.ACTIVE, 400000),

                new HealthPolicy("POL-008", PolicyStatus.CANCELLED, 300000)
        };

        for (Policy p : policies) {
            p.printReport();
        }
    }
}