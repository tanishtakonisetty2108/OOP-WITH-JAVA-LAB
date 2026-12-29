
class BankAccount {
    private String accountHolder;
    private double balance;

    // Constructor
    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }

    // Accessor methods
    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Mutator method
    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdrawal method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Invalid withdrawal!");
        }
    }
}

// Driver class
public class BankAccountDemo {
    public static void main(String[] args) {

        BankAccount account =
            new BankAccount("Ananya", 5000);

        System.out.println("Account Holder: "
            + account.getAccountHolder());

        System.out.println("Initial Balance: "
            + account.getBalance());

        System.out.println("\n--- Valid Deposit ---");
        account.deposit(2000);

        System.out.println("Balance: " + account.getBalance());

        System.out.println("\n--- Valid Withdrawal ---");
        account.withdraw(1000);

        System.out.println("Balance: " + account.getBalance());

        System.out.println("\n--- Invalid Withdrawal ---");
        account.withdraw(10000);

        System.out.println("Balance: " + account.getBalance());

        System.out.println("\n--- Invalid Deposit ---");
        account.deposit(-500);

        System.out.println("Balance: " + account.getBalance());

        System.out.println("\n--- Testing Direct Access ---");

        // The following statements are not allowed:
        // account.balance = -5000;
        // System.out.println(account.balance);

        System.out.println("Direct access to balance is restricted.");
        System.out.println("Final Balance: " + account.getBalance());
    }
}
