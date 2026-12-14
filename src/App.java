import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Mortgage Calculator ===");

        // User Inputs
        System.out.print("Principal Amount: ");
        double principal = scanner.nextDouble();

        System.out.print("Annual Interest Rate (%): ");
        double interest = scanner.nextDouble();

        System.out.print("Mortgage Period (Years): ");
        int period = scanner.nextInt();

        // Input Validation
        if (principal <= 0 || interest < 0 || period <= 0) {
            System.out.println("Error: Please enter valid mortgage details.");
            scanner.close();
            return;
        }

        // Convert annual interest to monthly
        double monthlyInterestRate = interest / 100.0 / 12;

        // Total monthly payments
        int numberOfPayments = period * 12;

        // Calculate mortgage payment
        double mortgage;

        if (monthlyInterestRate == 0) {
            mortgage = principal / numberOfPayments;
        } else {
            double factor = Math.pow(1 + monthlyInterestRate, numberOfPayments);

            mortgage = principal * monthlyInterestRate * factor / (factor - 1);
        }

        // Display result
        System.out.printf("Monthly Mortgage Payment: $%,.2f%n", mortgage);

        scanner.close();
    }
}