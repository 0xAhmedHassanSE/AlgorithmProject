package algorithmproject;

import java.util.ArrayList;

public class RadixSort {

    public static void sort(ArrayList<Student> students, String type) {
        long time1 = System.currentTimeMillis();
        if (students.isEmpty()) {
            System.out.println("Time is taken by RadixSort equals 0 ms ");
            return;
        }
        int max = Integer.MIN_VALUE;
        if (type.contains("Grade")) {
            for (Student student : students) {
                if (student.getGrade() > max) {
                    max = student.getGrade();
                }
            }
            for (int pos = 1; max / pos > 0; pos *= 10) {
                countingSortForGrades(students, pos);
            }
        } else {
            for (Student student : students) {
                if (student.getId() > max) {
                    max = student.getId();
                }
            }
            for (int pos = 1; max / pos > 0; pos *= 10) {
                countingSortForID(students, pos);
            }
        }

        long time2 = System.currentTimeMillis();
        long time = time2 - time1;
        System.out.println("Time is taken by RadixSort equals " + time + " ms");

    }

    private static void countingSortForGrades(ArrayList<Student> students, int exp) {
        int n = students.size();
        Student[] output = new Student[n];
        int[] count = new int[10];

        for (Student s : students) {
            count[(s.getGrade() / exp) % 10]++;
        }
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }
        for (int i = n - 1; i >= 0; i--) {
            Student s = students.get(i);
            int index = (s.getGrade() / exp) % 10;
            output[count[index] - 1] = s;
            count[index]--;
        }
        for (int i = 0; i < n; i++) {
            students.set(i, output[i]);
        }

    }

    private static void countingSortForID(ArrayList<Student> students, int exp) {
        int n = students.size();
        Student[] output = new Student[n];
        int[] count = new int[10];

        for (Student s : students) {
            count[(s.getId() / exp) % 10]++;
        }
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }
        for (int i = n - 1; i >= 0; i--) {
            Student s = students.get(i);
            int index = (s.getId() / exp) % 10;
            output[count[index] - 1] = s;
            count[index]--;
        }
        for (int i = 0; i < n; i++) {
            students.set(i, output[i]);
        }
    }
}
