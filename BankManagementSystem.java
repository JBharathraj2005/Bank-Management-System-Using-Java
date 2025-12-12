import java.util.*;

class Account {
    int accNo;
    String name;
    double balance;

    Account(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account No: " + accNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

public class BankManagementSystem {
    static ArrayList<Account> accounts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void createAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Deposit: ");
        double balance = sc.nextDouble();

        accounts.add(new Account(accNo, name, balance));
        System.out.println("Account Created Successfully!");
    }

    static Account search(int accNo) {
        for (Account a : accounts) {
            if (a.accNo == accNo) return a;
        }
        return null;
    }

    static void displayAll() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        for (Account a : accounts) {
            System.out.println("--------------------");
            a.display();
        }
    }

    static void deposit() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        Account a = search(accNo);

        if (a == null) {
            System.out.println("Account Not Found!");
            return;
        }

        System.out.print("Enter Amount to Deposit: ");
        double amt = sc.nextDouble();

        a.balance += amt;
        System.out.println("Deposit Successful!");
    }

    static void withdraw() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        Account a = search(accNo);

        if (a == null) {
            System.out.println("Account Not Found!");
            return;
        }

        System.out.print("Enter Amount to Withdraw: ");
        double amt = sc.nextDouble();

        if (amt > a.balance) {
            System.out.println("Insufficient Balance!");
        } else {
            a.balance -= amt;
            System.out.println("Withdrawal Successful!");
        }
    }

    static void deleteAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        Account a = search(accNo);

        if (a == null) {
            System.out.println("Account Not Found!");
            return;
        }

        accounts.remove(a);
        System.out.println("Account Deleted Successfully!");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Display All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Delete Account");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1: createAccount(); break;
                case 2: displayAll(); break;
                case 3:
                    System.out.print("Enter Account Number: ");
                    int acc = sc.nextInt();
                    Account a = search(acc);
                    if (a == null) System.out.println("Account Not Found!");
                    else a.display();
                    break;
                case 4: deposit(); break;
                case 5: withdraw(); break;
                case 6: deleteAccount(); break;
                case 7: System.exit(0);
                default: System.out.println("Invalid Choice!");
            }
        }
    }
}
