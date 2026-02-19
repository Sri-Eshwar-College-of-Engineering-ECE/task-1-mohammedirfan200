package service;

import java.util.List;
import model.Patient;
import repository.PatientRepository;

public class PatientService {

    private PatientRepository repository;

    // Constructor
    public PatientService() {
        repository = new PatientRepository();
    }

    // Register Patient
    public void registerPatient(int id, String name, int age, String gender) {
        Patient patient = new Patient(id, name, age, gender);
        repository.addPatient(patient);
    }

    // View All Patients
    public List<Patient> getAllPatients() {
        return repository.getAllPatients();
    }
}
