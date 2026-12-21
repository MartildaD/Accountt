import Account.Account;

public class Bank {
    private Account[] accounts = new Account[10];
    private int numberOfAccounts = 0;

    public int getNumberOfAccounts() {
        return numberOfAccounts;
    }

    public String createAccount(String phoneNumber, String password) {
        validatePhoneNumber(phoneNumber);
        String accountNumber = phoneNumber.substring(1);

        for (int index = 0; index < numberOfAccounts; index++) {
            if (accounts[index].getAccountNumber().equals(accountNumber)) {
                throw new IllegalArgumentException("Account already exists for this phone number");
            }
        }

        Account newAccount = new Account(accountNumber, password);
        accounts[numberOfAccounts] = newAccount;
        numberOfAccounts++;
        return accountNumber;
    }

    private void validatePhoneNumber(String phoneNumber) {
        if (phoneNumber.length() != 11 || phoneNumber.charAt(0) != '0') {
            throw new IllegalArgumentException("Phone number must be 11 digits and start with 0");
        }
        for (int index = 0; index < phoneNumber.length(); index++) {
            if (!Character.isDigit(phoneNumber.charAt(index))) {
                throw new IllegalArgumentException("Phone number must contain only digits");
            }
        }
    }

    public Account findAccount(String accountNumber) {
        for (int index = 0; index < numberOfAccounts; index++) {
            if (accounts[index].getAccountNumber().equals(accountNumber)) {
                return accounts[index];
            }
        }
        throw new IllegalArgumentException("Account not found");
    }

    public int checkBalance(String accountNumber, String password) {
            Account account = findAccount(accountNumber);
            return account.getBalance(password);

    }

    public void deposit(String accountNumber, int amount) {
        Account account = findAccount(accountNumber);
        account.deposit(amount);

    }

    public void withdraw(String accountNumber, int amount, String password) {
        Account account = findAccount(accountNumber);
        account.validatePassword(password);
        account.withdraw(amount);
    }
}