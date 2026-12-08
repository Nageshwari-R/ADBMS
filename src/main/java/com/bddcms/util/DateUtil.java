package com.bddcms.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class DateUtil {

    public static final DateTimeFormatter FORMAT = DateTimeFormatter.ISO_LOCAL_DATE;

    private DateUtil() {
    }

    public static LocalDate parse(String value) {
        return LocalDate.parse(value, FORMAT);
    }
}
