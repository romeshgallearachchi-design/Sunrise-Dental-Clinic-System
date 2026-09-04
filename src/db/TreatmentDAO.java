package db;

import model.Treatment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TreatmentDAO {

    public List<Treatment> getAllTreatments() throws SQLException {
        List<Treatment> list = new ArrayList<>();
        String sql = "SELECT * FROM treatments ORDER BY treatment_name";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Treatment t = new Treatment();
                t.setTreatmentId(rs.getInt("treatment_id"));
                t.setTreatmentName(rs.getString("treatment_name"));
                t.setConsultationFee(rs.getDouble("consultation_fee"));
                t.setTreatmentFee(rs.getDouble("treatment_fee"));
                list.add(t);
            }
        }
        return list;
    }

    public Treatment getTreatmentById(int treatmentId) throws SQLException {
        String sql = "SELECT * FROM treatments WHERE treatment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, treatmentId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Treatment t = new Treatment();
                    t.setTreatmentId(rs.getInt("treatment_id"));
                    t.setTreatmentName(rs.getString("treatment_name"));
                    t.setConsultationFee(rs.getDouble("consultation_fee"));
                    t.setTreatmentFee(rs.getDouble("treatment_fee"));
                    return t;
                }
                return null;
            }
        }
    }
    
    public boolean addTreatment(Treatment t) throws SQLException {
        String sql = "INSERT INTO treatments (treatment_name, consultation_fee, treatment_fee) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, t.getTreatmentName());
            stmt.setDouble(2, t.getConsultationFee());
            stmt.setDouble(3, t.getTreatmentFee());

            return stmt.executeUpdate() > 0;
        }
    }

    public boolean updateTreatment(Treatment t) throws SQLException {
        String sql = "UPDATE treatments SET treatment_name = ?, consultation_fee = ?, treatment_fee = ? WHERE treatment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, t.getTreatmentName());
            stmt.setDouble(2, t.getConsultationFee());
            stmt.setDouble(3, t.getTreatmentFee());
            stmt.setInt(4, t.getTreatmentId());

            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deleteTreatment(int treatmentId) throws SQLException {
        String sql = "DELETE FROM treatments WHERE treatment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, treatmentId);
            return stmt.executeUpdate() > 0;
        }
    }
}