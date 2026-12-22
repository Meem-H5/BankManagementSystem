  import java.util.Scanner;
  public class BankManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();
        int choice;

        do {
            System.out.println("\n=== " + Bank.BANK_NAME + " ===");
            System.out.println("1. Create New Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. Check Account Details");
            System.out.println("6. Show Bank Statistics");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Customer Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Phone Number: ");
                    String phone = scanner.nextLine();
                    System.out.print("Enter Initial Deposit: ");
                    double deposit = scanner.nextDouble();
                    bank.createAccount(name, phone, deposit);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int depAccNum = scanner.nextInt();
                    Account depAcc = bank.findAccount(depAccNum);
                    if (depAcc != null) {
                        System.out.print("Enter Deposit Amount: ");
                        double amount = scanner.nextDouble();
                        depAcc.deposit(amount);
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    int withAccNum = scanner.nextInt();
                    Account withAcc = bank.findAccount(withAccNum);
                    if (withAcc != null) {
                        System.out.print("Enter Withdrawal Amount: ");
                        double amount = scanner.nextDouble();
                        withAcc.withdraw(amount);
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Source Account Number: ");
                    int fromNum = scanner.nextInt();
                    System.out.print("Enter Destination Account Number: ");
                    int toNum = scanner.nextInt();
                    System.out.print("Enter Transfer Amount: ");
                    double transAmount = scanner.nextDouble();
                    bank.transfer(fromNum, toNum, transAmount);
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    int infoAccNum = scanner.nextInt();
                    Account infoAcc = bank.findAccount(infoAccNum);
                    if (infoAcc != null) {
                        infoAcc.displayInfo();
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                case 6:
                    System.out.println("Bank Name     : " + Bank.BANK_NAME);
                    System.out.println("Total Accounts: " + Account.getTotalAccounts());
                    break;

                case 0:
                    System.out.println("Thank you for using " + Bank.BANK_NAME + ". Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        scanner.close();
    }
}
   
