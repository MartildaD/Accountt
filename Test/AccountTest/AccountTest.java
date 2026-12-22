package AccountTest;

import Account.Account;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class AccountTest {




    @Test
    public  void testThatAccountIsOpenedWithZeroBalance(){
        Account eniolaAccount = new Account("1234");
        assertEquals(0, eniolaAccount.getBalance("1234"));

    }

    @Test
    public void testThat5kIsDeposited_balanceIs5kTest(){
        Account eniolaAccount = new Account("1234");
        eniolaAccount.deposit(5_000);
        assertEquals(5_000, eniolaAccount.getBalance("1234"));

    }

   @Test
   public void testWithdraw2kFromBalance_balanceIs3kTest(){
        Account eniolaAccount = new Account("1234");
       eniolaAccount.deposit(5_000);
        eniolaAccount.withdraw(2_000);
        assertEquals(3_000, eniolaAccount.getBalance("1234"));

    }
    @Test
    public void testThat5KCanBeDepositedTwice_balance10k(){
        Account eniolaAccount = new Account("1234");
        eniolaAccount.deposit(5_000);
        eniolaAccount.deposit(5_000);
        assertEquals(10_000, eniolaAccount.getBalance("1234"));
    }

    @Test
    public void testThatDepositNegativeAmount_throwsException() {
        Account eniolaAccount = new Account("1234");
        try {
            eniolaAccount.deposit(-5_000);
            fail("Expected an exception");
        } catch (IllegalArgumentException error) {
            assertEquals("Deposit amount must be greater than zero", error.getMessage());
        }
        assertEquals(0, eniolaAccount.getBalance("1234"));
    }
    @Test
    public void testThatDepositZero_throwsException() {
        Account eniolaAccount = new Account("1234");
        try {
            eniolaAccount.deposit(0);
            fail("Expected an exception");
        } catch (IllegalArgumentException error) {
            assertEquals("Deposit amount must be greater than zero", error.getMessage());
        }
        assertEquals(0, eniolaAccount.getBalance("1234"));
    }
    @Test
    public void testThatWithdrawMoreThanBalance_throwsException() {
        Account eniolaAccount = new Account("1234");
        eniolaAccount.deposit(5_000);
        try {
            eniolaAccount.withdraw(6_000);
            fail("Expected an exception");
        } catch (IllegalArgumentException error) {
            assertEquals("Insufficient funds", error.getMessage());
        }
        assertEquals(5_000, eniolaAccount.getBalance("1234"));
    }
    @Test
    public void testThatWithdrawNegativeAmount_throwsException() {
        Account eniolaAccount = new Account("1234");
        eniolaAccount.deposit(5_000);
        try {
            eniolaAccount.withdraw(-2_000);
            fail("Expected an exception");
        } catch (IllegalArgumentException error) {
            assertEquals("Withdrawal amount must be greater than zero", error.getMessage());
        }
        assertEquals(5_000, eniolaAccount.getBalance("1234"));
    }
    @Test
    public void testThatWithdrawFullBalance_balanceIsZero() {
        Account eniolaAccount = new Account("1234");
        eniolaAccount.deposit(5_000);
        eniolaAccount.withdraw(5_000);
        assertEquals(0, eniolaAccount.getBalance("1234"));
    }

    @Test
    public void testThatWithdrawTwice_balanceIsReducedTwice() {
        Account eniolaAccount = new Account("1234");
        eniolaAccount.deposit(10_000);
        eniolaAccount.withdraw(2_000);
        eniolaAccount.withdraw(3_000);
        assertEquals(5_000, eniolaAccount.getBalance("1234"));
    }
    @Test
    public void testThatGetBalanceWithWrongPassword_throwsException() {
        Account eniolaAccount = new Account("1234");
        eniolaAccount.deposit(5_000);
        try {
            eniolaAccount.getBalance("0000");
            fail("Expected an exception");
        } catch (IllegalArgumentException error) {
            assertEquals("Incorrect password", error.getMessage());
        }
    }

    @Test
    public void testThatChangePassword_newPasswordWorks() {
        Account eniolaAccount = new Account("1234");
        eniolaAccount.deposit(5_000);
        eniolaAccount.changePassword("1234", "5678");
        assertEquals(5_000, eniolaAccount.getBalance("5678"));
    }

    @Test
    public void testThatChangePassword_oldPasswordNoLongerWorks() {
        Account eniolaAccount = new Account("1234");
        eniolaAccount.changePassword("1234", "5678");
        try {
            eniolaAccount.getBalance("1234");
            fail("Expected an exception");
        } catch (IllegalArgumentException error) {
            assertEquals("Incorrect password", error.getMessage());
        }
    }
}
