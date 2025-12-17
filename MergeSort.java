package algorithmproject;

import java.util.ArrayList;

public class MergeSort {

    public static void sort(ArrayList<Student> students) {
        long time1 = System.currentTimeMillis();
        mergesort(students);
        long time2 = System.currentTimeMillis();
        long time = time2 - time1;
        System.out.println("Time taken in MergerSort equals " + time + " ms");
    }

    public static void mergesort(ArrayList<Student> students) {

        if (students.size() > 1) {
            int mid = students.size() / 2;
            ArrayList<Student> left = new ArrayList<>(students.subList(0, mid));
            ArrayList<Student> right = new ArrayList<>(students.subList(mid, students.size()));

            mergesort(left);
            mergesort(right);
            merge(students, left, right);
        }

    }

    private static void merge(ArrayList<Student> students, ArrayList<Student> left, ArrayList<Student> right) {
        int i = 0, j = 0, k = 0;
        while (i < left.size() && j < right.size()) {
            if (left.get(i).compareTo(right.get(j)) <= 0) {
                students.set(k++, left.get(i++));
            } else {
                students.set(k++, right.get(j++));
            }
        }
        while (i < left.size()) {
            students.set(k++, left.get(i++));
        }
        while (j < right.size()) {
            students.set(k++, right.get(j++));
        }
    }
}
