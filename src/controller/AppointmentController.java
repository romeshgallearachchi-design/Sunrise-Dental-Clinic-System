package controller;

import db.AppointmentDAO;
import db.TreatmentDAO;
import model.Appointment;
import model.Treatment;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class AppointmentController {

    private final AppointmentDAO appointmentDAO;
    private final TreatmentDAO treatmentDAO;

    public AppointmentController() {
        this.appointmentDAO = new AppointmentDAO();
        this.treatmentDAO = new TreatmentDAO();
    }

    public Appointment createAppointment(String patientName, String patientAddress, String contactNumber,
                                          int dentistId, int treatmentId, LocalDate date,
                                          java.time.LocalTime time, int registeredBy) throws Exception {
        try {
            if (patientName == null || patientName.trim().isEmpty()) {
                throw new Exception("Patient name is required.");
            }
            if (contactNumber == null || contactNumber.trim().isEmpty()) {
                throw new Exception("Contact number is required.");
            }
            if (date.isBefore(LocalDate.now())) {
                throw new Exception("Appointment date cannot be in the past.");
            }

            Appointment appt = new Appointment(patientName, patientAddress, contactNumber,
                    dentistId, treatmentId, date, time, registeredBy);

            boolean success = appointmentDAO.addAppointment(appt);

            if (!success) {
                throw new Exception("Failed to save appointment. Please try again.");
            }
            return appt;

        } catch (SQLException e) {
            throw new Exception("Database error while creating appointment: " + e.getMessage(), e);
        }
    }

    public boolean changeStatus(int appointmentId, String currentStatus, String newStatus) throws Exception {
        try {
            if (currentStatus.equals("CANCELLED")) {
                throw new Exception("Cannot change status of a cancelled appointment.");
            }
            if (currentStatus.equals("NO-SHOW") && newStatus.equals("CONFIRMED")) {
                throw new Exception("Cannot confirm an appointment marked as No-show.");
            }
            return appointmentDAO.updateStatus(appointmentId, newStatus);

        } catch (SQLException e) {
            throw new Exception("Failed to update appointment status: " + e.getMessage(), e);
        }
    }

    public boolean updateAppointment(Appointment appt) throws Exception {
        try {
            return appointmentDAO.updateAppointment(appt);
        } catch (SQLException e) {
            throw new Exception("Failed to update appointment: " + e.getMessage(), e);
        }
    }

public boolean deleteAppointment(int appointmentId) throws Exception {
        try {
            return appointmentDAO.deleteAppointment(appointmentId);
        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("foreign key")) {
                throw new Exception("Cannot delete this appointment because an invoice already exists for it. " +
                        "Delete the invoice first, then try again.", e);
            }
            throw new Exception("Failed to delete appointment: " + e.getMessage(), e);
        }
    }

    public List<Appointment> getAllAppointments() throws Exception {
        try {
            return appointmentDAO.getAllAppointments();
        } catch (SQLException e) {
            throw new Exception("Failed to load appointments: " + e.getMessage(), e);
        }
    }

    public Appointment getAppointmentById(int appointmentId) throws Exception {
        try {
            return appointmentDAO.getAppointmentById(appointmentId);
        } catch (SQLException e) {
            throw new Exception("Failed to load appointment: " + e.getMessage(), e);
        }
    }

    public double calculateTotal(int treatmentId) throws Exception {
        try {
            Treatment t = treatmentDAO.getTreatmentById(treatmentId);
            if (t == null) {
                throw new Exception("Treatment not found.");
            }
            return t.getTotalFee();
        } catch (SQLException e) {
            throw new Exception("Failed to calculate total: " + e.getMessage(), e);
        }
    }

}