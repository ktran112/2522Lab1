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
        if (month < JANUARY ||
            month > DECEMBER)

        {
            throw new IllegalArgumentException("Invalid month: " + month);
        }
    }

    /*
     * Validator method for day.
     *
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
     *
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
        final String YYYYMMDD;
        final String MM;
        final String DD;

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


    /*
     * HOW THE getDayOfTheWeek() FUNCTION WORKS:
     *
     * This algorithm is developed by the mathematician, John Conway, where he was able to determine any
     * date's day of the week. It follows a mathematical procedure that includes integer division and remainders.
     *
     * This algorithm will be best understood with an example, alongside detailed explanation.
     *
     * 1. Let's say we want to find the day of the week for January 10th, 2027.
     *
     * Every century has a corresponding century code. Every century has a fixed century code that it refers to.
     * There are 3 unique century codes in this algorithm:
     *        EIGHTEENTH_CENTURY_ALGORITHM_CODE = 2;
     *        NINETEENTH_CENTURY_ALGORITHM_CODE = 0;
     *        TWENTIETH_CENTURY_ALGORITHM_CODE = 6;
     *
     * Because 2027 is in the twentieth century, our century code is 6.
     *
     * We are going to keep that number in mind. So we have {6} in our set.
     *
     * 2. Next, you take the last two digits of the year.
     *
     * So, 2027 has 27 as its last two digits.
     *
     *
     * 3. Next, you are going to integer divide the last two digits by the number of months in the year,
     * which is 12.
     *
     * So, 27 / 12 = 2.
     *
     * Keep that number in mind. So our set is now {6, 2}.
     *
     * 4. Next, you are going to find the remainder of the last two digits divided by 12.
     *
     * So, 27 % 12 = 3.
     *
     * Keep that number in mind. So our set is now {6, 2, 3}.
     *
     * 5. Next, you are going to integer divide the remainder from the previous step by the leap year
     * interval, which is 4.
     *
     * So, 3 / 4 = 0. (As no 4's fit into 3)
     *
     * Keep that number in mind. So our set is now {6, 2, 3, 0}.
     *
     * 6. Next, you are going to simply get your date's day in the month.
     *
     * So: Jan 10th, 2027 means our day in the month is 10.
     *
     * Our set is now {6, 2, 3, 0, 10}.
     *
     * 7. Every month has a corresponding month code. Each month may have either 1 or 2 month codes, depending on
     * if it's a leap year or not.
     *
     * Here are the unique codes:
     *         JAN_ALGORITHM_CODE = 1;
     *         FEB_ALGORITHM_CODE = 4;
     *         MAR_ALGORITHM_CODE = 4;
     *         APR_ALGORITHM_CODE = 0;
     *         MAY_ALGORITHM_CODE = 2;
     *         JUN_ALGORITHM_CODE = 5;
     *         JUL_ALGORITHM_CODE = 0;
     *         AUG_ALGORITHM_CODE = 3;
     *         SEP_ALGORITHM_CODE = 6;
     *         OCT_ALGORITHM_CODE = 1;
     *         NOV_ALGORITHM_CODE = 4;
     *         DEC_ALGORITHM_CODE = 6;
     *
     * Match your chosen date's month with its month code.
     *
     * In this case, our month is January, so our month code is 1.
     *
     * Our set is now {6, 2, 3, 0, 10, 1}.
     *
     * 8. You are then going to sum up all the elements in our set.
     *
     * So: 6 + 2 + 3 + 0 + 10 + 1 = 22.
     *
     * 9. Next, you are going to take the remainder of the sum from the previous step divided by the number of
     * days in the week, which is 7.
     *
     * So: 22 % 7 = 1.
     *
     * This remainder is going to allow us to find the corresponding weekday for our date.
     *
     * 10. Every weekday has a corresponding weekday code. We just need to match our remainder
     * with its corresponding weekday code.
     *
     * Here are all the weekday codes:
     *         MON_ALGORITHM_CODE = 2;
     *         TUE_ALGORITHM_CODE = 3;
     *         WED_ALGORITHM_CODE = 4;
     *         THU_ALGORITHM_CODE = 5;
     *         FRI_ALGORITHM_CODE = 6;
     *         SAT_ALGORITHM_CODE = 0;
     *         SUN_ALGORITHM_CODE = 1;
     *
     * So in our case, our remainder is 1, meaning our weekday is a Sunday.
     */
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

    /*
     * Returns the algorithm code corresponding to the current month.
     * Each month connects to a specific integer constant used in date calculations.
     *
     * @return an integer constant representing the algorithm code for the current month.
     *
     * @throws IllegalStateException if the month value is outside the valid range.
     */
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

    /*
     * Returns the algorithm code corresponding to the century of the current year.
     * Determines whether the year falls within the valid century range
     * and returns the associated constant used in date calculations.
     *
     * @return an integer constant representing the algorithm code for the current century.
     *
     * @throws IllegalStateException if the year does not fall within a supported century.
     */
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

    /*
     * Returns the base year of the century that the current year belongs to.
     * Checks whether the year falls within the valid century range
     * and returns the corresponding century starting year constant.
     *
     * @return an integer representing the starting year of the current century.
     *
     * @throws IllegalStateException if the year does not fall within a supported century.
     */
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

    /*
     * Returns the maximum number of days in February for the current year.
     * Accounts for leap years by returning MAX_DAY_FEB_LEAP if the year is a leap year,
     * or MAX_DAY_FEB otherwise.
     *
     * @return an integer representing the maximum number of days in February.
     */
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

