package controller;

import db.TreatmentDAO;
import model.Treatment;
import java.sql.SQLException;
import java.util.List;

public class TreatmentController {

    private final TreatmentDAO treatmentDAO;

    public TreatmentController() {
        this.treatmentDAO = new TreatmentDAO();
    }

    public List<Treatment> getAllTreatments() throws Exception {
        try {
            return treatmentDAO.getAllTreatments();
        } catch (SQLException e) {
            throw new Exception("Failed to load treatments: " + e.getMessage(), e);
        }
    }
    
    public boolean addTreatment(String name, double consultationFee, double treatmentFee) throws Exception {
        try {
            if (name == null || name.trim().isEmpty()) {
                throw new Exception("Treatment name is required.");
            }
            Treatment t = new Treatment(name, consultationFee, treatmentFee);
            return treatmentDAO.addTreatment(t);
        } catch (SQLException e) {
            throw new Exception("Failed to add treatment: " + e.getMessage(), e);
        }
    }

    public boolean updateTreatment(Treatment t) throws Exception {
        try {
            return treatmentDAO.updateTreatment(t);
        } catch (SQLException e) {
            throw new Exception("Failed to update treatment: " + e.getMessage(), e);
        }
    }

    public boolean deleteTreatment(int treatmentId) throws Exception {
        try {
            return treatmentDAO.deleteTreatment(treatmentId);
        } catch (SQLException e) {
            throw new Exception("Cannot delete this treatment - it is used in existing appointments.", e);
        }
    }
    
    public List<Treatment> searchTreatments(String keyword) throws Exception {
        try {
            List<Treatment> all = treatmentDAO.getAllTreatments();
            List<Treatment> filtered = new java.util.ArrayList<>();
            for (Treatment t : all) {
                if (t.getTreatmentName().toLowerCase().contains(keyword.toLowerCase())) {
                    filtered.add(t);
                }
            }
            return filtered;
        } catch (SQLException e) {
            throw new Exception("Search failed: " + e.getMessage(), e);
        }
    }
    
}