package db;

import model.Appointment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {

    public boolean addAppointment(Appointment appt) throws SQLException {
        String sql = "INSERT INTO appointments (patient_name, patient_address, contact_number, " +
                     "dentist_id, treatment_id, appointment_date, appointment_time, status, registered_by) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, appt.getPatientName());
            stmt.setString(2, appt.getPatientAddress());
            stmt.setString(3, appt.getContactNumber());
            stmt.setInt(4, appt.getDentistId());
            stmt.setInt(5, appt.getTreatmentId());
            stmt.setDate(6, Date.valueOf(appt.getAppointmentDate()));
            stmt.setTime(7, Time.valueOf(appt.getAppointmentTime()));
            stmt.setString(8, appt.getStatus());
            stmt.setInt(9, appt.getRegisteredBy());

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                try (ResultSet keys = stmt.getGeneratedKeys()) {
                    if (keys.next()) {
                        appt.setAppointmentId(keys.getInt(1));
                    }
                }
            }
            return rows > 0;
        }
    }

    public boolean updateStatus(int appointmentId, String status) throws SQLException {
        String sql = "UPDATE appointments SET status = ? WHERE appointment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setInt(2, appointmentId);

            return stmt.executeUpdate() > 0;
        }
    }

    public boolean updateAppointment(Appointment appt) throws SQLException {
        String sql = "UPDATE appointments SET patient_name = ?, patient_address = ?, contact_number = ?, " +
                     "dentist_id = ?, treatment_id = ?, appointment_date = ?, appointment_time = ? " +
                     "WHERE appointment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, appt.getPatientName());
            stmt.setString(2, appt.getPatientAddress());
            stmt.setString(3, appt.getContactNumber());
            stmt.setInt(4, appt.getDentistId());
            stmt.setInt(5, appt.getTreatmentId());
            stmt.setDate(6, Date.valueOf(appt.getAppointmentDate()));
            stmt.setTime(7, Time.valueOf(appt.getAppointmentTime()));
            stmt.setInt(8, appt.getAppointmentId());

            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deleteAppointment(int appointmentId) throws SQLException {
        String sql = "DELETE FROM appointments WHERE appointment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, appointmentId);
            return stmt.executeUpdate() > 0;
        }
    }

public List<Appointment> getAllAppointments() throws SQLException {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT a.*, d.full_name AS dentist_name, t.treatment_name, u.full_name AS registered_by_name " +
                     "FROM appointments a " +
                     "JOIN dentists d ON a.dentist_id = d.dentist_id " +
                     "JOIN treatments t ON a.treatment_id = t.treatment_id " +
                     "JOIN users u ON a.registered_by = u.user_id " +
                     "ORDER BY a.appointment_date DESC, a.appointment_time DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(mapResultSetToAppointment(rs));
            }
        }
        return list;
    }

public Appointment getAppointmentById(int appointmentId) throws SQLException {
        String sql = "SELECT a.*, d.full_name AS dentist_name, t.treatment_name, u.full_name AS registered_by_name " +
                     "FROM appointments a " +
                     "JOIN dentists d ON a.dentist_id = d.dentist_id " +
                     "JOIN treatments t ON a.treatment_id = t.treatment_id " +
                     "JOIN users u ON a.registered_by = u.user_id " +
                     "WHERE a.appointment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, appointmentId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToAppointment(rs);
                }
                return null;
            }
        }
    }

    private Appointment mapResultSetToAppointment(ResultSet rs) throws SQLException {
        Appointment a = new Appointment();
        a.setAppointmentId(rs.getInt("appointment_id"));
        a.setPatientName(rs.getString("patient_name"));
        a.setPatientAddress(rs.getString("patient_address"));
        a.setContactNumber(rs.getString("contact_number"));
        a.setDentistId(rs.getInt("dentist_id"));
        a.setTreatmentId(rs.getInt("treatment_id"));
        a.setAppointmentDate(rs.getDate("appointment_date").toLocalDate());
        a.setAppointmentTime(rs.getTime("appointment_time").toLocalTime());
        a.setStatus(rs.getString("status"));
        a.setRegisteredBy(rs.getInt("registered_by"));
        a.setDentistName(rs.getString("dentist_name"));
        a.setTreatmentName(rs.getString("treatment_name"));
        a.setRegisteredByName(rs.getString("registered_by_name"));
        if (rs.getTimestamp("created_date") != null) {
            a.setCreatedDate(rs.getTimestamp("created_date").toLocalDateTime());
        }
        return a;
    }
}