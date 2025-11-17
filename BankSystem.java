import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// ------------------------------------------------------
// Base Class
// ------------------------------------------------------
class BankAccount {
    protected int accountNumber;
    protected String holderName;
    protected double balance;

    public BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited ₹" + amount + ". New Balance: ₹" + balance);
        } else {
            System.out.println("Deposit amount must be positive!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew ₹" + amount + ". New Balance: ₹" + balance);
        } else {
            System.out.println("Insufficient balance or invalid withdrawal amount!");
        }
    }

    public void checkBalance() {
        System.out.println("Account [" + accountNumber + "] - Balance: ₹" + balance);
    }
}


// ------------------------------------------------------
// SavingsAccount Class
// ------------------------------------------------------
class SavingsAccount extends BankAccount {

    public SavingsAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            super.withdraw(amount);
        } else {
            System.out.println("Savings Account: Insufficient funds!");
        }
    }
}


// ------------------------------------------------------
// CurrentAccount Class
// ------------------------------------------------------
class CurrentAccount extends BankAccount {
    private double overdraftLimit;

    public CurrentAccount(int accountNumber, String holderName, double balance, double overdraftLimit) {
        super(accountNumber, holderName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Withdrew ₹" + amount + ". New Balance: ₹" + balance);
        } else {
            System.out.println("Current Account: Withdrawal exceeds overdraft limit!");
        }
    }
}


// ------------------------------------------------------
// Main Program (Menu-Driven)
// ------------------------------------------------------
public class BankSystem {

    static Map<Integer, BankAccount> accounts = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void createAccount() {
        System.out.print("Enter Account Number: ");
        int accNum = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Type (savings/current): ");
        String type = sc.nextLine().toLowerCase();

        System.out.print("Enter Initial Deposit: ");
        double deposit = sc.nextDouble();

        if (type.equals("savings")) {
            accounts.put(accNum, new SavingsAccount(accNum, name, deposit));
        } else if (type.equals("current")) {
            accounts.put(accNum, new CurrentAccount(accNum, name, deposit, 5000));
        } else {
            System.out.println("Invalid account type!");
            return;
        }

        System.out.println(type.substring(0, 1).toUpperCase() + type.substring(1) +
                " Account created successfully for " + name + "!");
    }

    public static void accessAccount() {
        System.out.print("Enter Account Number: ");
        int accNum = sc.nextInt();

        if (!accounts.containsKey(accNum)) {
            System.out.println("Account not found!");
            return;
        }

        BankAccount account = accounts.get(accNum);

        while (true) {
            System.out.println("\n--- Account Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit to Main Menu");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double d = sc.nextDouble();
                    account.deposit(d);
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double w = sc.nextDouble();
                    account.withdraw(w);
                    break;

                case 3:
                    account.checkBalance();
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n=== Bank Account Management System ===");
            System.out.println("1. Create Account");
            System.out.println("2. Access Account");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    createAccount();
                    break;

                case 2:
                    accessAccount();
                    break;

                case 3:
                    System.out.println("Thank you for using the Bank Account Management System!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
