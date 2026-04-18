import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("Welcome in Marwan's Student Grade App");
        System.out.println("Enter the number of students:");
        int count = scanner.nextInt();
        scanner.nextLine(); 

        for (int i = 0; i < count; i++) {
            System.out.println("Enter Student Name:");
            String name = scanner.nextLine();

            double grade = -1;
            while (grade < 0 || grade > 100) {
                System.out.println("Enter Student Grade (0-100):");
                grade = scanner.nextDouble();
                if (grade < 0 || grade > 100)
                    System.out.println("Error: Grade must be between 0 and 100!");
            }
            scanner.nextLine(); 
            students.add(new Student(name, grade));
        }

        GradeCalculator calc = new GradeCalculator(students);
        int d;

        do {
            System.out.println("\nSelect what you want:");
            System.out.println("1. Highest Grade");
            System.out.println("2. Lowest Grade");
            System.out.println("3. Average Grade");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Highest: " + calc.getHighest());
                    break;
                case 2:
                    System.out.println("Lowest: " + calc.getLowest());
                    break;
                case 3:
                    System.out.println("Average: " + calc.getAvg());
                    break;
                default:
                    System.out.println("Invalid input!");
                    break;
            }

            System.out.println("Press -1 to exit, any number to continue:");
            d = scanner.nextInt();
        } while (d != -1);

        scanner.close();
        System.out.println("Goodbye!");
    }
}