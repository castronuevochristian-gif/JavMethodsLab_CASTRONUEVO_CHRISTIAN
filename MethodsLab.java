package JavaMethod7;

import java.util.Scanner;

public class MethodsLab {

    /**
     * Main execution entry point.
     * Handles the user menu loop and input collection.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        greetUser();

        boolean isRunning = true;

        while (isRunning) {
            printMenu();
            System.out.print(">> Enter your choice: ");
            
            // Validate input to prevent crashing on non-integers
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.next(); // Clear invalid input
                continue;
            }

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    handleArithmetic(scanner);
                    break;
                case 2:
                    handleFactorial(scanner);
                    break;
                case 3:
                    handleArraySum(scanner);
                    break;
                case 4:
                    handlePrimeCheck(scanner);
                    break;
                case 0:
                    System.out.println("\nExiting program. Goodbye!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("\n[!] Invalid choice. Please try 0-4.");
            }
        }
        scanner.close();
    }

    // --- Helper Methods for Menu Handling (Keeps Main Clean) ---

    private static void printMenu() {
        System.out.println("\n_______________________________");
        System.out.println("       AVAILABLE OPERATIONS      ");
        System.out.println("___________________________________");
        System.out.println("  1. Basic Arithmetic (+, -, *, /)");
        System.out.println("  2. Calculate Factorial (!)");
        System.out.println("  3. Sum Array of Numbers");
        System.out.println("  4. Check if Prime");
        System.out.println("  0. Exit");
        System.out.println("___________________________________");
    }

    private static void handleArithmetic(Scanner scanner) {
        System.out.print("Enter first integer: ");
        int n1 = scanner.nextInt();
        System.out.print("Enter second integer: ");
        int n2 = scanner.nextInt();

        System.out.println("\n Results ");
        System.out.printf("Addition:       %d\n", add(n1, n2));
        System.out.printf("Subtraction:    %d\n", subtract(n1, n2));
        System.out.printf("Multiplication: %d\n", multiply(n1, n2));
        System.out.printf("Division:       %.2f\n", divide(n1, n2)); // Formats decimal to 2 places
    }

    private static void handleFactorial(Scanner scanner) {
        System.out.print("Enter number for factorial: ");
        int n = scanner.nextInt();
        long result = factorial(n);
        if (result != -1) {
            System.out.println("Factorial of " + n + " is: " + result);
        }
    }

    private static void handleArraySum(Scanner scanner) {
        System.out.print("How many numbers to add? ");
        int count = scanner.nextInt();
        int[] nums = new int[count];

        System.out.println("Enter the " + count + " numbers:");
        for (int i = 0; i < count; i++) {
            System.out.print("#" + (i + 1) + ": ");
            nums[i] = scanner.nextInt();
        }
        System.out.println("Total Sum: " + sumArray(nums));
    }

    private static void handlePrimeCheck(Scanner scanner) {
        System.out.print("Enter number to check: ");
        int n = scanner.nextInt();
        if (isPrime(n)) {
            System.out.println(">> " + n + " IS a prime number.");
        } else {
            System.out.println(">> " + n + " is NOT a prime number.");
        }
    }

    // --- Core Logic Methods ---

    public static void greetUser() {
        System.out.println("Welcome to the Math Program!");
    }

    public static int add(int a, int b) { return a + b; }
    public static int subtract(int a, int b) { return a - b; }
    public static int multiply(int a, int b) { return a * b; }

    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Division by zero.");
            return 0;
        }
        return a / b;
    }

    public static long factorial(int n) {
        if (n < 0) {
            System.out.println("Error: Negative input.");
            return -1;
        }
        long res = 1;
        for (int i = 1; i <= n; i++) res *= i;
        return res;
    }

    public static int sumArray(int[] arr) {
        int sum = 0;
        for (int x : arr) sum += x;
        return sum;
    }

    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}