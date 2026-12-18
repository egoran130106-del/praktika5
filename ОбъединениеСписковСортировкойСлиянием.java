import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ОбъединениеСписковСортировкойСлиянием {
    static class Student {
        final int idNumber;
        final String name;

        Student(int idNumber, String name) {
            this.idNumber = idNumber;
            this.name = name;
        }
    }

    static List<Student> mergeLists(List<Student> first, List<Student> second) {
        return merge(mergeSort(first), mergeSort(second));
    }

    private static List<Student> mergeSort(List<Student> students) {
        if (students.size() <= 1) {
            return students;
        }

        int middle = students.size() / 2;
        List<Student> left = mergeSort(students.subList(0, middle));
        List<Student> right = mergeSort(students.subList(middle, students.size()));
        return merge(left, right);
    }

    private static List<Student> merge(List<Student> left, List<Student> right) {
        List<Student> result = new ArrayList<>(left.size() + right.size());
        int i = 0;
        int j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).idNumber <= right.get(j).idNumber) {
                result.add(left.get(i));
                i++;
            } else {
                result.add(right.get(j));
                j++;
            }
        }

        result.addAll(left.subList(i, left.size()));
        result.addAll(right.subList(j, right.size()));
        return result;
    }

    public static void main(String[] args) {
        List<Student> first = Arrays.asList(
            new Student(105, "Анна"),
            new Student(101, "Иван"),
            new Student(103, "Мария")
        );
        List<Student> second = Arrays.asList(
            new Student(104, "Павел"),
            new Student(102, "Ольга")
        );

        for (Student student : mergeLists(first, second)) {
            System.out.println(student.idNumber + " " + student.name);
        }
    }
}
