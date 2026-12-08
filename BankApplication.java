import java.math.BigDecimal;
import java.util.Scanner;

public class BankApplication {
    private static final Scanner scanner = new Scanner(System.in);
    private static BigDecimal balance = BigDecimal.ZERO;

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("Welcome to Simple Bank!");

        while (running) {
            System.out.println("\n1. Check balance");
            System.out.println("2. Deposit money");
            System.out.println("3. Withdraw money");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.println("Your balance is $" + balance.setScale(2));
                    break;
                case "2":
                    deposit();
                    break;
                case "3":
                    withdraw();
                    break;
                case "4":
                    running = false;
                    System.out.println("Thank you for using Simple Bank!");
                    break;
                default:
                    System.out.println("Please choose 1, 2, 3, or 4.");
            }
        }
        scanner.close();
    }

    private static void deposit() {
        BigDecimal amount = readAmount("Enter amount to deposit: $");
        if (amount != null) {
            balance = balance.add(amount);
            System.out.println("Deposit successful. New balance: $" + balance.setScale(2));
        }
    }

    private static void withdraw() {
        BigDecimal amount = readAmount("Enter amount to withdraw: $");
        if (amount == null) {
            return;
        }
        if (amount.compareTo(balance) > 0) {
            System.out.println("Insufficient funds. Your balance is $" + balance.setScale(2));
            return;
        }
        balance = balance.subtract(amount);
        System.out.println("Withdrawal successful. New balance: $" + balance.setScale(2));
    }

    private static BigDecimal readAmount(String prompt) {
        System.out.print(prompt);
        try {
            BigDecimal amount = new BigDecimal(scanner.nextLine().trim());
            if (amount.scale() > 2 || amount.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("Enter an amount greater than zero with at most two decimal places.");
                return null;
            }
            return amount;
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return null;
        }
    }
}
