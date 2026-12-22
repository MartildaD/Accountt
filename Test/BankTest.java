import Account.Account;
import org.junit.Before;
import org.junit.Test;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class BankTest {
    private static final String PHONE = "08012345678";
    private static final String OTHER_PHONE = "09087654321";
    private Bank bank;
    private String accountNumber;

    @Before
    public void setUp() {
        bank = new Bank();
        accountNumber = bank.createAccount(PHONE, "1234");
    }

    @Test
    public void testThatBankStartsWithNoAccounts() {
        assertEquals(0, new Bank().getNumberOfAccounts());
    }

    @Test
    public void testThatYouCanCreateAccount() {
        assertEquals(1, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatAccountNumberIsPhoneNumberWithoutFirstZero() {
        assertEquals("8012345678", accountNumber);
    }

    @Test
    public void testThatAccountNumberIsTenDigits() {
        assertEquals(10, accountNumber.length());
    }

    @Test
    public void testThatYouCanCreateMoreThanOneAccount() {
        bank.createAccount(OTHER_PHONE, "5678");
        assertEquals(2, bank.getNumberOfAccounts());
    }
    @Test
    public void testThatYouCannotCreateTwoAccountsWithSamePhoneNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> bank.createAccount(PHONE, "5678"));
        assertEquals(1, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatPhoneNumberShorterThanElevenDigitsIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> bank.createAccount("0801234", "5678"));
        assertEquals(1, bank.getNumberOfAccounts());
    }

    @Test
    public void testThatPhoneNumberNotStartingWithZeroIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> bank.createAccount("18012345678", "5678"));
    }

    @Test
    public void testThatPhoneNumberWithLettersIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> bank.createAccount("0801234567a", "5678"));
    }

    @Test
    public void testThatYouCanFindAccountByAccountNumber() {
        Account foundAccount = bank.findAccount(accountNumber);
        assertEquals(accountNumber, foundAccount.getAccountNumber());
    }

    @Test
    public void testThatFindingAccountThatDoesNotExistThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> bank.findAccount("9999999999"));
    }

    @Test
    public void testThatNewAccountHasZeroBalance() {
        assertEquals(0, bank.checkBalance(accountNumber, "1234"));
    }

    @Test
    public void testThatYouCanDepositIntoAccount() {
        bank.deposit(accountNumber, 5_000);
        assertEquals(5_000, bank.checkBalance(accountNumber, "1234"));
    }

    @Test
    public void testThatYouCanWithdrawFromAccount() {
        bank.deposit(accountNumber, 5_000);
        bank.withdraw(accountNumber, 2_000, "1234");
        assertEquals(3_000, bank.checkBalance(accountNumber, "1234"));
    }

    @Test
    public void testThatWithdrawWithWrongPasswordThrowsException() {
        bank.deposit(accountNumber, 5_000);
        assertThrows(IllegalArgumentException.class,
                () -> bank.withdraw(accountNumber, 2_000, "0000"));
        assertEquals(5_000, bank.checkBalance(accountNumber, "1234"));
    }

    @Test
    public void testThatWithdrawMoreThanBalanceThrowsException() {
        bank.deposit(accountNumber, 5_000);
        assertThrows(IllegalArgumentException.class,
                () -> bank.withdraw(accountNumber, 6_000, "1234"));
        assertEquals(5_000, bank.checkBalance(accountNumber, "1234"));
    }

    @Test
    public void testThatWithdrawFromAccountThatDoesNotExistThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> bank.withdraw("9999999999", 2_000, "1234"));
    }
}
