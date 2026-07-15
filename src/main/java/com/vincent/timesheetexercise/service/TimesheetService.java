package com.vincent.timesheetexercise.service;

import com.vincent.timesheetexercise.model.DailySummary;
import com.vincent.timesheetexercise.model.Punch;
import com.vincent.timesheetexercise.model.PunchType;
import com.vincent.timesheetexercise.model.Shift;
import com.vincent.timesheetexercise.util.TimeUtils;

import java.time.Duration;
import java.time.LocalDate;
import java.util.*;

public class TimesheetService {

    private final List<String> anomalies = new ArrayList<>();

    public List<Shift> pairPunches(List<Punch> punches) {

        List<Shift> shifts = new ArrayList<>();

        Punch currentIn = null;

        for (Punch punch : punches) {

            if (punch.getType() == PunchType.IN) {

                currentIn = punch;

            } else {

                if (currentIn != null) {

                    shifts.add(new Shift(
                            TimeUtils.roundToNearestQuarterHour(currentIn.getLocalTime()),
                            TimeUtils.roundToNearestQuarterHour(punch.getLocalTime())
                    ));

                    currentIn = null;

                } else {

                    anomalies.add("Orphan OUT: " + punch);

                }

            }

        }

        if (currentIn != null) {
            anomalies.add("Missing clock-out: " + currentIn);
        }

        return shifts;
    }

    public Map<LocalDate, DailySummary> generateDailySummary(List<Shift> shifts) {

        Map<LocalDate, DailySummary> summaries = new LinkedHashMap<>();

        for (Shift shift : shifts) {

            LocalDate date = shift.getWorkDate();

            DailySummary summary = summaries.computeIfAbsent(date, DailySummary::new);

            double worked = calculateWorkedHours(shift);

            summary.setWorkedHours(summary.getWorkedHours() + worked);
            summary.setRegularHours(Math.min(8, summary.getWorkedHours()));
            summary.setOvertimeHours(Math.max(0, summary.getWorkedHours() - 8));
        }

        return summaries;
    }

    private double calculateWorkedHours(Shift shift) {

        Duration duration = Duration.between(
                shift.getClockIn(),
                shift.getClockOut()
        );

        double hours = duration.toMinutes() / 60.0;

        if (hours > 6) {
            hours -= 0.5;
        }

        return hours;
    }

    public void printReport(Map<LocalDate, DailySummary> summaries) {

        double totalRegular = 0;
        double totalOT = 0;
        double totalWorked = 0;

        System.out.println("\n========= DAILY SUMMARY =========");

        for (DailySummary summary : summaries.values()) {

            System.out.println("--------------------------------");

            System.out.println(summary.getDate());

            System.out.printf("Worked Hours : %.2f%n", summary.getWorkedHours());
            System.out.printf("Regular Hours: %.2f%n", summary.getRegularHours());
            System.out.printf("Overtime     : %.2f%n", summary.getOvertimeHours());

            totalWorked += summary.getWorkedHours();
            totalRegular += summary.getRegularHours();
            totalOT += summary.getOvertimeHours();
        }

        System.out.println("\n========= WEEKLY SUMMARY =========");

        System.out.printf("Regular Hours : %.2f%n", totalRegular);
        System.out.printf("Daily OT      : %.2f%n", totalOT);
        System.out.printf("Worked Hours  : %.2f%n", totalWorked);

        System.out.println("\n========= ANOMALIES =========");

        if (anomalies.isEmpty()) {
            System.out.println("None");
        } else {
            anomalies.forEach(System.out::println);
        }

    }

}