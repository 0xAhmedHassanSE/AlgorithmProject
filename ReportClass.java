package algorithmproject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class ReportClass {

    public static double calculateMean(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return 0;
        }

        int total = 0;
        for (Student student : students) {
            total += student.getGrade();
        }

        return (double) total / students.size();
    }

    public static double calculateMedian(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return 0;
        }

        ArrayList<Integer> grades = new ArrayList<>();
        for (Student student : students) {
            grades.add(student.getGrade());
        }
        Collections.sort(grades);

        int size = grades.size();
        if (size % 2 == 0) {

            int mid1 = grades.get(size / 2 - 1);
            int mid2 = grades.get(size / 2);
            return (mid1 + mid2) / 2.0;
        } else {

            return grades.get(size / 2);
        }
    }

    public static ArrayList<Integer> calculateMode(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return new ArrayList<>();
        }

        HashMap<Integer, Integer> frequencyMap = new HashMap<>();

        for (Student student : students) {
            int grade = student.getGrade();
            frequencyMap.put(grade, frequencyMap.getOrDefault(grade, 0) + 1);
        }

        int maxFrequency = Collections.max(frequencyMap.values());

        ArrayList<Integer> modes = new ArrayList<>();
        for (HashMap.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() == maxFrequency) {
                modes.add(entry.getKey());
            }
        }

        return modes;
    }
}
