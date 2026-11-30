package examples;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 * مثال 4: نظام درجات الطلاب الشامل (Exam Preparation Master Example)
 * يدمج مفاهيم السكاشن الثلاثة معاً:
 * - شبكة GridPane ومسافات ومحاذاة
 * - حقول إدخال ونصوص
 * - أزرار راديو (انتظام / انتساب) ومربع اختيار الحضور
 * - حساب المجموع والنسبة المئوية والتقدير
 * - نوافذ التنبيهات (Alert) عند إدخال درجات خاطئة أو نجاح الطالب
 * - تفريغ الحقول وقفل حقول النتيجة (setEditable false)
 */
public class Example04_StudentGradeSystem extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. بيانات الطالب
        Label studentNameLabel = new Label("Student Name:");
        TextField studentNameField = new TextField();
        
        Label midScoreLabel = new Label("Midterm Score (max 50):");
        TextField midScoreField = new TextField();
        
        Label finalScoreLabel = new Label("Final Score (max 50):");
        TextField finalScoreField = new TextField();
        
        // 2. حالة القيد
        Label regLabel = new Label("Study Mode:");
        RadioButton regularRadio = new RadioButton("Regular");
        RadioButton externalRadio = new RadioButton("External");
        ToggleGroup regGroup = new ToggleGroup();
        regularRadio.setToggleGroup(regGroup);
        externalRadio.setToggleGroup(regGroup);
        regularRadio.setSelected(true);
        
        CheckBox practicalAttended = new CheckBox("Attended All Labs");
        practicalAttended.setSelected(true);
        
        // 3. أزرار التحكم
        Button calcButton = new Button("Calculate Grade");
        Button clearButton = new Button("Clear Form");
        
        // 4. حقول النتائج
        Label totalLabel = new Label("Total Score:");
        TextField totalField = new TextField();
        totalField.setEditable(false); // ممنوع الكتابة فيه يدوياً
        
        Label gradeLabel = new Label("Status:");
        Label gradeResultLabel = new Label("?");
        
        // 5. التنبيهات
        Alert errorAlert = new Alert(Alert.AlertType.ERROR);
        errorAlert.setTitle("Score Error");
        errorAlert.setContentText("Please enter valid scores between 0 and 50!");
        
        Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
        successAlert.setTitle("Result Evaluated");
        
        // 6. تجهيز الشبكة
        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(12);
        grid.setAlignment(Pos.CENTER);
        
        // 7. رص العناصر في الشبكة
        grid.add(studentNameLabel, 0, 0);
        grid.add(studentNameField, 1, 0);
        
        grid.add(midScoreLabel, 0, 1);
        grid.add(midScoreField, 1, 1);
        
        grid.add(finalScoreLabel, 0, 2);
        grid.add(finalScoreField, 1, 2);
        
        grid.add(regLabel, 0, 3);
        grid.add(regularRadio, 1, 3);
        grid.add(externalRadio, 2, 3);
        
        grid.add(practicalAttended, 1, 4);
        
        grid.add(calcButton, 0, 5);
        grid.add(clearButton, 1, 5);
        
        grid.add(totalLabel, 0, 6);
        grid.add(totalField, 1, 6);
        
        grid.add(gradeLabel, 0, 7);
        grid.add(gradeResultLabel, 1, 7);
        
        // 8. الأحداث والحسابات
        calcButton.setOnAction(e -> {
            try {
                int mid = Integer.parseInt(midScoreField.getText());
                int fin = Integer.parseInt(finalScoreField.getText());
                
                // فحص الحدود
                if (mid < 0 || mid > 50 || fin < 0 || fin > 50) {
                    errorAlert.show();
                    return;
                }
                
                int total = mid + fin;
                totalField.setText(total + " / 100");
                
                if (total >= 50) {
                    gradeResultLabel.setText("PASSED (ناجح)");
                    successAlert.setContentText("Congratulations " + studentNameField.getText() + "! You passed with " + total + "%.");
                    successAlert.show();
                } else {
                    gradeResultLabel.setText("FAILED (راسب)");
                }
            } catch (NumberFormatException ex) {
                errorAlert.setContentText("Please enter numeric values only!");
                errorAlert.show();
            }
        });
        
        clearButton.setOnAction(e -> {
            studentNameField.clear();
            midScoreField.clear();
            finalScoreField.clear();
            totalField.clear();
            gradeResultLabel.setText("?");
        });
        
        // 9. النافذة والمشهد
        Scene scene = new Scene(grid, 750, 550);
        primaryStage.setTitle("Student Grading System - Comprehensive Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
package examples;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 * مثال 4: نظام درجات الطلاب الشامل (Exam Preparation Master Example)
 * يدمج مفاهيم السكاشن الثلاثة معاً:
 * - شبكة GridPane ومسافات ومحاذاة
 * - حقول إدخال ونصوص
 * - أزرار راديو (انتظام / انتساب) ومربع اختيار الحضور
 * - حساب المجموع والنسبة المئوية والتقدير
 * - نوافذ التنبيهات (Alert) عند إدخال درجات خاطئة أو نجاح الطالب
 * - تفريغ الحقول وقفل حقول النتيجة (setEditable false)
 */
public class Example04_StudentGradeSystem extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. بيانات الطالب
        Label studentNameLabel = new Label("Student Name:");
        TextField studentNameField = new TextField();
        
        Label midScoreLabel = new Label("Midterm Score (max 50):");
        TextField midScoreField = new TextField();
        
        Label finalScoreLabel = new Label("Final Score (max 50):");
        TextField finalScoreField = new TextField();
        
        // 2. حالة القيد
        Label regLabel = new Label("Study Mode:");
        RadioButton regularRadio = new RadioButton("Regular");
        RadioButton externalRadio = new RadioButton("External");
        ToggleGroup regGroup = new ToggleGroup();
        regularRadio.setToggleGroup(regGroup);
        externalRadio.setToggleGroup(regGroup);
        regularRadio.setSelected(true);
        
        CheckBox practicalAttended = new CheckBox("Attended All Labs");
        practicalAttended.setSelected(true);
        
        // 3. أزرار التحكم
        Button calcButton = new Button("Calculate Grade");
        Button clearButton = new Button("Clear Form");
        
        // 4. حقول النتائج
        Label totalLabel = new Label("Total Score:");
        TextField totalField = new TextField();
        totalField.setEditable(false);
        
        Label gradeLabel = new Label("Status:");
        Label gradeResultLabel = new Label("?");
        
        // 5. التنبيهات
        Alert errorAlert = new Alert(Alert.AlertType.ERROR);
        errorAlert.setTitle("Score Error");
        errorAlert.setContentText("Please enter valid scores between 0 and 50!");
        
        Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
        successAlert.setTitle("Result Evaluated");
        
        // 6. تجهيز الشبكة
        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(12);
        grid.setAlignment(Pos.CENTER);
        
        // 7. رص العناصر في الشبكة
        grid.add(studentNameLabel, 0, 0);
        grid.add(studentNameField, 1, 0);
        
        grid.add(midScoreLabel, 0, 1);
        grid.add(midScoreField, 1, 1);
        
        grid.add(finalScoreLabel, 0, 2);
        grid.add(finalScoreField, 1, 2);
        
        grid.add(regLabel, 0, 3);
        grid.add(regularRadio, 1, 3);
        grid.add(externalRadio, 2, 3);
        
        grid.add(practicalAttended, 1, 4);
        
        grid.add(calcButton, 0, 5);
        grid.add(clearButton, 1, 5);
        
        grid.add(totalLabel, 0, 6);
        grid.add(totalField, 1, 6);
        
        grid.add(gradeLabel, 0, 7);
        grid.add(gradeResultLabel, 1, 7);
        
        // 8. الأحداث والحسابات
        calcButton.setOnAction(e -> {
            try {
                int mid = Integer.parseInt(midScoreField.getText());
                int fin = Integer.parseInt(finalScoreField.getText());
                
                if (mid < 0 || mid > 50 || fin < 0 || fin > 50) {
                    errorAlert.show();
                    return;
                }
                
                int total = mid + fin;
                totalField.setText(total + " / 100");
                
                if (total >= 50) {
                    gradeResultLabel.setText("PASSED (ناجح)");
                    successAlert.setContentText("Congratulations " + studentNameField.getText() + "! You passed with " + total + "%.");
                    successAlert.show();
                } else {
                    gradeResultLabel.setText("FAILED (راسب)");
                }
            } catch (NumberFormatException ex) {
                errorAlert.setContentText("Please enter numeric values only!");
                errorAlert.show();
            }
        });
        
        clearButton.setOnAction(e -> {
            studentNameField.clear();
            midScoreField.clear();
            finalScoreField.clear();
            totalField.clear();
            gradeResultLabel.setText("?");
        });
        
        // 9. النافذة والمشهد
        Scene scene = new Scene(grid, 750, 550);
        primaryStage.setTitle("Student Grading System - Comprehensive Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

