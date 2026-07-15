package com.vincent.timesheetexercise.util;

import com.vincent.timesheetexercise.model.Punch;
import com.vincent.timesheetexercise.model.PunchType;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {

    public List<Punch> readPunches(String fileName) throws IOException {

        List<Punch> punches = new ArrayList<>();

        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName);

        if (inputStream == null) {
            throw new IllegalArgumentException("File not found: " + fileName);
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {

            String line;

            // Skip header
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] values = line.split(",");

                Punch punch = new Punch(
                        values[0],
                        LocalDateTime.parse(values[1]),
                        PunchType.valueOf(values[2])
                );

                punches.add(punch);
            }
        }

        return punches;
    }
}