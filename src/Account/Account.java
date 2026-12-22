package Account;

public class Account {
    private int balance;
    private String password;
    private String accountNumber;


    public Account(String password) {
        this.password = password;
    }

    public Account(String accountNumber, String password) {
        this.accountNumber = accountNumber;
        this.password = password;
    }

    public String  getAccountNumber(){
        return accountNumber;

    }



    public int getBalance(String password) {
        validatePassword(password);
        return balance;
    }

    public int deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero");
        }
        balance += amount;
        return balance;
    }

    public int withdraw(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        balance -= amount;
        return balance;
    }

    public void changePassword(String oldPassword, String newPassword) {
        validatePassword(oldPassword);
        this.password = newPassword;
    }

    public void validatePassword(String password) {
        if(! this.password.equals(password)) {
            throw new IllegalArgumentException("Incorrect password");

        }
    }
}
