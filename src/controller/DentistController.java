package controller;

import db.DentistDAO;
import model.Dentist;
import model.DentistAvailability;
import java.sql.SQLException;
import java.util.List;

public class DentistController {

    private final DentistDAO dentistDAO;

    public DentistController() {
        this.dentistDAO = new DentistDAO();
    }

public Dentist addDentist(String fullName, String specialization, String contactNumber) throws Exception {
        try {
            if (fullName == null || fullName.trim().isEmpty()) {
                throw new Exception("Dentist name cannot be empty.");
            }
            Dentist dentist = new Dentist(fullName, specialization, contactNumber);
            dentistDAO.addDentist(dentist);
            return dentist;

        } catch (SQLException e) {
            throw new Exception("Failed to add dentist: " + e.getMessage(), e);
        }
    }

    public boolean updateDentist(Dentist dentist) throws Exception {
        try {
            return dentistDAO.updateDentist(dentist);
        } catch (SQLException e) {
            throw new Exception("Failed to update dentist: " + e.getMessage(), e);
        }
    }

    public boolean updateDentistStatus(int dentistId, String status) throws Exception {
        try {
            return dentistDAO.updateStatus(dentistId, status);
        } catch (SQLException e) {
            throw new Exception("Failed to update dentist status: " + e.getMessage(), e);
        }
    }

    public List<Dentist> getAllDentists() throws Exception {
        try {
            return dentistDAO.getAllDentists();
        } catch (SQLException e) {
            throw new Exception("Failed to load dentists: " + e.getMessage(), e);
        }
    }

    public List<Dentist> getAvailableDentists() throws Exception {
        try {
            List<Dentist> all = dentistDAO.getAllDentists();
            all.removeIf(d -> !d.getStatus().equals("AVAILABLE"));
            return all;
        } catch (SQLException e) {
            throw new Exception("Failed to load available dentists: " + e.getMessage(), e);
        }
    }

    public List<Dentist> searchDentists(String keyword) throws Exception {
        try {
            return dentistDAO.searchDentists(keyword);
        } catch (SQLException e) {
            throw new Exception("Search failed: " + e.getMessage(), e);
        }
    }

    public boolean addAvailability(DentistAvailability availability) throws Exception {
        try {
            if (availability.getStartTime().isAfter(availability.getEndTime())) {
                throw new Exception("Start time cannot be after end time.");
            }
            return dentistDAO.addAvailability(availability);
        } catch (SQLException e) {
            throw new Exception("Failed to add availability: " + e.getMessage(), e);
        }
    }

    public List<DentistAvailability> getAvailabilityByDentist(int dentistId) throws Exception {
        try {
            return dentistDAO.getAvailabilityByDentist(dentistId);
        } catch (SQLException e) {
            throw new Exception("Failed to load availability: " + e.getMessage(), e);
        }
    }
    
    public String getFormattedAvailability(int dentistId) throws Exception {
        try {
            List<DentistAvailability> slots = dentistDAO.getAvailabilityByDentist(dentistId);

            if (slots.isEmpty()) {
                return "Not set";
            }

            StringBuilder sb = new StringBuilder();
            for (DentistAvailability slot : slots) {
                sb.append(slot.getDayOfWeek())
                  .append(" ")
                  .append(slot.getStartTime())
                  .append("-")
                  .append(slot.getEndTime())
                  .append("; ");
            }
            return sb.toString().trim();

        } catch (SQLException e) {
            throw new Exception("Failed to load availability: " + e.getMessage(), e);
        }
    }
    
    public boolean deleteDentist(int dentistId) throws Exception {
        try {
            return dentistDAO.deleteDentist(dentistId);
        } catch (SQLException e) {
            throw new Exception("Cannot delete this dentist - they have existing appointments. " +
                    "Consider setting status to Not Available instead.", e);
        }
    }
    
    public boolean replaceAvailability(int dentistId, List<DentistAvailability> newSlots) throws Exception {
        try {
            dentistDAO.deleteAvailabilityByDentist(dentistId);
            for (DentistAvailability slot : newSlots) {
                slot.setDentistId(dentistId);
                dentistDAO.addAvailability(slot);
            }
            return true;
        } catch (SQLException e) {
            throw new Exception("Failed to save availability: " + e.getMessage(), e);
        }
    }
    
}