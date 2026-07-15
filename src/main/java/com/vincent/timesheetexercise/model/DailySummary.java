package com.vincent.timesheetexercise.model;

import java.time.LocalDate;

public class DailySummary {

    private final LocalDate date;

    private double workedHours;
    private double regularHours;
    private double overtimeHours;

    public DailySummary(LocalDate date) {
        this.date = date;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getWorkedHours() {
        return workedHours;
    }

    public void setWorkedHours(double workedHours) {
        this.workedHours = workedHours;
    }

    public double getRegularHours() {
        return regularHours;
    }

    public void setRegularHours(double regularHours) {
        this.regularHours = regularHours;
    }

    public double getOvertimeHours() {
        return overtimeHours;
    }

    public void setOvertimeHours(double overtimeHours) {
        this.overtimeHours = overtimeHours;
    }
}