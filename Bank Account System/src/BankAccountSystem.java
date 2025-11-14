import java.io.*;
import java.util.*;

class BankAccount implements Serializable {
    private static final long serialVersionUID = 1L;

    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder) {
        this.accountHolder = accountHolder;
        this.accountNumber = generateAccountNumber();
        this.balance = 0.0;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    public void transferTo(BankAccount target, double amount) {
        if (amount > 0 && balance >= amount) {
            this.balance -= amount;
            target.deposit(amount);
            System.out.println("Transferred " + amount + " to account " + target.getAccountNumber());
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    private String generateAccountNumber() {
        return "ACCT" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }

    @Override
    public String toString() {
        return "Account Number: " + accountNumber + " | Account Holder: " + accountHolder + " | Balance: " + balance;
    }
}

public class BankAccountSystem {

    private static final String FILE_NAME = "accounts.dat";
    private static ArrayList<BankAccount> accounts = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        loadAccounts();

        while (true) {
            System.out.println("\n===== BANK ACCOUNT SYSTEM =====");
            System.out.println("1. View Account Details");
            System.out.println("2. Create New Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Transfer Money");
            System.out.println("6. List All Accounts");
            System.out.println("7. Save & Exit");
            System.out.print("Choose an option: ");

            int choice = getInt();

            switch (choice) {
                case 1:
                    viewAccountDetails();
                    break;
                case 2:
                    createAccount();
                    break;
                case 3:
                    depositMoney();
                    break;
                case 4:
                    withdrawMoney();
                    break;
                case 5:
                    transferMoney();
                    break;
                case 6:
                    listAllAccounts();
                    break;
                case 7:
                    saveAccounts();
                    System.out.println("Accounts saved. Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }


    private static int getInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }


    private static void viewAccountDetails() {
        System.out.print("Enter account number: ");
        String accNumber = scanner.next();

        BankAccount account = findAccount(accNumber);
        if (account != null) {
            System.out.println(account);
        } else {
            System.out.println("Account not found.");
        }
    }


    private static void createAccount() {
        scanner.nextLine(); // Consume the newline
        System.out.print("Enter account holder's name: ");
        String holderName = scanner.nextLine();
        BankAccount newAccount = new BankAccount(holderName);
        accounts.add(newAccount);
        System.out.println("New account created with Account Number: " + newAccount.getAccountNumber());
    }


    private static void depositMoney() {
        System.out.print("Enter account number to deposit to: ");
        String accNumber = scanner.next();

        BankAccount account = findAccount(accNumber);
        if (account != null) {
            System.out.print("Enter deposit amount: ");
            double amount = scanner.nextDouble();
            account.deposit(amount);
        } else {
            System.out.println("Account not found.");
        }
    }


    private static void withdrawMoney() {
        System.out.print("Enter account number to withdraw from: ");
        String accNumber = scanner.next();

        BankAccount account = findAccount(accNumber);
        if (account != null) {
            System.out.print("Enter withdrawal amount: ");
            double amount = scanner.nextDouble();
            account.withdraw(amount);
        } else {
            System.out.println("Account not found.");
        }
    }


    private static void transferMoney() {
        System.out.print("Enter your account number: ");
        String fromAccNumber = scanner.next();

        BankAccount fromAccount = findAccount(fromAccNumber);
        if (fromAccount != null) {
            System.out.print("Enter target account number: ");
            String toAccNumber = scanner.next();

            BankAccount toAccount = findAccount(toAccNumber);
            if (toAccount != null) {
                System.out.print("Enter transfer amount: ");
                double amount = scanner.nextDouble();
                fromAccount.transferTo(toAccount, amount);
            } else {
                System.out.println("Target account not found.");
            }
        } else {
            System.out.println("Your account not found.");
        }
    }


    private static void listAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
        } else {
            for (BankAccount account : accounts) {
                System.out.println(account);
            }
        }
    }

       private static BankAccount findAccount(String accNumber) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber().equals(accNumber)) {
                return account;
            }
        }
        return null;
    }


    private static void saveAccounts() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("Error saving accounts.");
        }
    }


    private static void loadAccounts() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            accounts = (ArrayList<BankAccount>) in.readObject();
        } catch (Exception e) {
        }
    }
}
