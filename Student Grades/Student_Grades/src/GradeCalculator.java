import java.util.ArrayList;

public class GradeCalculator {
    private ArrayList<Student> students;

    public GradeCalculator(ArrayList<Student> students) {
        this.students = students;
    }

    public double getHighest() {
        double highest = students.get(0).getGrade();
        for (Student s : students) {
            if (s.getGrade() > highest)
                highest = s.getGrade();
        }
        return highest;
    }

    public double getLowest() {
        double lowest = students.get(0).getGrade();
        for (Student s : students) {
            if (s.getGrade() < lowest)
                lowest = s.getGrade();
        }
        return lowest;
    }

    public double getAvg() {
        double total = 0;
        for (Student s : students)
            total += s.getGrade();
        return total / students.size();
    }
}