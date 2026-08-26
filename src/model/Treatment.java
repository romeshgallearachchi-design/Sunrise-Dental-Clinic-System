package model;

public class Treatment {

    private int treatmentId;
    private String treatmentName;
    private double consultationFee;
    private double treatmentFee;

    public Treatment() {
    }

    public Treatment(String treatmentName, double consultationFee, double treatmentFee) {
        this.treatmentName = treatmentName;
        this.consultationFee = consultationFee;
        this.treatmentFee = treatmentFee;
    }

    public Treatment(int treatmentId, String treatmentName, double consultationFee, double treatmentFee) {
        this.treatmentId = treatmentId;
        this.treatmentName = treatmentName;
        this.consultationFee = consultationFee;
        this.treatmentFee = treatmentFee;
    }

    public int getTreatmentId() {
        return treatmentId;
    }

    public void setTreatmentId(int treatmentId) {
        this.treatmentId = treatmentId;
    }

    public String getTreatmentName() {
        return treatmentName;
    }

    public void setTreatmentName(String treatmentName) {
        this.treatmentName = treatmentName;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public double getTreatmentFee() {
        return treatmentFee;
    }

    public void setTreatmentFee(double treatmentFee) {
        this.treatmentFee = treatmentFee;
    }

    public double getTotalFee() {
        return consultationFee + treatmentFee;
    }

    @Override
    public String toString() {
        return treatmentName;
    }
}