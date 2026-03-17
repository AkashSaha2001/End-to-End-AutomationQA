package com.EndToEnd.automationQA.util;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateTimeUtil {

    public static String getCurrentDate(String format) {
        return new SimpleDateFormat(format).format(new Date());
    }

    public static String getFutureDate(int daysAhead, String format) {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, daysAhead);
        return new SimpleDateFormat(format).format(cal.getTime());
    }

    public static String getPastDate(int daysBehind, String format) {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, -daysBehind);
        return new SimpleDateFormat(format).format(cal.getTime());
    }

    public static String getTimestamp() {
        return new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
    }
}
// Usage: DateTimeUtil.getFutureDate(7, "MM/dd/yyyy") → "03/23/2026"
