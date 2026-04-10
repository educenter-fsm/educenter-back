package com.educenter.educenterback.utilities;

import com.mosofty.rh.enums.FixedFreeDays;
import com.mosofty.rh.model.CalculateFreeDays;
import com.mosofty.rh.model.Days;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CraUtilities {


    public static boolean isWeekend(final LocalDate ld) {
        DayOfWeek day = DayOfWeek.of(ld.get(ChronoField.DAY_OF_WEEK));
        return day == DayOfWeek.SUNDAY || day == DayOfWeek.SATURDAY;
    }

    public static int workedDays(final LocalDate startDate, final LocalDate endDate) {
        return listWorkedDays(startDate, endDate).size();

    }

    public static List<LocalDate> listWorkedDays(final LocalDate startDate, final LocalDate endDate) {
        int year = LocalDate.now().getYear();
        return startDate.datesUntil(endDate).filter(date -> !isWeekend(date))
                .filter(date -> !CalculateFreeDays.paques(year).plusDays(1).equals(date))
                .filter(date -> !CalculateFreeDays.ascensionDate(year).equals(date))
                .filter(date -> !CalculateFreeDays.pentecote(year).equals(date))

                .toList();
    }

    public static List<LocalDate> fixedDays() {

        List<LocalDate> fixedDate = Arrays.asList(FixedFreeDays.values()).stream().map(fixed -> {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            return LocalDate.parse(LocalDate.now().getYear() + "-" + fixed.toString(), formatter);
        }).toList();

        return fixedDate;
    }

    public static boolean isFixedDays(LocalDate localDate) {
        return fixedDays().contains(localDate);
    }

    public static List<LocalDate> dynamicDays() {
        int year = LocalDate.now().getYear();
        List<LocalDate> listDate = new ArrayList<LocalDate>();
        listDate.add(CalculateFreeDays.paques(year).plusDays(1));
        listDate.add(CalculateFreeDays.ascensionDate(year));
        listDate.add(CalculateFreeDays.pentecote(year));
        return listDate;
    }

    public static boolean isDynamicDays(LocalDate date) {
        return dynamicDays().contains(date);
    }


    public static List<Days> listDaysMonth(final LocalDate startDate, final LocalDate endDate) {
        return startDate.datesUntil(endDate)
                .map(date -> Days.builder().today(date).build())
                .map(days -> configDays(days))

                .toList();
    }


    public static Days configDays(Days days) {

        if (isWeekend(days.getToday())) {
            days.setWeekend(true);
        }
        if (isDynamicDays(days.getToday()) || isFixedDays(days.getToday())) {
            days.setFreeDay(true);
        }
        if (!days.isFreeDay() && !days.isWeekend()) {
            days.setWorkedDay(true);
        }
        return days;
    }

}
