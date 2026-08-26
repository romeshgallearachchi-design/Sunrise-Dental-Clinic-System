package model;

import java.time.LocalDateTime;

public class Dentist {

    private int dentistId;
    private String fullName;
    private String specialization;
    private String contactNumber;
    private String status;
    private LocalDateTime createdDate;

    public Dentist() {
    }

    public Dentist(String fullName, String specialization, String contactNumber) {
        this.fullName = fullName;
        this.specialization = specialization;
        this.contactNumber = contactNumber;
        this.status = "AVAILABLE";
    }

    public Dentist(int dentistId, String fullName, String specialization,
                    String contactNumber, String status, LocalDateTime createdDate) {
        this.dentistId = dentistId;
        this.fullName = fullName;
        this.specialization = specialization;
        this.contactNumber = contactNumber;
        this.status = status;
        this.createdDate = createdDate;
    }

    public int getDentistId() {
        return dentistId;
    }

    public void setDentistId(int dentistId) {
        this.dentistId = dentistId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    @Override
    public String toString() {
        return "Dr. " + fullName + " - " + specialization;
    }
}