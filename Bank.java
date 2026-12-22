import java.util.ArrayList;
public class Bank {

    public static final String BANK_NAME = "National OOP Bank";
    private ArrayList<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public Account createAccount(String name, String phone, double initialDeposit) {
        Customer customer = new Customer(name, phone);
        Account account = new Account(customer, initialDeposit);
        accounts.add(account);
        System.out.println("Account created successfully! Account Number: " + account.getAccountNumber());
        return account;
    }

    public Account findAccount(int accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                return acc;
            }
        }
        return null;
    }

    public void transfer(int fromAccNum, int toAccNum, double amount) {
        Account fromAcc = findAccount(fromAccNum);
        Account toAcc = findAccount(toAccNum);

        if (fromAcc == null || toAcc == null) {
            System.out.println("Error: One or both account numbers not found.");
            return;
        }
        if (fromAccNum == toAccNum) {
            System.out.println("Error: Cannot transfer to the same account.");
            return;
        }

        if (fromAcc.withdraw(amount)) {
            toAcc.deposit(amount);
            System.out.println("Transfer of $" + amount + " completed successfully.");
        }
    }
}

