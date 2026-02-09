import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int choice;
        double num1 = 0;
        double num2 = 0;

        while (true) {

            // Menü
            System.out.println("===== OPERATIONS =====");
            System.out.println("1 - Addition ");
            System.out.println("2 - Subtraction");
            System.out.println("3 - Multiplication");
            System.out.println("4 - Division");
            System.out.println("5 - Square Root");
            System.out.println("6 - Power Calculation");
            System.out.println("7 - Modulus");
            System.out.println("8 - Factorial");
            System.out.println("9 - Gaussian Sum (1 to N)");
            System.out.println("0 - Exit");
            System.out.print("Please choose operation: ");

            choice = scanner.nextInt();

            // Invalid choice kontrolü
            if (choice < 0 || choice > 9) {
                System.out.println("Invalid choice. Please try again.\n");
                continue;
            }

            // Exit
            if (choice == 0) {
                System.out.println("Exiting program...");
                break;
            }

            // Input alma
            if (choice == 5 || choice == 8 || choice == 9) {
                System.out.print("Please enter a number: ");
                num1 = scanner.nextDouble();
            } else {
                System.out.print("Please enter first number: ");
                num1 = scanner.nextDouble();

                System.out.print("Please enter second number: ");
                num2 = scanner.nextDouble();
            }

            // İşlemler
            switch (choice) {

                case 1:
                    System.out.println("Result: " + (num1 + num2));
                    break;

                case 2:
                    System.out.println("Result: " + (num1 - num2));
                    break;

                case 3:
                    System.out.println("Result: " + (num1 * num2));
                    break;

                case 4:
                    if (num2 == 0) {
                        System.out.println("Cannot divide by zero!");
                    } else {
                        System.out.println("Result: " + (num1 / num2));
                    }
                    break;

                case 5:
                    if (num1 < 0) {
                        System.out.println("Cannot calculate square root of a negative number!");
                    } else {
                        System.out.println("Result: " + Math.sqrt(num1));
                    }
                    break;

                case 6:
                    System.out.println("Result: " + Math.pow(num1, num2));
                    break;

                case 7:
                    System.out.println("Result: " + (num1 % num2));
                    break;

                case 8:
                    if (num1 < 0) {
                        System.out.println("Factorial is not defined for negative numbers!");
                    } else {
                        int a = 1;
                        for (int i = 1; i <= num1; i++) {
                            a *= i;
                        }
                        System.out.println("Result: " + a);
                    }
                    break;

                case 9:
                    System.out.println("Result: " + (num1 * (num1 + 1) / 2));
                    break;
            }

        }

        scanner.close();
    }
}
