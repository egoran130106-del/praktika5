import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortingStudentsByGPA implements Comparator<SortingStudentsByGPA.Student> {
    static class Student {
        final String name;
        final double gpa;

        Student(String name, double gpa) {
            this.name = name;
            this.gpa = gpa;
        }
    }

    @Override
    public int compare(Student first, Student second) {
        return Double.compare(second.gpa, first.gpa);
    }

    void quickSort(List<Student> students) {
        quickSort(students, 0, students.size() - 1);
    }

    private void quickSort(List<Student> students, int left, int right) {
        if (left >= right) {
            return;
        }

        Student pivot = students.get(left + (right - left) / 2);
        int i = left;
        int j = right;

        while (i <= j) {
            while (compare(students.get(i), pivot) < 0) {
                i++;
            }
            while (compare(students.get(j), pivot) > 0) {
                j--;
            }
            if (i <= j) {
                Collections.swap(students, i, j);
                i++;
                j--;
            }
        }

        quickSort(students, left, j);
        quickSort(students, i, right);
    }

    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Анна", 4.7),
            new Student("Иван", 3.9),
            new Student("Мария", 4.9),
            new Student("Павел", 4.2)
        );

        new SortingStudentsByGPA().quickSort(students);

        for (Student student : students) {
            System.out.println(student.name + " " + student.gpa);
        }
    }
}
