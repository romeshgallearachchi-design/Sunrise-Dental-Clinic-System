package model;

import java.time.LocalTime;

public class DentistAvailability {

    private int availabilityId;
    private int dentistId;
    private String dayOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;

    public DentistAvailability() {
    }

    public DentistAvailability(int dentistId, String dayOfWeek, LocalTime startTime, LocalTime endTime) {
        this.dentistId = dentistId;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public DentistAvailability(int availabilityId, int dentistId, String dayOfWeek,
                                LocalTime startTime, LocalTime endTime) {
        this.availabilityId = availabilityId;
        this.dentistId = dentistId;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getAvailabilityId() {
        return availabilityId;
    }

    public void setAvailabilityId(int availabilityId) {
        this.availabilityId = availabilityId;
    }

    public int getDentistId() {
        return dentistId;
    }

    public void setDentistId(int dentistId) {
        this.dentistId = dentistId;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    @Override
    public String toString() {
        return dayOfWeek + " " + startTime + " - " + endTime;
    }
}