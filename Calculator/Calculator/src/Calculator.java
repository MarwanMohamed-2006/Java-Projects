public class Calculator {
    public static double add(double a, double b) {
        return a + b;
    }
    public static double sub(double a, double b) {
        return a - b;
    }
    public static double multiply(double a, double b) {
        return a * b;
    }
    public static double division(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Error: Cannot divide by zero!");
        }
        return a / b;
    }
}