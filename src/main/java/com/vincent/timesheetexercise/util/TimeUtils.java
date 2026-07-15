package com.vincent.timesheetexercise.util;

import java.time.LocalDateTime;

public class TimeUtils {

    private TimeUtils() {}

    public static LocalDateTime roundToNearestQuarterHour(LocalDateTime time) {

        int minute = time.getMinute();

        int remainder = minute % 15;

        if (remainder < 8) {
            return time
                    .minusMinutes(remainder)
                    .withSecond(0)
                    .withNano(0);
        }

        return time
                .plusMinutes(15 - remainder)
                .withSecond(0)
                .withNano(0);
    }

}