public class Account {
    private static int nextAccountNumber = 1001;
    private static int totalAccounts = 0;

    private int accountNumber;
    private double balance;
    private Customer owner;

    public Account(Customer owner, double initialDeposit) {
        this.accountNumber = nextAccountNumber++;
        this.owner = owner;
        if (initialDeposit >= 0) {
            this.balance = initialDeposit;
        } else {
            this.balance = 0;
            System.out.println("Invalid initial deposit. Balance set to 0.0");
        }
        totalAccounts++;
    }

    public Account(Customer owner) {
        this(owner, 0.0);
    }

    public static int getTotalAccounts() {
        return totalAccounts;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public Customer getOwner() {
        return owner;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful! New Balance: $" + balance);
            return true;
        } else {
            System.out.println("Error: Deposit amount must be positive.");
            return false;
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be positive.");
            return false;
        } else if (amount > balance) {
            System.out.println("Error: Insufficient balance! Available: $" + balance);
            return false;
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful! Remaining Balance: $" + balance);
            return true;
        }
    }
    public void displayInfo() {
        System.out.println("-----------------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Customer ID    : " + owner.getCustomerId());
        System.out.println("Owner Name     : " + owner.getName());
        System.out.println("Phone          : " + owner.getPhone());
        System.out.println("Balance        : $" + balance);
        System.out.println("-----------------------------------");
    }
}
