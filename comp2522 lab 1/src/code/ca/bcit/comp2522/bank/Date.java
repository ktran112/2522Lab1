package ca.bcit.comp2522.bank;

/**
 * Represents dates from the Gregorian calendar, including the name of the weekday and date constraints.
 *
 * @author Umanga Bagai
 * @author Kiet Tran
 *
 * @version 1.0
 */
public class Date
{
    private static final int ZERO = 0;

    private static final int MIN_YEAR = 1800;
    private static final int EIGHTEENTH_CENTURY = 1800;
    private static final int NINETEENTH_CENTURY = 1900;
    private static final int TWENTIETH_CENTURY = 2000;
    private static final int CURRENT_YEAR = 2026;
    private static final int MIN_MONTH = 1;
    private static final int MAX_MONTH = 12;

    private static final int MIN_DAY = 1;
    private static final int MAX_DAYS_IN_MONTH = 31;
    private static final int STANDARD_DAYS_IN_MONTH = 30;
    private static final int MAX_DAY_FEB = 28;
    private static final int MAX_DAY_FEB_LEAP = 29;
    private static final int CENTURY = 100;

    private static final int MONTHS_IN_YEAR = 12;
    private static final int DAYS_IN_WEEK = 7;
    private static final int LEAP_YEAR_INTERVAL = 4;

    private static final int JANUARY = 1;
    private static final int FEBRUARY = 2;
    private static final int MARCH = 3;
    private static final int APRIL = 4;
    private static final int MAY = 5;
    private static final int JUNE = 6;
    private static final int JULY = 7;
    private static final int AUGUST = 8;
    private static final int SEPTEMBER = 9;
    private static final int OCTOBER = 10;
    private static final int NOVEMBER = 11;
    private static final int DECEMBER = 12;


    private static final String JANUARY_STRING = "January";
    private static final String FEBRUARY_STRING = "February";
    private static final String MARCH_STRING = "March";
    private static final String APRIL_STRING = "April";
    private static final String MAY_STRING = "May";
    private static final String JUNE_STRING = "June";
    private static final String JULY_STRING = "July";
    private static final String AUGUST_STRING = "August";
    private static final String SEPTEMBER_STRING = "September";
    private static final String OCTOBER_STRING = "October";
    private static final String NOVEMBER_STRING = "November";
    private static final String DECEMBER_STRING = "December";

    private static final String MONDAY_STRING = "Monday";
    private static final String TUESDAY_STRING = "Tuesday";
    private static final String WEDNESDAY_STRING = "Wednesday";
    private static final String THURSDAY_STRING = "Thursday";
    private static final String FRIDAY_STRING = "Friday";
    private static final String SATURDAY_STRING = "Saturday";
    private static final String SUNDAY_STRING = "Sunday";

    // These numbers are necessary for the getDayOfTheWeek() function.
    private static final int JAN_ALGORITHM_CODE = 1;
    private static final int FEB_ALGORITHM_CODE = 4;
    private static final int MAR_ALGORITHM_CODE = 4;
    private static final int APR_ALGORITHM_CODE = 0;
    private static final int MAY_ALGORITHM_CODE = 2;
    private static final int JUN_ALGORITHM_CODE = 5;
    private static final int JUL_ALGORITHM_CODE = 0;
    private static final int AUG_ALGORITHM_CODE = 3;
    private static final int SEP_ALGORITHM_CODE = 6;
    private static final int OCT_ALGORITHM_CODE = 1;
    private static final int NOV_ALGORITHM_CODE = 4;
    private static final int DEC_ALGORITHM_CODE = 6;
    private static final int MON_ALGORITHM_CODE = 2;
    private static final int TUE_ALGORITHM_CODE = 3;
    private static final int WED_ALGORITHM_CODE = 4;
    private static final int THU_ALGORITHM_CODE = 5;
    private static final int FRI_ALGORITHM_CODE = 6;
    private static final int SAT_ALGORITHM_CODE = 0;
    private static final int SUN_ALGORITHM_CODE = 1;
    private static final int EIGHTEENTH_CENTURY_ALGORITHM_CODE = 2;
    private static final int NINETEENTH_CENTURY_ALGORITHM_CODE = 0;
    private static final int TWENTIETH_CENTURY_ALGORITHM_CODE = 6;

    private static final int LEAP_YEAR_CENTURY_EXEMPTION = 100;
    private static final int LEAP_YEAR_FOUR_CENTURY_EXEMPTION = 400;

    private static final int YYMMDD_FORMATTER = 10;
    private static final int NO_REMAINDER = 0;

    private final int year;
    private final int month;
    private final int day;

    /**
     * This constructs a date, with a year, month, and day
     *
     * @param year the year
     * @param month the month
     * @param day the day
     */
    public Date(final int year,
                final int month,
                final int day)
    {
        validateYear(year);
        validateMonth(month);
        validateDay(day);

        this.year = year;
        this.month = month;
        this.day = day;
    }

    /*
     * Validator method for year.
     * Constraints
     * - Year cannot be lesser than minimum year
     * - Year cannot be greater than maximum year
     *
     * @param year to be validated
     */
    private static final void validateYear(final int year)
    {
        if (year < MIN_YEAR ||
            year > CURRENT_YEAR)

        {
            throw new IllegalArgumentException("Invalid year: " + year);
        }
    }

    /*
     * Validator method for month.
     * Constraints
     * - Month cannot be lesser than minimum month
     * - Month cannot be greater than maximum month
     *
     * @param month to be validated
     */
    private static final void validateMonth(final int month)
    {
        if (month < MIN_MONTH ||
            month > MAX_MONTH)

        {
            throw new IllegalArgumentException("Invalid month: " + month);
        }
    }

    /*
     * Validator method for day.
     * Constraints
     * - Day cannot be lesser than minimum day
     * - Day cannot be greater than maximum day
     * - If February, cannot be greater than February's max day
     *
     * @param day to be validated
     */
    private final void validateDay(final int day)
    {
        if (day < MIN_DAY ||
            isStandardMonth() && day > STANDARD_DAYS_IN_MONTH ||
            isMaxDayMonth() && day > MAX_DAYS_IN_MONTH ||
            this.month == FEBRUARY && day > getFebruaryMaxDay())

        {
            throw new IllegalArgumentException("Invalid Day: " + day);
        }
    }

    /**
     * Provides the year.
     *
     * @return year
     */
    public final int getYear()
    {
        return this.year;
    }

    /**
     * Provides the month in its numerical value.
     *
     * @return month as a number
     */
    public final int getMonthNumerical()
    {
        return this.month;
    }
    
    /**
     * Provides the month as its name
     *
     * @return month name
     */
    public final String getMonth()
    {
        if (this.month == JANUARY)
        {
            return JANUARY_STRING;
        }

        else if (this.month == FEBRUARY)
        {
            return FEBRUARY_STRING;
        }

        else if (this.month == MARCH)
        {
            return MARCH_STRING;
        }

        else if (this.month == APRIL)
        {
            return APRIL_STRING;
        }

        else if (this.month == MAY)
        {
            return MAY_STRING;
        }

        else if (this.month == JUNE)
        {
            return JUNE_STRING;
        }

        else if (this.month == JULY)
        {
            return JULY_STRING;
        }

        else if (this.month == AUGUST)
        {
            return AUGUST_STRING;
        }

        else if (this.month == SEPTEMBER)
        {
            return SEPTEMBER_STRING;
        }

        else if (this.month == OCTOBER)
        {
            return OCTOBER_STRING;
        }

        else if (this.month == NOVEMBER)
        {
            return NOVEMBER_STRING;
        }

        else if (this.month == DECEMBER)
        {
            return DECEMBER_STRING;
        }

        else
        {
            throw new IllegalStateException("Month is invalid. Cannot return month name");
        }
    }

    /**
     * Provides the day of the month.
     *
     * @return day
     */
    public final int getDay()
    {
        return this.day;
    }


    /**
     * Checks if the year is a leap year.
     *
     * @return boolean of if the year is a leap year
     */
    public final boolean isLeapYear()
    {
        return (this.year % LEAP_YEAR_FOUR_CENTURY_EXEMPTION == NO_REMAINDER ||
                this.year % LEAP_YEAR_INTERVAL == NO_REMAINDER &&
                this.year % LEAP_YEAR_CENTURY_EXEMPTION != NO_REMAINDER);
    }
    
    /**
     * Checks whether the month current month is a standard-day month,
     * meaning if the month has the second-greatest amount of days for a month.
     *
     * @return if the month is a standard-day month
     */
    public final boolean isStandardMonth()
    {
        return (this.month == APRIL ||
                this.month == JUNE ||
                this.month == SEPTEMBER ||
                this.month == NOVEMBER);
    }
    
    /**
     * Checks whether the month current month is a max-day month,
     * meaning if the month has the greatest amount of days for a month.
     * @return if the month is a max-day month
     */
    public final boolean isMaxDayMonth()
    {
        return !isStandardMonth() && this.month != FEBRUARY;
    }
    
    /**
     * Provides a string version of the full date in YYYY-MM-DD format
     *
     * @return formatted date
     */
    public String getYYYYMMDD()
    {
        String YYYYMMDD;
        String MM;
        String DD;

        if (month < YYMMDD_FORMATTER)
        {
            MM = "0" + month;

        } else {
            MM = "" + month;
        }

        if (day < YYMMDD_FORMATTER)
        {
            DD = "0" + day;
        }
        else {
            DD = "" + day;
        }
        YYYYMMDD = year + "-" + MM + "-" + DD;
        return YYYYMMDD;
    }

    /**
     * Provides the day of the week.
     *
     * @return day of the week
     */
    public final String getDayOfTheWeek()
    {
        final int centuryCode;
        final int yearWithinCentury;
        final int yearOverMonthsQuotient;
        final int yearOverMonthsRemainder;
        final int remainderOverLeapIntervalQuotient;
        final int dayOfMonth;
        final int monthCode;
        final int algorithmSum;
        final int dayOfWeekCode;

        centuryCode = getCenturyCode();                                                     // Get the century code for the current year.

        yearWithinCentury = this.year - getNthCentury();                                    // Take the last two digits of the year.

        yearOverMonthsQuotient = yearWithinCentury / MONTHS_IN_YEAR;                        // Divide the last two digits by months of the year and get the quotient.

        yearOverMonthsRemainder = yearWithinCentury % MONTHS_IN_YEAR;                       // Get the remainder when the last two digits are divided by months of the year.

        remainderOverLeapIntervalQuotient = yearOverMonthsRemainder / LEAP_YEAR_INTERVAL;   // Divide the remainder by LEAP_YEAR_INTERVAL and get the quotient.

        dayOfMonth = this.day;

        monthCode = getMonthCode();                                                         // Get the month code for the current month.

        algorithmSum = centuryCode                                                          // Sum all the values.
                + yearOverMonthsQuotient
                + yearOverMonthsRemainder
                + remainderOverLeapIntervalQuotient
                + dayOfMonth
                + monthCode;

        dayOfWeekCode = algorithmSum % DAYS_IN_WEEK;                                        // Calculate the remainder when the sum is divided by DAYS_IN_WEEK.

        if (dayOfWeekCode == MON_ALGORITHM_CODE)
        {
            return MONDAY_STRING;
        }

        else if (dayOfWeekCode == TUE_ALGORITHM_CODE)
        {
            return TUESDAY_STRING;
        }

        else if (dayOfWeekCode == WED_ALGORITHM_CODE)
        {
            return WEDNESDAY_STRING;
        }

        else if (dayOfWeekCode == THU_ALGORITHM_CODE)
        {
            return THURSDAY_STRING;
        }

        else if (dayOfWeekCode == FRI_ALGORITHM_CODE)
        {
            return FRIDAY_STRING;
        }

        else if (dayOfWeekCode == SAT_ALGORITHM_CODE)
        {
            return SATURDAY_STRING;
        }

        else if (dayOfWeekCode == SUN_ALGORITHM_CODE)
        {
            return SUNDAY_STRING;
        }

        else
        {
            throw new IllegalStateException("Cannot determine day of week.");
        }
    }

    /**
     * Provides a date formatted in: weekday, month day, year.
     *
     * @return formatted date
     */
    public final String getFormattedDate()
    {
        final StringBuilder formatter;

        formatter = new StringBuilder();

        formatter.append(getDayOfTheWeek());
        formatter.append(", ");
        formatter.append(getMonth());
        formatter.append(" ");
        formatter.append(this.day);
        formatter.append(", ");
        formatter.append(this.year);

        return formatter.toString();
    }

    private final int getMonthCode()
    {
        if (this.month == JANUARY)
        {
            return JAN_ALGORITHM_CODE;
        }

        else if (this.month == FEBRUARY)
        {
            return FEB_ALGORITHM_CODE;
        }

        else if (this.month == MARCH)
        {
            return MAR_ALGORITHM_CODE;
        }

        else if (this.month == APRIL)
        {
            return APR_ALGORITHM_CODE;
        }

        else if (this.month == MAY)
        {
            return MAY_ALGORITHM_CODE;
        }

        else if (this.month == JUNE)
        {
            return JUN_ALGORITHM_CODE;
        }

        else if (this.month == JULY)
        {
            return JUL_ALGORITHM_CODE;
        }

        else if (this.month == AUGUST)
        {
            return AUG_ALGORITHM_CODE;
        }

        else if (this.month == SEPTEMBER)
        {
            return SEP_ALGORITHM_CODE;
        }

        else if (this.month == OCTOBER)
        {
            return OCT_ALGORITHM_CODE;
        }

        else if (this.month == NOVEMBER)
        {
            return NOV_ALGORITHM_CODE;
        }

        else if (this.month == DECEMBER)
        {
            return DEC_ALGORITHM_CODE;
        }

        else
        {
            throw new IllegalStateException("Month range is invalid. Cannot provide month code");
        }
    }

    private final int getCenturyCode()
    {
        if (this.year - EIGHTEENTH_CENTURY < CENTURY &&
                this.year - EIGHTEENTH_CENTURY >= ZERO)
        {
            return EIGHTEENTH_CENTURY_ALGORITHM_CODE;
        }

        else if (this.year - NINETEENTH_CENTURY < CENTURY &&
                this.year - NINETEENTH_CENTURY >= ZERO)
        {
            return NINETEENTH_CENTURY_ALGORITHM_CODE;
        }

        else if (this.year - TWENTIETH_CENTURY < CENTURY &&
                this.year - TWENTIETH_CENTURY >= ZERO)
        {
            return TWENTIETH_CENTURY_ALGORITHM_CODE;
        }

        else
        {
            throw new IllegalStateException("Year range is invalid. Cannot provide century code");
        }
    }

    private final int getNthCentury()
    {
        if (this.year - EIGHTEENTH_CENTURY < CENTURY &&
                this.year - EIGHTEENTH_CENTURY >= ZERO)
        {
            return EIGHTEENTH_CENTURY;
        }

        else if (this.year - NINETEENTH_CENTURY < CENTURY &&
                this.year - NINETEENTH_CENTURY >= ZERO)
        {
            return NINETEENTH_CENTURY;
        }

        else if (this.year - TWENTIETH_CENTURY < CENTURY &&
                this.year - TWENTIETH_CENTURY >= ZERO)
        {
            return TWENTIETH_CENTURY;
        }

        else
        {
            throw new IllegalStateException("Year range is invalid. Cannot provide century.");
        }
    }

    private final int getFebruaryMaxDay()
    {
        if (isLeapYear())
        {
            return MAX_DAY_FEB_LEAP;
        }

        else
        {
            return MAX_DAY_FEB;
        }
    }
}

