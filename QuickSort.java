package algorithmproject;

import java.util.ArrayList;

public class QuickSort {

    public static void sort(ArrayList<Student> students) {
        long time1 = System.currentTimeMillis();
        quickSort(students, 0, students.size() - 1);
        long time2 = System.currentTimeMillis();
        long time = time2 - time1;
        System.out.println("Time taken in QuickSort equals " + time + " ms");
    }

    private static void quickSort(ArrayList<Student> students, int low, int high) {
        if (low < high) {
            int pi = partition(students, low, high);
            quickSort(students, low, pi - 1);
            quickSort(students, pi + 1, high);
        }
    }

    private static int partition(ArrayList<Student> students, int low, int high) {
        Student pivot = students.get(high);
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (students.get(j).compareTo(pivot) <= 0) {
                i++;
                swap(students, i, j);
            }
        }
        swap(students, i + 1, high);
        return i + 1;
    }

    private static void swap(ArrayList<Student> students, int i, int j) {
        Student temp = students.get(i);
        students.set(i, students.get(j));
        students.set(j, temp);
    }
}
