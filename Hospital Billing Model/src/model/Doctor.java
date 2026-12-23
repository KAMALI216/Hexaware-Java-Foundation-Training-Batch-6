package model;

import util.Guard;

public class Doctor {

    private final int doctorId;
    private final String name;
    private final String department;

    public Doctor(int doctorId, String name,
                  String department) {

        this.doctorId =
                Guard.requirePositive(doctorId, "Doctor ID");

        this.name =
                Guard.requireText(name, "Doctor name");

        this.department =
                Guard.requireText(department, "Department");
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }
}