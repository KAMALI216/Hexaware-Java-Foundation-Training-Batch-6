package model;

import util.Guard;

public class Patient {

    private final int patientId;
    private final String name;
    private final int age;

    public Patient(int patientId, String name, int age) {

        this.patientId =
                Guard.requirePositive(patientId, "Patient ID");

        this.name =
                Guard.requireText(name, "Patient name");

        this.age =
                Guard.requirePositive(age, "Age");
    }

    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}