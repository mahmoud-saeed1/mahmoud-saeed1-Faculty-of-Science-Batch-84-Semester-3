package examples;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 * مثال 1: تطبيق تسجيل الدخول ومسح الشاشة وقفل التعديل
 * مأخوذ ومطور مباشرة من كود سكشن 1 (fx1.txt)
 * المفاهيم: GridPane, Labels, TextFields, PasswordField, Buttons, Lambda events, clear, setEditable(false)
 */
public class Example01_LoginForm extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. تعريف النصوص الثابتة لعناوين الحقول
        Label nameLabel = new Label("Name:");
        Label passwordLabel = new Label("Password:");
        
        // 2. تعريف حقول الإدخال
        TextField nameTextField = new TextField();
        PasswordField passwordField = new PasswordField();
        TextField resultTextField = new TextField();
        
        // 3. تعريف أزرار التحكم
        Button submitButton = new Button("Submit");
        Button clearButton = new Button("Clear");
        
        // 4. إنشاء وضبط شبكة الـ GridPane
        GridPane gridpane = new GridPane();
        gridpane.setHgap(15);
        gridpane.setVgap(15);
        gridpane.setAlignment(Pos.CENTER);
        
        // 5. رص العناصر داخل الشبكة (العمود، الصف)
        gridpane.add(nameLabel, 0, 0);
        gridpane.add(nameTextField, 1, 0);
        
        gridpane.add(passwordLabel, 0, 1);
        gridpane.add(passwordField, 1, 1);
        
        gridpane.add(submitButton, 0, 2);
        gridpane.add(clearButton, 1, 2);
        
        gridpane.add(resultTextField, 1, 3);
        
        // 6. ربط الأحداث بالأزرار
        submitButton.setOnAction(e -> {
            String name = nameTextField.getText();
            resultTextField.setText("welcome " + name);
            resultTextField.setEditable(false); // قفل الحقل لمنع تعديله يدوياً
        });
        
        clearButton.setOnAction(e -> {
            nameTextField.clear();
            passwordField.clear();
            resultTextField.clear();
        });
        
        // 7. إعداد المشهد والمسرح وإظهار النافذة
        Scene scene = new Scene(gridpane, 700, 500);
        primaryStage.setTitle("LoginForm - Section 1");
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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 * مثال 1: تطبيق تسجيل الدخول ومسح الشاشة وقفل التعديل
 * مأخوذ ومطور مباشرة من كود سكشن 1 (fx1.txt)
 * المفاهيم: GridPane, Labels, TextFields, PasswordField, Buttons, Lambda events, clear, setEditable(false)
 */
public class Example01_LoginForm extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. تعريف النصوص الثابتة لعناوين الحقول
        Label nameLabel = new Label("Name:");
        Label passwordLabel = new Label("Password:");
        
        // 2. تعريف حقول الإدخال
        TextField nameTextField = new TextField();
        PasswordField passwordField = new PasswordField();
        TextField resultTextField = new TextField();
        
        // 3. تعريف أزرار التحكم
        Button submitButton = new Button("Submit");
        Button clearButton = new Button("Clear");
        
        // 4. إنشاء وضبط شبكة الـ GridPane
        GridPane gridpane = new GridPane();
        gridpane.setHgap(15);
        gridpane.setVgap(15);
        gridpane.setAlignment(Pos.CENTER);
        
        // 5. رص العناصر داخل الشبكة (العمود، الصف)
        gridpane.add(nameLabel, 0, 0);
        gridpane.add(nameTextField, 1, 0);
        
        gridpane.add(passwordLabel, 0, 1);
        gridpane.add(passwordField, 1, 1);
        
        gridpane.add(submitButton, 0, 2);
        gridpane.add(clearButton, 1, 2);
        
        gridpane.add(resultTextField, 1, 3);
        
        // 6. ربط الأحداث بالأزرار
        submitButton.setOnAction(e -> {
            String name = nameTextField.getText();
            resultTextField.setText("welcome " + name);
            resultTextField.setEditable(false); // قفل الحقل لمنع تعديله يدوياً
        });
        
        clearButton.setOnAction(e -> {
            nameTextField.clear();
            passwordField.clear();
            resultTextField.clear();
        });
        
        // 7. إعداد المشهد والمسرح وإظهار النافذة
        Scene scene = new Scene(gridpane, 700, 500);
        primaryStage.setTitle("LoginForm - Section 1");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

