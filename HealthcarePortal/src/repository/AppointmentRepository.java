package repository;

import java.util.ArrayList;
import java.util.List;
import model.Appointment;

public class AppointmentRepository {

    private List<Appointment> appointments;

    public AppointmentRepository() {
        appointments = new ArrayList<>();
    }

    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    public List<Appointment> getAllAppointments() {
        return appointments;
    }
}
