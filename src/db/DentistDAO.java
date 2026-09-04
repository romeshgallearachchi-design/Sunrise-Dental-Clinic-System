package db;

import model.Dentist;
import model.DentistAvailability;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DentistDAO {

    public boolean addDentist(Dentist dentist) throws SQLException {
        String sql = "INSERT INTO dentists (full_name, specialization, contact_number, status) " +
                     "VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, dentist.getFullName());
            stmt.setString(2, dentist.getSpecialization());
            stmt.setString(3, dentist.getContactNumber());
            stmt.setString(4, dentist.getStatus());

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                try (ResultSet keys = stmt.getGeneratedKeys()) {
                    if (keys.next()) {
                        dentist.setDentistId(keys.getInt(1));
                    }
                }
            }
            return rows > 0;
        }
    }

    public boolean updateDentist(Dentist dentist) throws SQLException {
        String sql = "UPDATE dentists SET full_name = ?, specialization = ?, contact_number = ?, status = ? " +
                     "WHERE dentist_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, dentist.getFullName());
            stmt.setString(2, dentist.getSpecialization());
            stmt.setString(3, dentist.getContactNumber());
            stmt.setString(4, dentist.getStatus());
            stmt.setInt(5, dentist.getDentistId());

            return stmt.executeUpdate() > 0;
        }
    }

    public boolean updateStatus(int dentistId, String status) throws SQLException {
        String sql = "UPDATE dentists SET status = ? WHERE dentist_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setInt(2, dentistId);

            return stmt.executeUpdate() > 0;
        }
    }

    public List<Dentist> getAllDentists() throws SQLException {
        List<Dentist> list = new ArrayList<>();
        String sql = "SELECT * FROM dentists ORDER BY full_name";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(mapResultSetToDentist(rs));
            }
        }
        return list;
    }

    public List<Dentist> searchDentists(String keyword) throws SQLException {
        List<Dentist> list = new ArrayList<>();
        String sql = "SELECT * FROM dentists WHERE full_name LIKE ? OR specialization LIKE ? ORDER BY full_name";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String likeKeyword = "%" + keyword + "%";
            stmt.setString(1, likeKeyword);
            stmt.setString(2, likeKeyword);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToDentist(rs));
                }
            }
        }
        return list;
    }

    public Dentist getDentistById(int dentistId) throws SQLException {
        String sql = "SELECT * FROM dentists WHERE dentist_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, dentistId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToDentist(rs);
                }
                return null;
            }
        }
    }

    public boolean addAvailability(DentistAvailability availability) throws SQLException {
        String sql = "INSERT INTO dentist_availability (dentist_id, day_of_week, start_time, end_time) " +
                     "VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, availability.getDentistId());
            stmt.setString(2, availability.getDayOfWeek());
            stmt.setTime(3, Time.valueOf(availability.getStartTime()));
            stmt.setTime(4, Time.valueOf(availability.getEndTime()));

            return stmt.executeUpdate() > 0;
        }
    }

    public List<DentistAvailability> getAvailabilityByDentist(int dentistId) throws SQLException {
        List<DentistAvailability> list = new ArrayList<>();
        String sql = "SELECT * FROM dentist_availability WHERE dentist_id = ? ORDER BY " +
                     "FIELD(day_of_week, 'Monday','Tuesday','Wednesday','Thursday','Friday','Saturday','Sunday')";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, dentistId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    DentistAvailability a = new DentistAvailability();
                    a.setAvailabilityId(rs.getInt("availability_id"));
                    a.setDentistId(rs.getInt("dentist_id"));
                    a.setDayOfWeek(rs.getString("day_of_week"));
                    a.setStartTime(rs.getTime("start_time").toLocalTime());
                    a.setEndTime(rs.getTime("end_time").toLocalTime());
                    list.add(a);
                }
            }
        }
        return list;
    }

    private Dentist mapResultSetToDentist(ResultSet rs) throws SQLException {
        Dentist d = new Dentist();
        d.setDentistId(rs.getInt("dentist_id"));
        d.setFullName(rs.getString("full_name"));
        d.setSpecialization(rs.getString("specialization"));
        d.setContactNumber(rs.getString("contact_number"));
        d.setStatus(rs.getString("status"));
        if (rs.getTimestamp("created_date") != null) {
            d.setCreatedDate(rs.getTimestamp("created_date").toLocalDateTime());
        }
        return d;
    }
    
    public boolean deleteDentist(int dentistId) throws SQLException {
        String sql = "DELETE FROM dentists WHERE dentist_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, dentistId);
            return stmt.executeUpdate() > 0;
        }
    }
    
    public boolean deleteAvailabilityByDentist(int dentistId) throws SQLException {
        String sql = "DELETE FROM dentist_availability WHERE dentist_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, dentistId);
            stmt.executeUpdate();
            return true;
        }
    }
    
}