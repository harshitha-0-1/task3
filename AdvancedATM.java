import java.util.ArrayList;
import java.util.Scanner;

class ATM {
    private double balance = 1000;
    private final int PIN = 1234;
    private ArrayList<String> transactions = new ArrayList<>();

    boolean authenticate(int enteredPin) {
        return enteredPin == PIN;
    }

    void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
        transactions.add("Checked Balance: ₹" + balance);
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: ₹" + amount);
            transactions.add("Deposited: ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    void withdraw(double amount) {
        if (amount > 5000) {
            System.out.println("Withdrawal limit exceeded! Max ₹5000.");
        } else if (amount <= balance && amount > 0) {
            balance -= amount;
            System.out.println("Withdrawn: ₹" + amount);
            transactions.add("Withdrawn: ₹" + amount);
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            System.out.println("Invalid amount!");
        }
    }

    void showTransactions() {
        System.out.println("\n--- Transaction History ---");
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (String t : transactions) {
                System.out.println(t);
            }
        }
    }
}

public class AdvancedATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM();

        int attempts = 0;
        boolean authenticated = false;

        // PIN authentication
        while (attempts < 3) {
            System.out.print("Enter your PIN: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter numbers only.");
                sc.next(); // clear invalid input
                continue;
            }

            int pin = sc.nextInt();

            if (atm.authenticate(pin)) {
                authenticated = true;
                break;
            } else {
                System.out.println("Incorrect PIN!");
                attempts++;
            }
        }

        if (!authenticated) {
            System.out.println("Too many failed attempts. Account blocked!");
            sc.close();
            return;
        }

        int choice = 0;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid choice! Enter numbers only.");
                sc.next();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    atm.checkBalance();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ₹");
                    if (sc.hasNextDouble()) {
                        double depositAmount = sc.nextDouble();
                        atm.deposit(depositAmount);
                    } else {
                        System.out.println("Invalid amount!");
                        sc.next();
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ₹");
                    if (sc.hasNextDouble()) {
                        double withdrawAmount = sc.nextDouble();
                        atm.withdraw(withdrawAmount);
                    } else {
                        System.out.println("Invalid amount!");
                        sc.next();
                    }
                    break;

                case 4:
                    atm.showTransactions();
                    break;

                case 5:
                    System.out.println("Thank you for using ATM!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}