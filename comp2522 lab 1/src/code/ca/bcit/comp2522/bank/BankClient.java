package ca.bcit.comp2522.bank;

/**
 * Represents a client of the bank.
 *
 * @author Umanga Bagai
 * @author Kiet Tran
 *
 * @version 1.0
 */
public class BankClient
{
    private static final int MIN_CHARACTER_ID = 6;
    private static final int MAX_CHARACTER_ID = 7;

    private final Name fullName;
    private final Date birthDate;
    private final Date deathDate;
    private final Date signupDate;
    private final String clientID;

    /**
     * Constructs a BankClient with all fields including an optional death date.
     *
     * @param fullName the first and last name of the client
     * @param birthDate the date of birth of the client
     * @param deathDate the date of death of the client, or null if still alive
     * @param signupDate the date the client signed up
     * @param clientID the unique identifier for the client
     */
    public BankClient(final Name fullName,
                      final Date birthDate,
                      final Date deathDate,
                      final Date signupDate,
                      final String clientID)
    {
        validateFullName(fullName);
        validateBirthDate(birthDate);
        validateSignupDate(signupDate);
        validateClientID(clientID);

        this.fullName = fullName;
        this.birthDate = birthDate;
        this.signupDate = signupDate;
        this.clientID = clientID;
        this.deathDate = deathDate;
    }

    /**
     * Constructs a BankClient with no death date.
     *
     * @param fullName the first and last name of the client
     * @param birthDate the date of birth of the client
     * @param signupDate the date the client signed up
     * @param clientID the unique identifier for the client
     */
    public BankClient(final Name fullName,
                      final Date birthDate,
                      final Date signupDate,
                      final String clientID)
    {
        this(fullName, birthDate, null, signupDate, clientID);
    }

    /*
     * Validates the full name.
     *
     * Constraints:
     *  - Cannot be null
     *
     * @param fullName to be validated
     */
    private final void validateFullName(final Name fullName)
    {
        if (fullName == null)
        {
            throw new IllegalArgumentException("Name is null");
        }
    }

    /*
     * Validates the birthdate.
     *
     * Constraints:
     *  - Cannot be null
     *
     * @param birthDate to be validated
     */
    private final void validateBirthDate(final Date birthDate)
    {
        if (birthDate == null)
        {
            throw new IllegalArgumentException("Birth Date is null");
        }
    }

    /*
     * Validates the client ID.
     *
     * Constraints:
     *  - Cannot be null
     *  - Cannot be lesser than MIN_CHARACTER_ID
     *  - Cannot be greater than MAX_CHARACTER_ID
     *
     * @param clientID to be validated
     */
    private final void validateClientID(final String clientID)
    {
        if (clientID == null ||
                clientID.length() < MIN_CHARACTER_ID ||
                clientID.length() > MAX_CHARACTER_ID)
        {
            throw new IllegalArgumentException("Client ID is not within the required length or is null");
        }
    }

    /*
     * Validates the signup date.
     *
     * Constraints:
     *  - Cannot be null
     *
     * @param signupDate to be validated
     */
    private final void validateSignupDate(final Date signupDate)
    {
        if (signupDate == null)
        {
            throw new IllegalArgumentException("Signup date is null");
        }
    }

    /**
     * Returns the Name object of the client.
     *
     * @return the client's Name
     */
    public final Name getName()
    {
        return this.fullName;
    }

    /**
     * Returns the death date of the client.
     *
     * @return the death date, or null if the client is still alive
     */
    public final Date getDeathDate()
    {
        return this.deathDate;
    }

    /**
     * Returns the signup date of the client.
     *
     * @return the signup date
     */
    public final Date getSignupDate()
    {
        return this.signupDate;
    }

    /**
     * Returns the birth date of the client.
     *
     * @return the birth date
     */
    public final Date getBirthDate()
    {
        return this.birthDate;
    }

    /**
     * Returns the client ID.
     *
     * @return the client ID string
     */
    public final String getClientID()
    {
        return this.clientID;
    }

    /**
     * Returns whether the client is still alive.
     *
     * @return true if the client has no death date, false otherwise
     */
    public final boolean isAlive()
    {
        final boolean alive;

        alive = this.deathDate == null;

        return alive;
    }

    /**
     * Returns a formatted statement describing the client's name, ID, mortality status, and signup date.
     *
     * @return the full client details as a string
     */
    public final String getDetails()
    {
        final StringBuilder statementParser;
        final String fullName;
        final String clientIDStatement;
        final String mortalityStatement;
        final String signupStatement;
        final String fullStatement;

        statementParser = new StringBuilder();

        fullName = this.fullName.getFullName();

        clientIDStatement = " client " + this.clientID;

        if (isAlive())
        {
            mortalityStatement = " (alive) ";
        }

        else
        {
            mortalityStatement = " (died on " + this.deathDate.getFormattedDate() + ") ";
        }

        signupStatement = "joined the bank on " + this.signupDate.getFormattedDate();

        statementParser.append(fullName);
        statementParser.append(clientIDStatement);
        statementParser.append(mortalityStatement);
        statementParser.append(signupStatement);

        fullStatement = statementParser.toString();

        return fullStatement;
    }
}