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
}