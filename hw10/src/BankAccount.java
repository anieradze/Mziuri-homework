import java.util.ArrayList;

public class BankAccount {

    private String accountHolder;
    private double balance;
    private ArrayList<String> transactions;
    private boolean accountLock = true;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public void printTransactionHistory() {
        for (String transaction : transactions) {
            if (transaction != null) {
                System.out.println(transaction);
            }
        }
    }

    public void lockAccount() {
        accountLock = false;
        System.out.println("Account locked");
    }

    public void unlockAccount() {
        accountLock = true;
        System.out.println("Account unlocked");
    }

    public void deposit(double amount) {
        if (!accountLock) {
            System.out.println("Account is locked");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        balance += amount;
        transactions.add("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (!accountLock) {
            System.out.println("Account is locked");
            return;
        }

        if (amount <= 0 || amount > balance) {
            System.out.println("Invalid amount");
            return;
        }

        balance -= amount;
        transactions.add("Withdrawn: " + amount);
    }

    public boolean transferMoney(BankAccount account, double amount) {
        if (!accountLock) {
            System.out.println("Account is locked");
            return false;
        }

        if (account == null || !account.accountLock) {
            System.out.println("Recipient account is unavailable");
            return false;
        }

        if (amount <= 0 || amount > 1000 || amount > balance) {
            System.out.println("Invalid transfer amount");
            return false;
        }

        balance -= amount;
        account.balance += amount;

        transactions.add("Transferred: " + amount
                + " to " + account.accountHolder);

        account.transactions.add("Received: " + amount
                + " from " + accountHolder);

        return true;
    }

    public double depositCalculator(double amount, int months) {
        if (amount <= 0 || months < 0) {
            return 0;
        }

        for (int i = 0; i < months; i++) {
            amount *= 1.01;
        }
        return amount;
    }
    public double getBalance() {
        return balance;
    }
}
