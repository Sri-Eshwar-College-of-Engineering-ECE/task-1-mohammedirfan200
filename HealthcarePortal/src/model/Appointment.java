package model;

public class Appointment {

    private int appointmentId;
    private int patientId;
    private String date;

    public Appointment(int appointmentId, int patientId, String date) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.date = date;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Appointment ID: " + appointmentId +
               ", Patient ID: " + patientId +
               ", Date: " + date;
    }
}
