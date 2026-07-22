import java.util.Scanner;

class Account {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    static int totalAccounts = 0;

    Account(String name, double openingBalance) {
        totalAccounts++;
        this.accountNumber = totalAccounts;
        this.accountHolderName = name;
        this.balance = openingBalance;
    }

    // METHOD 1: Deposit money
    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Deposit must be positive.");
        } else {
            balance = balance + amount;
            System.out.println("Deposit successful! New Balance: " + balance);
        }
    }

    // METHOD 2: Withdraw money
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient balance! Current Balance: " + balance);
        } else {
            balance = balance - amount;
            System.out.println("Withdrawal successful! New Balance: " + balance);
        }
    }

    // METHOD 3: Show account details
    void display() {
        System.out.println("Account No: " + accountNumber +
                " | Name: " + accountHolderName +
                " | Balance: " + balance);
    }

    int getAccountNumber() {
        return accountNumber;
    }

    double getBalance() {
        return balance;
    }
}

public class BankManagementSystem {

    static Account[] accounts = new Account[100];
    static int accountCount = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        for (;;) {
            System.out.println("\n----- BANK MANAGEMENT SYSTEM -----");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    displayAllAccounts();
                    break;
                case 6:
                    System.out.println("Thank you for using our Bank System!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }


    static void createAccount() {
        sc.nextLine(); // clear buffer
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Opening Balance: ");
        double balance = sc.nextDouble();

        accounts[accountCount] = new Account(name, balance);
        System.out.println("Account created successfully! Account No: "
                + accounts[accountCount].getAccountNumber());
        accountCount++;
    }

    static void depositMoney() {
        int index = findAccountIndex();
        if (index != -1) {
            System.out.print("Enter amount to deposit: ");
            double amt = sc.nextDouble();
            accounts[index].deposit(amt);
        }
    }

    static void withdrawMoney() {
        int index = findAccountIndex();
        if (index != -1) {
            System.out.print("Enter amount to withdraw: ");
            double amt = sc.nextDouble();
            accounts[index].withdraw(amt);
        }
    }

    static void checkBalance() {
        int index = findAccountIndex();
        if (index != -1) {
            accounts[index].display();
        }
    }

    static void displayAllAccounts() {
        if (accountCount == 0) {
            System.out.println("No accounts found!");
            return;
        }
        for (int i = 0; i < accountCount; i++) {
            accounts[i].display();
        }
    }

    static int findAccountIndex() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getAccountNumber() == accNo) {
                return i;
            }
        }
        System.out.println("Account not found!");
        return -1;
    }
}
