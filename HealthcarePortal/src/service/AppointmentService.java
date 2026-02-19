package service;

import java.util.List;
import model.Appointment;
import repository.AppointmentRepository;

public class AppointmentService {

    private AppointmentRepository repository;

    // Constructor
    public AppointmentService() {
        repository = new AppointmentRepository();
    }

    // Book Appointment
    public void bookAppointment(int appointmentId, int patientId, String date) {
        Appointment appointment = new Appointment(appointmentId, patientId, date);
        repository.addAppointment(appointment);
    }

    // Get All Appointments
    public List<Appointment> getAllAppointments() {
        return repository.getAllAppointments();
    }
}
