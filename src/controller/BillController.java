package controller;

import db.BillDAO;
import db.AppointmentDAO;
import model.Bill;
import model.Appointment;
import java.sql.SQLException;
import java.util.List;

public class BillController {

    private final BillDAO billDAO;
    private final AppointmentDAO appointmentDAO;
    private final AppointmentController appointmentController;

    public BillController() {
        this.billDAO = new BillDAO();
        this.appointmentDAO = new AppointmentDAO();
        this.appointmentController = new AppointmentController();
    }

    public Bill generateBill(int appointmentId, int generatedBy) throws Exception {
        try {
            Appointment appt = appointmentDAO.getAppointmentById(appointmentId);

            if (appt == null) {
                throw new Exception("Appointment not found.");
            }
            if (!appt.getStatus().equals("CONFIRMED")) {
                throw new Exception("Bill can only be generated for confirmed appointments.");
            }
            if (billDAO.billExists(appointmentId)) {
                return billDAO.getBillByAppointmentId(appointmentId);
            }

            double total = appointmentController.calculateTotal(appt.getTreatmentId());

            Bill bill = new Bill(appointmentId, total, generatedBy);
            boolean success = billDAO.addBill(bill);

            if (!success) {
                throw new Exception("Failed to generate bill.");
            }

            return billDAO.getBillByAppointmentId(appointmentId);

        } catch (SQLException e) {
            throw new Exception("Database error while generating bill: " + e.getMessage(), e);
        }
    }

    public Bill getBillForAppointment(int appointmentId) throws Exception {
        try {
            return billDAO.getBillByAppointmentId(appointmentId);
        } catch (SQLException e) {
            throw new Exception("Failed to retrieve bill: " + e.getMessage(), e);
        }
    }
    public List<Bill> getAllBills() throws Exception {
        try {
            return billDAO.getAllBills();
        } catch (SQLException e) {
            throw new Exception("Failed to load invoices: " + e.getMessage(), e);
        }
    }

    public Bill getBillById(int billId) throws Exception {
        try {
            Bill bill = billDAO.getBillById(billId);
            if (bill == null) {
                throw new Exception("No invoice found with Bill ID " + billId);
            }
            return bill;
        } catch (SQLException e) {
            throw new Exception("Failed to search invoice: " + e.getMessage(), e);
        }
    }
    
    public boolean deleteBill(int billId) throws Exception {
        try {
            return billDAO.deleteBill(billId);
        } catch (SQLException e) {
            throw new Exception("Failed to delete invoice: " + e.getMessage(), e);
        }
    }
    
}
