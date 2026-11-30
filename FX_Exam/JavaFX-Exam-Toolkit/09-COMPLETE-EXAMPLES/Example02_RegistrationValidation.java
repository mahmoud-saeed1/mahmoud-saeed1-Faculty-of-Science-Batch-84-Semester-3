package examples;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 * مثال 2: شاشة التسجيل والتحقق مع الراديو والتواريخ والـ Alert
 * مأخوذ ومطور مباشرة من كود سكشن 2 (fx2.txt)
 * المفاهيم: RadioButton, ToggleGroup, DatePicker, CheckBox, Alert (INFORMATION/ERROR), Form Validation
 */
public class Example02_RegistrationValidation extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. تعريف عناصر البيانات الأساسية
        Label emailLabel = new Label("Email:");
        TextField emailTextField = new TextField();
        
        Label passLabel = new Label("Password:");
        PasswordField passPasswordField = new PasswordField();
        
        // 2. عناصر تحديد الجنس بواسطة الراديو و ToggleGroup
        Label genderLabel = new Label("Gender:");
        RadioButton maleRadioButton = new RadioButton("male");
        RadioButton femaleRadioButton = new RadioButton("female");
        ToggleGroup toggleGroup = new ToggleGroup();
        maleRadioButton.setToggleGroup(toggleGroup);
        femaleRadioButton.setToggleGroup(toggleGroup);
        maleRadioButton.setSelected(true); // تحديد افتراضي
        
        // 3. منتقي التاريخ ومربع الموافقة
        Label datepickerLabel = new Label("Birth Date:");
        DatePicker datepicker = new DatePicker();
        datepicker.setPromptText("mm/dd/yy");
        
        CheckBox agreeCheckBox = new CheckBox("I Agree to terms...");
        
        // 4. زر التسجيل
        Button signinButton = new Button("Signin");
        
        // 5. تجهيز رسائل التنبيه (Alerts)
        Alert alertvalid = new Alert(Alert.AlertType.INFORMATION);
        alertvalid.setTitle("signin");
        alertvalid.setContentText("Valid");
        
        Alert inalertvalid = new Alert(Alert.AlertType.ERROR);
        inalertvalid.setTitle("signin");
        inalertvalid.setContentText("Invalid");
        
        // 6. تجهيز شبكة الـ GridPane
        GridPane gridpane = new GridPane();
        gridpane.setHgap(15);
        gridpane.setVgap(15);
        gridpane.setAlignment(Pos.CENTER);
        
        // 7. رص العناصر في الشبكة
        gridpane.add(emailLabel, 0, 0);
        gridpane.add(emailTextField, 1, 0);
        
        gridpane.add(passLabel, 0, 1);
        gridpane.add(passPasswordField, 1, 1);
        
        gridpane.add(genderLabel, 0, 2);
        gridpane.add(maleRadioButton, 1, 2);
        gridpane.add(femaleRadioButton, 2, 2);
        
        gridpane.add(datepickerLabel, 0, 3);
        gridpane.add(datepicker, 1, 3);
        
        gridpane.add(agreeCheckBox, 1, 4);
        gridpane.add(signinButton, 0, 5);
        
        // 8. منطق التحقق وعرض الـ Alert عند الضغط على الزر
        signinButton.setOnAction(e -> {
            // التحقق من الاسم والباسورد (nour & 123 كما جاءت في كود المعيد)
            if (emailTextField.getText().equals("nour") && passPasswordField.getText().equals("123")) {
                alertvalid.show();
            } else {
                inalertvalid.show();
            }
        });
        
        // 9. المشهد والمسرح
        Scene scene = new Scene(gridpane, 750, 500);
        primaryStage.setTitle("Registration & Validation - Section 2");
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
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 * مثال 2: شاشة التسجيل والتحقق مع الراديو والتواريخ والـ Alert
 * مأخوذ ومطور مباشرة من كود سكشن 2 (fx2.txt)
 * المفاهيم: RadioButton, ToggleGroup, DatePicker, CheckBox, Alert (INFORMATION/ERROR), Form Validation
 */
public class Example02_RegistrationValidation extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. تعريف عناصر البيانات الأساسية
        Label emailLabel = new Label("Email:");
        TextField emailTextField = new TextField();
        
        Label passLabel = new Label("Password:");
        PasswordField passPasswordField = new PasswordField();
        
        // 2. عناصر تحديد الجنس بواسطة الراديو و ToggleGroup
        Label genderLabel = new Label("Gender:");
        RadioButton maleRadioButton = new RadioButton("male");
        RadioButton femaleRadioButton = new RadioButton("female");
        ToggleGroup toggleGroup = new ToggleGroup();
        maleRadioButton.setToggleGroup(toggleGroup);
        femaleRadioButton.setToggleGroup(toggleGroup);
        maleRadioButton.setSelected(true); // تحديد افتراضي
        
        // 3. منتقي التاريخ ومربع الموافقة
        Label datepickerLabel = new Label("Birth Date:");
        DatePicker datepicker = new DatePicker();
        datepicker.setPromptText("mm/dd/yy");
        
        CheckBox agreeCheckBox = new CheckBox("I Agree to terms...");
        
        // 4. زر التسجيل
        Button signinButton = new Button("Signin");
        
        // 5. تجهيز رسائل التنبيه (Alerts)
        Alert alertvalid = new Alert(Alert.AlertType.INFORMATION);
        alertvalid.setTitle("signin");
        alertvalid.setContentText("Valid");
        
        Alert inalertvalid = new Alert(Alert.AlertType.ERROR);
        inalertvalid.setTitle("signin");
        inalertvalid.setContentText("Invalid");
        
        // 6. تجهيز شبكة الـ GridPane
        GridPane gridpane = new GridPane();
        gridpane.setHgap(15);
        gridpane.setVgap(15);
        gridpane.setAlignment(Pos.CENTER);
        
        // 7. رص العناصر في الشبكة
        gridpane.add(emailLabel, 0, 0);
        gridpane.add(emailTextField, 1, 0);
        
        gridpane.add(passLabel, 0, 1);
        gridpane.add(passPasswordField, 1, 1);
        
        gridpane.add(genderLabel, 0, 2);
        gridpane.add(maleRadioButton, 1, 2);
        gridpane.add(femaleRadioButton, 2, 2);
        
        gridpane.add(datepickerLabel, 0, 3);
        gridpane.add(datepicker, 1, 3);
        
        gridpane.add(agreeCheckBox, 1, 4);
        gridpane.add(signinButton, 0, 5);
        
        // 8. منطق التحقق وعرض الـ Alert عند الضغط على الزر
        signinButton.setOnAction(e -> {
            if (emailTextField.getText().equals("nour") && passPasswordField.getText().equals("123")) {
                alertvalid.show();
            } else {
                inalertvalid.show();
            }
        });
        
        // 9. المشهد والمسرح
        Scene scene = new Scene(gridpane, 750, 500);
        primaryStage.setTitle("Registration & Validation - Section 2");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

