package algorithmproject;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.Collections;

public class MainClass extends Application {

    private final TableView<Student> tableView = new TableView<>();
    private final ObservableList<Student> students = FXCollections.observableArrayList();
    private final ComboBox<String> sortListCombo = new ComboBox<>();
    private final ComboBox<String> sortTypeCombo = new ComboBox<>();
    private BarChart<String, Number> chart;
    private final int numOfStudents = 10000;

    @Override
    public void start(Stage stage) {
        stage.setTitle("📊 Student Grade Analysis System");

        initializeTable();
        VBox inputGrid = createInputSection();
        HBox controls = createControlBox();
        initializeChart();

        VBox root = new VBox(15, inputGrid, tableView, controls, chart);
        root.setStyle("-fx-background-color: #dad6d6;");
        root.setPadding(new Insets(20));
        stage.setScene(new Scene(root, 1080, 650));

        stage.show();

    }

    private void initializeTable() {
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Student, Number> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(c -> c.getValue().idProperty());

        TableColumn<Student, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(c -> c.getValue().nameProperty());

        TableColumn<Student, Number> gradeCol = new TableColumn<>("Grade");
        gradeCol.setCellValueFactory(c -> c.getValue().gradeProperty());

        TableColumn<Student, String> performanceCol = new TableColumn<>("Performance");
        performanceCol.setCellValueFactory(c -> c.getValue().performanceProperty());

        tableView.getColumns().addAll(idCol, nameCol, gradeCol, performanceCol);
        tableView.setItems(students);
    }

    private VBox createInputSection() {
        TextField nameField = new TextField();
        nameField.setPromptText("Enter student name");
        TextField gradeField = new TextField();
        gradeField.setPromptText("Enter grade (0-100)");
        Button addBtn = new Button("➕ Add Student");

        addBtn.setOnAction(e -> handleAddStudent(nameField, gradeField));
        nameField.setOnAction(e -> handleAddStudent(nameField, gradeField));
        gradeField.setOnAction(e -> handleAddStudent(nameField, gradeField));

        HBox inputs = new HBox(10, new Label("Name:"), nameField, new Label("Grade:"), gradeField, addBtn);
        inputs.setAlignment(Pos.CENTER);
        inputs.setPadding(new Insets(10));

        VBox box = new VBox(inputs);
        box.setStyle("-fx-background-color: #ffffff; -fx-border-color: #dcdcdc; -fx-border-radius: 8px; -fx-background-radius: 8px;");
        box.setPadding(new Insets(10));
        return box;
    }

    private HBox createControlBox() {
        sortListCombo.getItems().addAll("Name (A-Z)", "Name (Z-A)", "Grade (Ascending)",
                "Grade (Descending)", "ID (Ascending)", "ID (Descending)");
        sortListCombo.setValue("Name (A-Z)");

        sortTypeCombo.getItems().addAll("QuickSort", "MergeSort", "RadixSort");
        sortTypeCombo.setValue("QuickSort");

        Button sortBtn = new Button("🔃 Sort");
        sortBtn.setOnAction(e -> sortStudents());

        Button reportBtn = new Button("📋 Generate Report");
        reportBtn.setOnAction(e -> showReport());

        Button genrateNamesBtn = new Button("Generate Random Students");
        genrateNamesBtn.setOnAction(e -> genrateNames());

        HBox controlBox = new HBox(15,
                new Label("Sort by:"), sortListCombo,
                new Label("Sort Type:"), sortTypeCombo,
                sortBtn, reportBtn, genrateNamesBtn
        );
        controlBox.setAlignment(Pos.CENTER_LEFT);
        controlBox.setPadding(new Insets(10));
        return controlBox;
    }

    private void initializeChart() {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        chart = new BarChart<>(xAxis, yAxis);
        chart.setTitle("Grade Distribution");
        chart.setLegendVisible(false);
        chart.setCategoryGap(15);
        chart.setBarGap(5);
        updateChart();
    }

    private void handleAddStudent(TextField nameField, TextField gradeField) {
        try {
            String name = nameField.getText().trim();
            String gradeText = gradeField.getText().trim();

            if (name.isEmpty() || !name.matches("[a-zA-Z\\s]+")) {
                throw new IllegalArgumentException("Invalid name input!");
            }
            int grade = Integer.parseInt(gradeText);
            if (grade < 0 || grade > 100) {
                throw new IllegalArgumentException("Grade must be between 0 and 100!");
            }

            students.add(new Student(name, grade));
            nameField.clear();
            gradeField.clear();
            nameField.requestFocus();
            updateChart();

        } catch (NumberFormatException ex) {
            showAlert("Input Error", "Grade must be a number.");
        } catch (IllegalArgumentException ex) {
            showAlert("Input Error", ex.getMessage());
        }
    }

    private void sortStudents() {
        String sortType = sortListCombo.getValue();
        Student.setSortType(sortType);
        ArrayList<Student> tempStudentsList = new ArrayList<>(students);
        tempStudentsList.trimToSize();

        switch (sortTypeCombo.getValue()) {
            case "QuickSort":
                QuickSort.sort(tempStudentsList);
                break;
            case "MergeSort":
                MergeSort.sort(tempStudentsList);
                break;
            case "RadixSort":
                if (sortType.contains("Name") || sortType.contains("Descending")) {
                    Collections.sort(tempStudentsList);
                } else {
                    RadixSort.sort(tempStudentsList, sortType);
                }
                break;
        }
        students.setAll(tempStudentsList);
    }

    private void showReport() {
        String report = String.format("Mean: %.2f\nMedian: %.2f\nMode: %s",
                ReportClass.calculateMean(students),
                ReportClass.calculateMedian(students),
                ReportClass.calculateMode(students));
        showAlert("Grade Report", report);
    }

    private void genrateNames() {
        String[] firstNames = StudentNames.firstNames.clone();
        String[] lastNames = StudentNames.lastNames.clone();
        int firstNamesNumber = firstNames.length;
        int lastNamesNumber = lastNames.length;
        for (int i = 0; i < numOfStudents; i++) {
            String name = firstNames[(int) (Math.random() * firstNamesNumber)] + " " + lastNames[(int) (Math.random() * lastNamesNumber)];
            int grade = (int) (Math.random() * (100 - 41) + 40);
            Student s = new Student(name, grade);
            students.add(s);
        }
        updateChart();

    }

    private void updateChart() {
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        int[] ranges = {0, 50, 60, 70, 80, 90};
        for (int i = 0; i < ranges.length; i++) {
            int lower = ranges[i];
            int upper = (i == ranges.length - 1) ? 100 : ranges[i + 1] - 1;
            long count = students.stream().filter(s -> s.getGrade() >= lower && s.getGrade() <= upper).count();
            series.getData().add(new XYChart.Data<>(lower + "-" + upper, count));
        }
        chart.getData().setAll(series);
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
