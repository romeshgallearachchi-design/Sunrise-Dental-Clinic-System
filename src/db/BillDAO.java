package db;

import model.Bill;
import java.sql.*;

public class BillDAO {

    public boolean addBill(Bill bill) throws SQLException {
        String sql = "INSERT INTO bills (appointment_id, total_amount, generated_by) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, bill.getAppointmentId());
            stmt.setDouble(2, bill.getTotalAmount());
            stmt.setInt(3, bill.getGeneratedBy());

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                try (ResultSet keys = stmt.getGeneratedKeys()) {
                    if (keys.next()) {
                        bill.setBillId(keys.getInt(1));
                    }
                }
            }
            return rows > 0;
        }
    }

    public Bill getBillByAppointmentId(int appointmentId) throws SQLException {
        String sql = "SELECT b.bill_id, a.appointment_id, a.patient_name, a.patient_address, " +
                     "a.contact_number, d.full_name AS dentist_name, d.specialization, " +
                     "t.treatment_name, t.consultation_fee, t.treatment_fee, " +
                     "b.total_amount, b.bill_date, b.generated_by " +
                     "FROM bills b " +
                     "JOIN appointments a ON b.appointment_id = a.appointment_id " +
                     "JOIN dentists d ON a.dentist_id = d.dentist_id " +
                     "JOIN treatments t ON a.treatment_id = t.treatment_id " +
                     "WHERE b.appointment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, appointmentId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Bill bill = new Bill();
                    bill.setBillId(rs.getInt("bill_id"));
                    bill.setAppointmentId(rs.getInt("appointment_id"));
                    bill.setPatientName(rs.getString("patient_name"));
                    bill.setPatientAddress(rs.getString("patient_address"));
                    bill.setContactNumber(rs.getString("contact_number"));
                    bill.setDentistName(rs.getString("dentist_name"));
                    bill.setSpecialization(rs.getString("specialization"));
                    bill.setTreatmentName(rs.getString("treatment_name"));
                    bill.setConsultationFee(rs.getDouble("consultation_fee"));
                    bill.setTreatmentFee(rs.getDouble("treatment_fee"));
                    bill.setTotalAmount(rs.getDouble("total_amount"));
                    bill.setGeneratedBy(rs.getInt("generated_by"));
                    if (rs.getTimestamp("bill_date") != null) {
                        bill.setBillDate(rs.getTimestamp("bill_date").toLocalDateTime());
                    }
                    return bill;
                }
                return null;
            }
        }
    }

    public boolean billExists(int appointmentId) throws SQLException {
        String sql = "SELECT bill_id FROM bills WHERE appointment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, appointmentId);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }
}