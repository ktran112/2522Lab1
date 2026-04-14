package ca.bcit.comp2522.bank;

/**
 * Represents the name of a person.
 *
 * @author Umanga Bagai
 * @author Kiet Tran
 *
 * @version 1.0
 */
public class Name
{
    private final static int MAX_NAME_LEN = 150000;

    private final String firstName;
    private final String lastName;
    private final char firstInitial;
    private final char lastInitial;

    /**
     * Constructs a Name object with proper capitalization applied to both names.
     *
     * @param firstName the first name of the person
     * @param lastName the last name of the person
     */
    public Name(final String firstName,
                final String lastName)
    {
        validateFullName(firstName, lastName);

        this.firstInitial = Character.toUpperCase(firstName.charAt(0));
        this.lastInitial = Character.toUpperCase(lastName.charAt(0));

        this.firstName = capitalizeName(firstName);
        this.lastName = capitalizeName(lastName);
    }

    /*
     * Validates both the first and last name.
     * Constraints:
     *  - Cannot be null
     *  - Cannot be blank
     *  - Cannot be longer than MAX_NAME_LEN
     *  - Cannot be "admin" or "administrator"
     *
     * @param firstName to be validated
     * @param lastName to be validated
     */
    private final void validateFullName(final String firstName,
                                        final String lastName)
    {
        if (firstName.equalsIgnoreCase("admin") ||
                lastName.equalsIgnoreCase("admin") ||
                firstName.equalsIgnoreCase("administrator") ||
                lastName.equalsIgnoreCase("administrator"))
        {
            throw new IllegalArgumentException("Name cannot be admin or administrator");
        }

        if (firstName == null ||
                firstName.isBlank() ||
                firstName.length() > MAX_NAME_LEN)
        {
            throw new IllegalArgumentException("First name is null or blank");
        }

        if (lastName == null ||
                lastName.isBlank() ||
                lastName.length() > MAX_NAME_LEN)
        {
            throw new IllegalArgumentException("Last name is null or blank");
        }
    }

    /**
     * Returns the full name as a single string.
     *
     * @return the first and last name separated by a space
     */
    public final String getFullName()
    {
        return this.firstName + " " + this.lastName;
    }

    /**
     * Returns the first name.
     *
     * @return the first name
     */
    public final String getFirst()
    {
        return this.firstName;
    }

    /**
     * Returns the last name.
     *
     * @return the last name
     */
    public final String getLast()
    {
        return this.lastName;
    }

    /**
     * Returns the initials of the full name in the format F.L.
     *
     * @return the initials string
     */
    public final String getInitial()
    {
        final StringBuilder initialParser;
        final String initial;

        initialParser = new StringBuilder();

        initialParser.append(this.firstInitial);
        initialParser.append('.');
        initialParser.append(this.lastInitial);
        initialParser.append('.');

        initial = initialParser.toString();

        return initial;
    }

    /**
     * Returns the full name with characters in reverse order.
     *
     * @return the reversed full name string
     */
    public final String getReverseName()
    {
        final StringBuilder nameReverser;
        final String reversedName;

        nameReverser = new StringBuilder();
        nameReverser.append(this.lastName);
        nameReverser.append(" ");
        nameReverser.append(this.firstName);

        nameReverser.reverse();

        reversedName = nameReverser.toString();

        return reversedName;
    }

    /**
     * Returns a detailed string including the first name, last name, and initials.
     *
     * @return the formatted details string
     */
    public final String getDetails()
    {
        final StringBuilder detailParser;
        final String firstName;
        final String lastName;
        final String firstInitial;
        final String lastInitial;

        detailParser = new StringBuilder();
        firstName = "First Name: " + this.firstName;
        lastName = "\nLast Name: " + this.lastName;
        firstInitial = "\nFirst Initial: " + this.firstInitial;
        lastInitial = "\nLast Initial: " + this.lastInitial;

        detailParser.append(firstName);
        detailParser.append(lastName);
        detailParser.append(firstInitial);
        detailParser.append(lastInitial);

        return detailParser.toString();
    }

    /**
     * Capitalizes the string by the first letter only.
     *
     * @param name name to be capitalized
     * @return capitalized name
     */
    private final String capitalizeName(final String name)
    {
        final StringBuilder capitalizer;

        capitalizer = new StringBuilder();

        capitalizer.append(name.toLowerCase());
        capitalizer.setCharAt(0, Character.toUpperCase(name.charAt(0)));

        return capitalizer.toString();
    }
}