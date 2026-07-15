package com.vincent.timesheetexercise.model;

import java.time.LocalDateTime;

public class Punch {

    private final String employeeId;
    private final LocalDateTime localTime;
    private final PunchType type;

    public Punch(String employeeId, LocalDateTime localTime, PunchType type) {
        this.employeeId = employeeId;
        this.localTime = localTime;
        this.type = type;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public LocalDateTime getLocalTime() {
        return localTime;
    }

    public PunchType getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Punch{" +
                "employeeId='" + employeeId + '\'' +
                ", localTime=" + localTime +
                ", type=" + type +
                '}';
    }
}