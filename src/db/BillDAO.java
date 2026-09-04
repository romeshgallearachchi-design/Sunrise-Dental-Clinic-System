package db;

import model.Bill;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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
                     "b.total_amount, b.bill_date, b.generated_by, u.full_name AS generated_by_name " +
                     "FROM bills b " +
                     "JOIN appointments a ON b.appointment_id = a.appointment_id " +
                     "JOIN dentists d ON a.dentist_id = d.dentist_id " +
                     "JOIN treatments t ON a.treatment_id = t.treatment_id " +
                     "JOIN users u ON b.generated_by = u.user_id " +
                     "WHERE b.appointment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, appointmentId);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapResultSetToBill(rs) : null;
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
    
public List<Bill> getAllBills() throws SQLException {
        List<Bill> list = new ArrayList<>();
        String sql = "SELECT b.bill_id, a.appointment_id, a.patient_name, a.patient_address, " +
                     "a.contact_number, d.full_name AS dentist_name, d.specialization, " +
                     "t.treatment_name, t.consultation_fee, t.treatment_fee, " +
                     "b.total_amount, b.bill_date, b.generated_by, u.full_name AS generated_by_name " +
                     "FROM bills b " +
                     "JOIN appointments a ON b.appointment_id = a.appointment_id " +
                     "JOIN dentists d ON a.dentist_id = d.dentist_id " +
                     "JOIN treatments t ON a.treatment_id = t.treatment_id " +
                     "JOIN users u ON b.generated_by = u.user_id " +
                     "ORDER BY b.bill_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(mapResultSetToBill(rs));
            }
        }
        return list;
    }

public List<Bill> getAllBillById() throws SQLException {
        List<Bill> list = new ArrayList<>();
        String sql = "SELECT b.bill_id, a.appointment_id, a.patient_name, a.patient_address, " +
                     "a.contact_number, d.full_name AS dentist_name, d.specialization, " +
                     "t.treatment_name, t.consultation_fee, t.treatment_fee, " +
                     "b.total_amount, b.bill_date, b.generated_by, u.full_name AS generated_by_name " +
                     "FROM bills b " +
                     "JOIN appointments a ON b.appointment_id = a.appointment_id " +
                     "JOIN dentists d ON a.dentist_id = d.dentist_id " +
                     "JOIN treatments t ON a.treatment_id = t.treatment_id " +
                     "JOIN users u ON b.generated_by = u.user_id " +
                     "ORDER BY b.bill_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(mapResultSetToBill(rs));
            }
        }
        return list;
    }
    public Bill getBillById(int billId) throws SQLException {
        String sql = "SELECT b.bill_id, a.appointment_id, a.patient_name, a.patient_address, " +
                     "a.contact_number, d.full_name AS dentist_name, d.specialization, " +
                     "t.treatment_name, t.consultation_fee, t.treatment_fee, " +
                     "b.total_amount, b.bill_date, b.generated_by, u.full_name AS generated_by_name " +
                     "FROM bills b " +
                     "JOIN appointments a ON b.appointment_id = a.appointment_id " +
                     "JOIN dentists d ON a.dentist_id = d.dentist_id " +
                     "JOIN treatments t ON a.treatment_id = t.treatment_id " +
                     "JOIN users u ON b.generated_by = u.user_id " +
                     "WHERE b.bill_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, billId);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapResultSetToBill(rs) : null;
            }
        }
    }

    private Bill mapResultSetToBill(ResultSet rs) throws SQLException {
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
        bill.setGeneratedByName(rs.getString("generated_by_name"));
        if (rs.getTimestamp("bill_date") != null) {
            bill.setBillDate(rs.getTimestamp("bill_date").toLocalDateTime());
        }
        return bill;
    }

    public boolean deleteBill(int billId) throws SQLException {
        String sql = "DELETE FROM bills WHERE bill_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, billId);
            return stmt.executeUpdate() > 0;
        }
    }
    
}
