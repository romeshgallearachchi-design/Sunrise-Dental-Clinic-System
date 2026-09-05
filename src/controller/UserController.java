package controller;

import db.UserDAO;
import model.User;
import java.sql.SQLException;
import java.util.List;

public class UserController {

    private final UserDAO userDAO;

    public UserController() {
        this.userDAO = new UserDAO();
    }

    public User login(String username, String password) throws Exception {
        try {
            User user = userDAO.login(username, password);

            if (user == null) {
                throw new Exception("                 Invalid username or password.");
            }

            if (user.getStatus().equals("INACTIVE")) {
                throw new Exception("Your account is currently inactive. Please contact Sunrise Dental Clinic administration.");
            }

            return user;

        } catch (SQLException e) {
            throw new Exception("Unable to connect to the system. Please try again later.", e);
        }
    }

    public boolean addReceptionist(String username, String password, String fullName, String contactNumber) throws Exception {
        try {
            if (username == null || username.trim().isEmpty()) {
                throw new Exception("Username cannot be empty.");
            }
            if (password == null || password.length() < 4) {
                throw new Exception("Password must be at least 4 characters.");
            }

            User newUser = new User(username, password, fullName, "RECEPTIONIST", contactNumber);
            return userDAO.addUser(newUser);

        } catch (SQLException e) {
            throw new Exception("Failed to add receptionist: " + e.getMessage(), e);
        }
    }

    public boolean updateAccountStatus(int userId, String status) throws Exception {
        try {
            return userDAO.updateStatus(userId, status);
        } catch (SQLException e) {
            throw new Exception("Failed to update account status: " + e.getMessage(), e);
        }
    }

    public List<User> getAllReceptionists() throws Exception {
        try {
            return userDAO.getAllReceptionists();
        } catch (SQLException e) {
            throw new Exception("Failed to load receptionists: " + e.getMessage(), e);
        }
    }
    
    public List<User> getAllUsers() throws Exception {
        try {
            return userDAO.getAllUsers();
        } catch (SQLException e) {
            throw new Exception("Failed to load users: " + e.getMessage(), e);
        }
    }

    public List<User> searchReceptionists(String keyword) throws Exception {
        try {
            return userDAO.searchReceptionists(keyword);
        } catch (SQLException e) {
            throw new Exception("Search failed: " + e.getMessage(), e);
        }
    }

    public boolean updateUser(User user) throws Exception {
        try {
            return userDAO.updateUser(user);
        } catch (SQLException e) {
            throw new Exception("Failed to update user: " + e.getMessage(), e);
        }
    }

    public boolean deleteUser(int userId) throws Exception {
        try {
            return userDAO.deleteUser(userId);
        } catch (SQLException e) {
            throw new Exception("Cannot delete this account - it has existing records (appointments/bills). " +
                    "Consider deactivating the account instead.", e);
        }
    }
}