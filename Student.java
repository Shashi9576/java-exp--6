import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return String.format("Student{name='%s', marks=%.2f}", name, marks);
    }

    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Amit", 82),
            new Student("Bhavna", 65),
            new Student("Chetan", 91),
            new Student("Divya", 77),
            new Student("Esha", 70)
        );

        System.out.println("Students scoring above 75%, sorted by marks:");
        students.stream()
                .filter(s -> s.marks > 75)
                .sorted((s1, s2) -> Double.compare(s1.marks, s2.marks))
                .map(s -> s.name)
                .forEach(System.out::println);
    }
}
