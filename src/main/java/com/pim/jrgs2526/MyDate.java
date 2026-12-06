package com.pim.jrgs2526;

import java.time.LocalDate;

public class MyDate {

    public static final String ERR_INVALID_YEAR = "Year value not valid";
    public static final String ERR_INVALID_MONTH = "Month value not valid";
    public static final String ERR_INVALID_DAY = "Day value not valid";
    public static final String ERR_INVALID_DATE = "Invalid date";

    public enum Months {
        JANUARY(1),
        FEBRUARY(2),
        MARCH(3),
        APRIL(4),
        MAY(5),
        JUNE(6),
        JULY(7),
        AUGUST(8),
        SEPTEMBER(9),
        OCTOBER(10),
        NOVEMBER(11),
        DECEMBER(12);

        public final int monthNumber;

        private Months(int monthNumber) {
            this.monthNumber = monthNumber;
        }

        public static Months toMonth( int monthNumber ) {
            for (Months m : values())
                if (m.monthNumber == monthNumber)
                    return m;
            return null;
        }
    }

    private int day;
    private Months month;
    private int year;

    /**
     * Crea una fecha con el día actual del sistema.
     */
    public MyDate() {
        LocalDate today = LocalDate.now();
        this.day = today.getDayOfMonth();
        this.month = Months.toMonth(today.getMonthValue());
        this.year = today.getYear();
    }

    /**
     * Crea una fecha comprobando que es válida.
     * @throws IllegalArgumentException si el mes es nulo, el día está fuera de 1..31
     *         o el día no existe en ese mes/año (por ejemplo 29 de febrero en año no bisiesto).
     */
    public MyDate(int day, Months month, int year) {
        if (month == null)
            throw new IllegalArgumentException(ERR_INVALID_MONTH);
        if (day < 1 || day > 31)
            throw new IllegalArgumentException(ERR_INVALID_DAY);
        if (day > daysInMonth(month, year))
            throw new IllegalArgumentException(ERR_INVALID_DATE);
        this.day = day;
        this.month = month;
        this.year = year;
    }

    /**
     * Año bisiesto (calendario gregoriano): divisible entre 4,
     * salvo los divisibles entre 100 que no lo sean entre 400.
     */
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    /**
     * Número de días que tiene un mes en un año concreto.
     */
    public static int daysInMonth(Months month, int year) {
        switch (month) {
            case FEBRUARY:
                return isLeapYear(year) ? 29 : 28;
            case APRIL:
            case JUNE:
            case SEPTEMBER:
            case NOVEMBER:
                return 30;
            default:
                return 31;
        }
    }

    public int getDay() {
        return day;
    }

    public Months getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    /**
     * Cambia el día. Lanza ERR_INVALID_DAY si el día no existe en el mes/año actuales.
     */
    public void setDay(int day) {
        if (day < 1 || day > daysInMonth(this.month, this.year))
            throw new IllegalArgumentException(ERR_INVALID_DAY);
        this.day = day;
    }

    /**
     * Cambia el mes. Lanza ERR_INVALID_MONTH si es nulo o si el día actual
     * no existe en el nuevo mes (por ejemplo 31 de marzo -> abril).
     */
    public void setMonth(Months month) {
        if (month == null || this.day > daysInMonth(month, this.year))
            throw new IllegalArgumentException(ERR_INVALID_MONTH);
        this.month = month;
    }

    /**
     * Cambia el año. Lanza ERR_INVALID_YEAR si la fecha deja de ser válida
     * (por ejemplo 29 de febrero -> año no bisiesto).
     */
    public void setYear(int year) {
        if (this.day > daysInMonth(this.month, year))
            throw new IllegalArgumentException(ERR_INVALID_YEAR);
        this.year = year;
    }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%d", day, month.monthNumber, year);
    }
}
