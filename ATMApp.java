import java.util.*;

class Transaction {
    String type;
    double amount;
    String info;
    Date date;

    public Transaction(String type, double amount, String info) {
        this.type = type;
        this.amount = amount;
        this.info = info;
        this.date = new Date();
    }

    public void print() {
        System.out.println(date + " | " + type + " | $" + amount + " | " + info);
    }
}

class User {
    String userId;
    String pin;
    double balance;
    List<Transaction> history;

    public User(String userId, String pin, double balance) {
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
        history = new ArrayList<>();
    }

    public void addTransaction(String type, double amount, String info) {
        history.add(new Transaction(type, amount, info));
    }

    public void printHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction t : history) {
                t.print();
            }
        }
    }
}

public class ATMApp {
    static Scanner scanner = new Scanner(System.in);
    static Map<String, User> users = new HashMap<>();

    public static void main(String[] args) {
        // create some users for demo
        users.put("john", new User("john", "1111", 1000));
        users.put("jane", new User("jane", "2222", 500));

        System.out.println("Welcome to Simple ATM");
        User currentUser = login();
        if (currentUser == null) {
            System.out.println("Failed login. Exiting.");
            return;
        }

        System.out.println("Hello " + currentUser.userId + "!");

        boolean running = true;
        while (running) {
            System.out.println("\nChoose an option:");
            System.out.println("1 - Transaction History");
            System.out.println("2 - Withdraw");
            System.out.println("3 - Deposit");
            System.out.println("4 - Transfer");
            System.out.println("5 - Quit");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    currentUser.printHistory();
                    System.out.println("Balance: $" + currentUser.balance);
                    break;
                case "2":
                    withdraw(currentUser);
                    break;
                case "3":
                    deposit(currentUser);
                    break;
                case "4":
                    transfer(currentUser);
                    break;
                case "5":
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    static User login() {
        for (int i = 0; i < 3; i++) {
            System.out.print("User ID: ");
            String id = scanner.nextLine();
            System.out.print("PIN: ");
            String pin = scanner.nextLine();

            User user = users.get(id);
            if (user != null && user.pin.equals(pin)) {
                return user;
            } else {
                System.out.println("Wrong credentials. Try again.");
            }
        }
        return null;
    }

    static void withdraw(User user) {
        System.out.print("Amount to withdraw: $");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            if (amount <= 0) {
                System.out.println("Enter a positive amount.");
                return;
            }
            if (amount > user.balance) {
                System.out.println("Insufficient funds.");
                return;
            }
            user.balance -= amount;
            user.addTransaction("Withdraw", amount, "Cash withdrawal");
            System.out.println("Withdraw successful. New balance: $" + user.balance);
        } catch (Exception e) {
            System.out.println("Invalid amount.");
        }
    }

    static void deposit(User user) {
        System.out.print("Amount to deposit: $");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            if (amount <= 0) {
                System.out.println("Enter a positive amount.");
                return;
            }
            user.balance += amount;
            user.addTransaction("Deposit", amount, "Cash deposit");
            System.out.println("Deposit successful. New balance: $" + user.balance);
        } catch (Exception e) {
            System.out.println("Invalid amount.");
        }
    }

    static void transfer(User user) {
        System.out.print("Recipient User ID: ");
        String recipientId = scanner.nextLine();
        if (!users.containsKey(recipientId)) {
            System.out.println("User not found.");
            return;
        }
        if (recipientId.equals(user.userId)) {
            System.out.println("Can't transfer to yourself.");
            return;
        }
        System.out.print("Amount to transfer: $");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            if (amount <= 0) {
                System.out.println("Enter a positive amount.");
                return;
            }
            if (amount > user.balance) {
                System.out.println("Insufficient funds.");
                return;
            }
            User recipient = users.get(recipientId);
            user.balance -= amount;
            recipient.balance += amount;

            user.addTransaction("Transfer Out", amount, "To " + recipientId);
            recipient.addTransaction("Transfer In", amount, "From " + user.userId);

            System.out.println("Transfer successful. Your new balance: $" + user.balance);
        } catch (Exception e) {
            System.out.println("Invalid amount.");
        }
    }
}
