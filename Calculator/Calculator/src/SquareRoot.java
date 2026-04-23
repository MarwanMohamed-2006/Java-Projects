public class SquareRoot {
    public static double sqrt(double a) {
        if (a < 0) {
            throw new ArithmeticException("Error: Cannot compute square root of a negative number!");
        }
        return Math.sqrt(a);
    }
}