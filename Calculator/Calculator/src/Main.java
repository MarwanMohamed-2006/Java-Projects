import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int d;
        System.out.println("Welcome To Marwan Calculator");
        do {
            double a = 0, b = 0;
            char c = ' ';
            boolean validA = false, validB = false, validC = false;

            System.out.println("Enter your First Number");
            while (!validA) {
                try {
                    a = scanner.nextDouble();
                    validA = true;
                } catch (InputMismatchException e) {
                    System.out.println("Error: Please enter a valid number! Try again:");
                    scanner.next();
                }
            }

            System.out.println("Select your operation (+, - , * , /) ");
            while (!validC) {
                String input = scanner.next();
                if (input.length() == 1) {
                    char op = input.charAt(0);
                    if (op == '+' || op == '-' || op == '*' || op == '/') {
                        c = op;
                        validC = true; // Only set true if operation is valid
                    } else {
                        System.out.println("Error: Please enter a valid operation (+, -, *, /)! Try again:");
                    }
                } else {
                    System.out.println("Error: Please enter a single character (+, -, *, /)! Try again:");
                }
            }

            System.out.println("Enter your Second Number");
            while (!validB) {
                try {
                    b = scanner.nextDouble();
                    validB = true;
                } catch (InputMismatchException e) {
                    System.out.println("Error: Please enter a valid number! Try again:");
                    scanner.next();
                }
            }

            switch (c) {
                case '+':
                    System.out.println("The output is " + Calculator.add(a, b));
                    break;
                case '-':
                    System.out.println("The output is " + Calculator.sub(a, b));
                    break;
                case '*':
                    System.out.println("The output is " + Calculator.multiply(a, b));
                    break;
                case '/':
                    try {
                        System.out.println("The output is " + Calculator.division(a, b));
                    } catch (ArithmeticException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                default:
                    System.out.println("Invalid operation!");
                    break;
            }

            System.out.println("if you want to close the program press -1 else you can press any number");
            d = scanner.nextInt();
        } while (d != -1);

        scanner.close();
        System.out.println("Calculator closed. Goodbye!");
    }
}