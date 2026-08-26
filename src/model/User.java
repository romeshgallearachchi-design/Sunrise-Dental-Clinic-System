
package model;

import java.time.LocalDateTime;

public class User {

    private int userId;
    private String username;
    private String password;
    private String fullName;
    private String role;
    private String contactNumber;
    private String status;
    private LocalDateTime createdDate;

    public User() {
    }

    public User(String username, String password, String fullName, String role, String contactNumber) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
        this.contactNumber = contactNumber;
        this.status = "ACTIVE";
    }

    public User(int userId, String username, String password, String fullName,
                String role, String contactNumber, String status, LocalDateTime createdDate) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
        this.contactNumber = contactNumber;
        this.status = status;
        this.createdDate = createdDate;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    @Override
    public String toString() {
        return fullName + " (" + role + ")";
    }
}