
public class Main {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("Ani", 5000);
        BankAccount account2 = new BankAccount("Vato", 2000);

        account1.deposit(500);

        account1.withdraw(200);


        account1.transferMoney(account2, 1000);

        System.out.println("Ani balance: " + account1.getBalance());
        System.out.println("Vato balance: " + account2.getBalance());

        System.out.println("\nAni transactions:");
        account1.printTransactionHistory();

        System.out.println("\nVato transactions:");
        account2.printTransactionHistory();

        account1.lockAccount();
        account1.deposit(100);
        account1.unlockAccount();
        double result = account1.depositCalculator(1000, 12);

        System.out.println("Deposit after 12 months: " + result);
    }
}
