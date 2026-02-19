package model;

public class MedicalRecord {

    private int recordId;
    private int patientId;
    private String diagnosis;

    public MedicalRecord(int recordId, int patientId, String diagnosis) {
        this.recordId = recordId;
        this.patientId = patientId;
        this.diagnosis = diagnosis;
    }

    public int getRecordId() {
        return recordId;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    @Override
    public String toString() {
        return "Record ID: " + recordId +
               ", Patient ID: " + patientId +
               ", Diagnosis: " + diagnosis;
    }
}
