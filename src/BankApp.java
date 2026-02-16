import model.BankAccount;
import service.BankService;
import java.util.Scanner;

public class BankApp {
    private static Scanner scanner = new Scanner(System.in);
    private static BankService service = new BankService();

    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    showAccounts();
                    break;
                case 5:
                    showTransactions();
                    break;
                case 6:
                    System.out.println("Goodbye");
                    return;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=== BANK APP MENU ===");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Show Accounts");
        System.out.println("5. Show Transactions");
        System.out.println("6. Exit");
        System.out.print("Choose: ");
    }

    private static void createAccount() {
        System.out.print("Enter account number: ");
        String accNum = scanner.nextLine();
        System.out.print("Enter account holder: ");
        String holder = scanner.nextLine();
        System.out.print("Enter initial balance: ");
        double balance = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Set a password: ");
        String pwd = scanner.nextLine();

        BankAccount acc = new BankAccount(accNum, holder, balance, pwd);
        service.createAccount(acc);
    }

    private static BankAccount login() {
        System.out.print("Enter account number: ");
        String accNum = scanner.nextLine();
        System.out.print("Enter password: ");
        String pwd = scanner.nextLine();
        return service.login(accNum, pwd);
    }

    private static void deposit() {
        BankAccount acc = login();
        if (acc == null) return;

        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        acc.deposit(amount);
        service.save();
    }

    private static void withdraw() {
        BankAccount acc = login();
        if (acc == null) return;

        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        acc.withdraw(amount);
        service.save();
    }

    private static void showAccounts() {
        for (BankAccount acc : service.getAccounts()) {
            acc.displayBalance();
        }
    }

    private static void showTransactions() {
        BankAccount acc = login();
        if (acc == null) return;

        acc.showTransactions();
    }
}