package com.vincent.timesheetexercise.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Duration;

public class Shift {

    private final LocalDateTime clockIn;
    private final LocalDateTime clockOut;

    public Shift(LocalDateTime clockIn, LocalDateTime clockOut) {
        this.clockIn = clockIn;
        this.clockOut = clockOut;
    }

    public LocalDateTime getClockIn() {
        return clockIn;
    }

    public LocalDateTime getClockOut() {
        return clockOut;
    }

    public LocalDate getWorkDate() {
        return clockIn.toLocalDate();
    }

    public double getWorkedHours() {

        Duration duration = Duration.between(clockIn, clockOut);

        double hours = duration.toMinutes() / 60.0;

        if (hours > 6) {
            hours -= 0.5;
        }

        return hours;
    }

    public double getRegularHours() {
        return Math.min(8, getWorkedHours());
    }

    public double getOvertimeHours() {
        return Math.max(0, getWorkedHours() - 8);
    }

    @Override
    public String toString() {
        return "Shift{" +
                "clockIn=" + clockIn +
                ", clockOut=" + clockOut +
                '}';
    }
}