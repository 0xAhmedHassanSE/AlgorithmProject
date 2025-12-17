package algorithmproject;

import javafx.beans.property.*;

public class Student implements Comparable<Student> {

    private final StringProperty nameProperty, performance;
    private final IntegerProperty gradeProperty, idProperty;
    private static String sort_by;
    private static int count = 0;
    private Integer grade, id;

    public Student(String name, int grade) {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100");
        }
        count++;
        id = count;
        this.grade = grade;
        idProperty = new SimpleIntegerProperty(count);
        nameProperty = new SimpleStringProperty(name);
        gradeProperty = new SimpleIntegerProperty(grade);
        performance = new SimpleStringProperty(determinePerformance(grade));
    }

    private String determinePerformance(Integer grade) {
        if (grade >= 90) {
            return "Excellent";
        } else if (grade >= 80) {
            return "Very Good";
        } else if (grade >= 70) {
            return "Good";
        } else if (grade >= 60) {
            return "Average";
        } else if (grade >= 50) {
            return "Poor";
        } else {
            return "Fail";
        }
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return nameProperty.getValueSafe();
    }

    public Integer getGrade() {
        return grade;
    }

    public IntegerProperty idProperty() {
        return idProperty;
    }

    public StringProperty nameProperty() {
        return nameProperty;
    }

    public IntegerProperty gradeProperty() {
        return gradeProperty;
    }

    public StringProperty performanceProperty() {
        return performance;
    }

    public static void setSortType(String sortBy) {
        sort_by = sortBy;
    }

    @Override
    public int compareTo(Student student) {
        switch (sort_by) {
            case "Name (A-Z)":
                return getName().compareToIgnoreCase(student.getName());
            case "Name (Z-A)":
                return student.getName().compareToIgnoreCase(getName());
            case "Grade (Ascending)":
                return grade.compareTo(student.getGrade());
            case "Grade (Descending)":
                return student.getGrade().compareTo(grade);
            case "ID (Ascending)":
                return id.compareTo(student.getId());
            default:
                return student.getId().compareTo(id);
        }
    }
}
