package com.vincent.timesheetexercise;

import com.vincent.timesheetexercise.model.DailySummary;
import com.vincent.timesheetexercise.model.Punch;
import com.vincent.timesheetexercise.model.Shift;
import com.vincent.timesheetexercise.service.TimesheetService;
import com.vincent.timesheetexercise.util.CsvReader;
import com.vincent.timesheetexercise.util.TimeUtils;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@SpringBootApplication
public class TimesheetExerciseApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(TimesheetExerciseApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        CsvReader csvReader = new CsvReader();

        List<Punch> punches = csvReader.readPunches("punches.csv");

        TimesheetService service = new TimesheetService();

        List<Shift> shifts = service.pairPunches(punches);

        Map<LocalDate, DailySummary> summaries =
                service.generateDailySummary(shifts);

        service.printReport(summaries);

    }
}