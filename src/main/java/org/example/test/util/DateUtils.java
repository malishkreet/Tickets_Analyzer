package org.example.test.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoField;
import java.util.Locale;

public final class DateUtils {
    private DateUtils() {}

    private static final DateTimeFormatter FLEX =
            new DateTimeFormatterBuilder()
                    .parseCaseInsensitive()
                    .appendPattern("dd.MM.")
                    .appendValueReduced(ChronoField.YEAR, 2, 4, 2000)
                    .appendLiteral(' ')
                    .appendValue(ChronoField.HOUR_OF_DAY, 1, 2, java.time.format.SignStyle.NOT_NEGATIVE)
                    .appendLiteral(':')
                    .appendValue(ChronoField.MINUTE_OF_HOUR, 2)
                    .toFormatter(Locale.ROOT)
                    .withResolverStyle(ResolverStyle.SMART);

    public static LocalDateTime parseDateTime(String date, String time) {
        return LocalDateTime.parse(date.trim() + " " + time.trim(), FLEX);
    }
}
