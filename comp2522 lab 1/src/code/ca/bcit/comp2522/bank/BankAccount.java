package ca.bcit.comp2522.bank;

/**
 * BankAccount class represents a bank account.
 *
 * @author Umanga Bagai
 * @author Kiet Tran
 *
 * @version 1.0
 */
public class BankAccount {

    private static final int MIN_ACCOUNT_NUM_LENGTH = 6;
    private static final int MAX_ACCOUNT_NUM_LENGTH = 7;
    private static final int MIN_PIN_NUM = 1000;
    private static final int MAX_PIN_NUM = 9999;
    private static final double MIN_WITHDRAW_USD = 0;
    private static final double MIN_DEPOSIT_USD = 0;
    private static final int INVALID_ACCOUNT_DELETION_DATE = 0;
    private static final int INVALID_ACCOUNT_CREATION_DATE = 0;

    private double balanceUsd;
    private final String accountNumber;
    private final int pin;
    private final Date accountOpened;
    private final Date accountClosed;
    private final BankClient client;

    /**
     * Constructor for the BankAccount Object. Acts as a master constructor.
     *
     * @param client represents the client of the bank account.
     * @param accountNumber represents the accountNumber of the bank account.
     * @param accountOpened represents the date the account was opened.
     * @param accountClosed represents the date the account was closed. Null if not closed.
     * @param pin represents the pin to the account.
     */
    public BankAccount(final BankClient client,
                       final String accountNumber,
                       final Date accountOpened,
                       final Date accountClosed,
                       final int pin)
    {
        validateBankClient(client);
        validateAccountNumber(accountNumber);
        validateAccountClosed(accountClosed, accountOpened);
        validateAccountOpened(accountOpened, accountClosed);
        validatePin(pin);

        this.client = client;
        this.accountNumber = accountNumber;
        this.accountOpened = accountOpened;
        this.accountClosed = accountClosed;
        this.pin = pin;
    }

    /**
     * Alternative Constructor for the bankAccount Object, with accountClosed as null.
     *
     * @param client represents the client of the bank account.
     * @param accountNumber represents the accountNumber of the bank account.
     * @param accountOpened represents the date the account was opened.
     * @param pin represents the pin to the account.
     */
    public BankAccount(final BankClient client,
                       final String accountNumber,
                       final Date accountOpened,
                       final int pin)
    {
        this(client, accountNumber, accountOpened, null, pin);
    }

    /*
     * Validates the PIN.
     *
     * Constraints:
     *  - Cannot be lesser than MIN_PIN_NUM
     *  - Cannot be greater than MAX_PIN_NUM
     *
     * @param pin to be validated
     */
    private void validatePin(final int pin)
    {
        if (pin >= MAX_PIN_NUM ||
            pin <= MIN_PIN_NUM)
        {
            throw new IllegalArgumentException("Pin not within valid digit range; Invalid pin.");
        }
    }

    /*
     * Validates the account closed date.
     *
     * Constraints:
     *  - Cannot be before the account opened date
     *
     * @param accountClosed to be validated
     * @param accountOpened to compare against
     */
    private void validateAccountClosed(final Date accountClosed,
                                       final Date accountOpened)
    {
        if (accountClosed != null &&
            accountClosed.getYYYYMMDD().compareTo(accountOpened.getYYYYMMDD()) < INVALID_ACCOUNT_DELETION_DATE)
        {
            throw new IllegalArgumentException("Account closed before account opened. Invalid dates.");
        }
    }

    /*
     * Validates the account opened date.
     *
     * Constraints:
     *  - Cannot be null
     *  - Cannot be after the account closed date
     *
     * @param accountOpened to be validated
     * @param accountClosed to compare against
     *
     */
    private void validateAccountOpened(final Date accountOpened,
                                       final Date accountClosed)
    {
        if (accountOpened == null)
        {
            throw new IllegalArgumentException("AccountOpened date cannot be null");
        }

        else if (accountClosed != null &&
                accountOpened.getYYYYMMDD().compareTo(accountClosed.getYYYYMMDD()) > INVALID_ACCOUNT_CREATION_DATE)
        {
            throw new IllegalArgumentException("Account opened after account closed. Invalid dates.");
        }
    }

    /*
     * Validates the account number.
     *
     * Constraints:
     *  - Cannot be null
     *  - Length must be between MIN_ACCOUNT_NUM_LENGTH and MAX_ACCOUNT_NUM_LENGTH
     *
     * @param accountNumber to be validated
     */
    private void validateAccountNumber(final String accountNumber)
    {
        if (accountNumber == null)
        {
            throw new IllegalArgumentException("Account Number cannot be null.");
        }

        if (!(accountNumber.length() == MIN_ACCOUNT_NUM_LENGTH) &&
                !(accountNumber.length() == MAX_ACCOUNT_NUM_LENGTH))
        {
            throw new IllegalArgumentException("Account Number is not within" +
                                                MIN_ACCOUNT_NUM_LENGTH +
                                                " to " +
                                                MAX_ACCOUNT_NUM_LENGTH +
                                                ".");
        }
    }

    /*
     * Validates the bank client.
     *
     * Constraints:
     *  - Cannot be null
     *
     * @param client to be validated
     */
    private void validateBankClient(final BankClient client)
    {
        if (client == null)
        {
            throw new IllegalArgumentException("Bank client does not exist.");
        }
    }

    /**
     * Withdraw function using only amountUsd.
     *
     * @param amountUsd is the balance attempting to be withdrawn.
     */
    public void withdraw(final double amountUsd)
    {
        if (balanceUsd >= amountUsd  ||
            amountUsd >= MIN_WITHDRAW_USD)
        {
            balanceUsd -= amountUsd;
        }
    }


    /**
     * Deposit function using amountUsd and pinToMatch.
     *
     * @param amountUsd is the amount in USD to be deposited.
     * @param pinToMatch is the inputted pin
     */
    public void deposit(final double amountUsd,
                        final int pinToMatch)
    {
        if (pinToMatch == pin ||
            amountUsd >= MIN_DEPOSIT_USD)
        {
            balanceUsd += amountUsd;
        }
    }


    /**
     * Withdraw function using amountUsd and pinToMatch.
     *
     * @param amountUsd is the balance attempting to be withdrawn.
     * @param pinToMatch is the inputted pin.
     */
    public void withdraw(final double amountUsd,
                         final int pinToMatch)
    {
        if (pinToMatch == pin ||
            amountUsd >= MIN_WITHDRAW_USD)
        {
            if (balanceUsd >= amountUsd)
            {
                balanceUsd -= amountUsd;
            }
        }

    }

    /**
     * Returns string representing the bank account details.
     *
     * @return details of the bank account.
     */
    public final String getDetails()
    {
        final StringBuilder detailsBuilder;
        final String accountDetails;
        final String clientName;
        final String accountBalance;
        final String accountOpenDate;
        final String accountCloseDate;
        final String accountNum;


        detailsBuilder = new StringBuilder();

        clientName = client.getName().getFullName();

        accountBalance = " had $" + balanceUsd + " USD ";

        accountNum = "in account #" + accountNumber + " ";

        accountOpenDate = "which he opened " + accountOpened.getFormattedDate() + " ";

        if (accountClosed == null)
        {
            accountCloseDate = "to present.";
        } else
        {
            accountCloseDate = "and closed " + accountClosed.getFormattedDate() + ".";
        }

        detailsBuilder.append(clientName);
        detailsBuilder.append(accountBalance);
        detailsBuilder.append(accountNum);
        detailsBuilder.append(accountOpenDate);
        detailsBuilder.append(accountCloseDate);

        accountDetails = detailsBuilder.toString();

        return accountDetails;
    }
}
