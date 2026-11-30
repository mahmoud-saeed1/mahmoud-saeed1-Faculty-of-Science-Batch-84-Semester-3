package examples;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * مثال 3: حاسبة الأشكال الهندسية مع التخطيطات المدمجة
 * مأخوذ ومطور مباشرة من كود سكشن 3 (fx3.txt)
 * المفاهيم: GridPane with Colspan, VBox, FlowPane, Insets.EMPTY, Integer.parseInt, Math.PI, calculations
 */
public class Example03_GeometryCalculator extends Application {

    @Override
    public void start(Stage primaryStage) {
        // ==========================================
        // 1. قسم المستطيل (Rectangle Calculation)
        // ==========================================
        Label rect = new Label("Rectangle calculation");
        Label width = new Label("width");
        Label hfield = new Label("Hieght");
        Label rectarearesult = new Label("?");
        Label parimeterresult = new Label("?");
        
        TextField widthField = new TextField();
        TextField hField = new TextField();
        
        Button RAB = new Button("Area");
        Button RPB = new Button("parimeter");
        
        GridPane gridpane = new GridPane();
        gridpane.add(rect, 0, 0, 2, 1); // دمج عمودين للعنوان
        gridpane.add(width, 0, 1);
        gridpane.add(widthField, 1, 1);
        gridpane.add(hfield, 0, 2);
        gridpane.add(hField, 1, 2);
        gridpane.add(RAB, 0, 3);
        gridpane.add(RPB, 1, 3);
        gridpane.add(rectarearesult, 0, 4);
        gridpane.add(parimeterresult, 1, 4);
        gridpane.setAlignment(Pos.CENTER);
        gridpane.setVgap(10);
        gridpane.setHgap(10);
        gridpane.setPadding(Insets.EMPTY);
        
        RAB.setOnAction(event -> {
            int w = Integer.parseInt(widthField.getText());
            int h = Integer.parseInt(hField.getText());
            int RA = h * w;
            rectarearesult.setText(RA + "");
        });
        
        RPB.setOnAction(event -> {
            int w = Integer.parseInt(widthField.getText());
            int h = Integer.parseInt(hField.getText());
            int RP = (w + h) * 2; // محيط المستطيل
            parimeterresult.setText(RP + "");
        });

        // ==========================================
        // 2. قسم الدائرة (Circle Calculation)
        // ==========================================
        Label circle = new Label("circle calculation");
        Label redius = new Label("redius");
        Label arearesult = new Label("?");
        Label perimeterresult = new Label("?");
        
        TextField r = new TextField();
        Button AB = new Button("Area");
        Button PB = new Button("Parimeter");
        
        AB.setOnAction(event -> {
            int R = Integer.parseInt(r.getText());
            double CA = Math.PI * R * R;
            arearesult.setText(String.format("%.2f", CA));
        });
        
        PB.setOnAction(event -> {
            int R = Integer.parseInt(r.getText());
            double CP = 2 * Math.PI * R;
            perimeterresult.setText(String.format("%.2f", CP));
        });
        
        GridPane c = new GridPane();
        c.add(circle, 0, 0, 2, 1);
        c.add(redius, 0, 1);
        c.add(r, 1, 1);
        c.add(AB, 0, 2);
        c.add(PB, 1, 2);
        c.add(arearesult, 0, 3);
        c.add(perimeterresult, 1, 3);
        c.setVgap(10);
        c.setHgap(10);
        c.setPadding(Insets.EMPTY);

        // ==========================================
        // 3. قسم المربع (Square Calculation)
        // ==========================================
        Label S = new Label("Square calculation");
        Label square = new Label("Side");
        TextField squarefield = new TextField();
        Button SAB = new Button("Area");
        Button SPB = new Button("parimeter");
        Label ar = new Label("?");
        Label pr = new Label("?");
        
        SAB.setOnAction(event -> {
            int s = Integer.parseInt(squarefield.getText());
            int SA = s * s;
            ar.setText(SA + "");
        });
        
        SPB.setOnAction(event -> {
            int s = Integer.parseInt(squarefield.getText());
            int SP = 4 * s;
            pr.setText(SP + "");
        });
        
        GridPane sq = new GridPane();
        sq.add(S, 0, 0, 2, 1);
        sq.add(square, 0, 1);
        sq.add(squarefield, 1, 1);
        sq.add(SAB, 0, 2);
        sq.add(SPB, 1, 2);
        sq.add(ar, 0, 3);
        sq.add(pr, 1, 3);
        sq.setAlignment(Pos.CENTER);
        sq.setVgap(10);
        sq.setHgap(10);
        sq.setPadding(Insets.EMPTY);

        // ==========================================
        // 4. دمج التخطيطات: VBox ثم FlowPane
        // ==========================================
        VBox vbox = new VBox(c, sq); // تجميع الدائرة والمربع رأسياً
        vbox.setPadding(Insets.EMPTY);
        vbox.setSpacing(20);
        
        FlowPane flow = new FlowPane(gridpane, vbox); // تجميع المستطيل بجوار الـ VBox
        flow.setHgap(30);
        flow.setAlignment(Pos.CENTER);

        // 5. المشهد والمسرح
        Scene scene = new Scene(flow, 900, 600);
        primaryStage.setTitle("Geometry Calculator - Section 3");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
package examples;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * مثال 3: حاسبة الأشكال الهندسية مع التخطيطات المدمجة
 * مأخوذ ومطور مباشرة من كود سكشن 3 (fx3.txt)
 * المفاهيم: GridPane with Colspan, VBox, FlowPane, Insets.EMPTY, Integer.parseInt, Math.PI, calculations
 */
public class Example03_GeometryCalculator extends Application {

    @Override
    public void start(Stage primaryStage) {
        // ==========================================
        // 1. قسم المستطيل (Rectangle Calculation)
        // ==========================================
        Label rect = new Label("Rectangle calculation");
        Label width = new Label("width");
        Label hfield = new Label("Hieght");
        Label rectarearesult = new Label("?");
        Label parimeterresult = new Label("?");
        
        TextField widthField = new TextField();
        TextField hField = new TextField();
        
        Button RAB = new Button("Area");
        Button RPB = new Button("parimeter");
        
        GridPane gridpane = new GridPane();
        gridpane.add(rect, 0, 0, 2, 1); // دمج عمودين للعنوان
        gridpane.add(width, 0, 1);
        gridpane.add(widthField, 1, 1);
        gridpane.add(hfield, 0, 2);
        gridpane.add(hField, 1, 2);
        gridpane.add(RAB, 0, 3);
        gridpane.add(RPB, 1, 3);
        gridpane.add(rectarearesult, 0, 4);
        gridpane.add(parimeterresult, 1, 4);
        gridpane.setAlignment(Pos.CENTER);
        gridpane.setVgap(10);
        gridpane.setHgap(10);
        gridpane.setPadding(Insets.EMPTY);
        
        RAB.setOnAction(event -> {
            int w = Integer.parseInt(widthField.getText());
            int h = Integer.parseInt(hField.getText());
            int RA = h * w;
            rectarearesult.setText(RA + "");
        });
        
        RPB.setOnAction(event -> {
            int w = Integer.parseInt(widthField.getText());
            int h = Integer.parseInt(hField.getText());
            int RP = (w + h) * 2;
            parimeterresult.setText(RP + "");
        });

        // ==========================================
        // 2. قسم الدائرة (Circle Calculation)
        // ==========================================
        Label circle = new Label("circle calculation");
        Label redius = new Label("redius");
        Label arearesult = new Label("?");
        Label perimeterresult = new Label("?");
        
        TextField r = new TextField();
        Button AB = new Button("Area");
        Button PB = new Button("Parimeter");
        
        AB.setOnAction(event -> {
            int R = Integer.parseInt(r.getText());
            double CA = Math.PI * R * R;
            arearesult.setText(String.format("%.2f", CA));
        });
        
        PB.setOnAction(event -> {
            int R = Integer.parseInt(r.getText());
            double CP = 2 * Math.PI * R;
            perimeterresult.setText(String.format("%.2f", CP));
        });
        
        GridPane c = new GridPane();
        c.add(circle, 0, 0, 2, 1);
        c.add(redius, 0, 1);
        c.add(r, 1, 1);
        c.add(AB, 0, 2);
        c.add(PB, 1, 2);
        c.add(arearesult, 0, 3);
        c.add(perimeterresult, 1, 3);
        c.setVgap(10);
        c.setHgap(10);
        c.setPadding(Insets.EMPTY);

        // ==========================================
        // 3. قسم المربع (Square Calculation)
        // ==========================================
        Label S = new Label("Square calculation");
        Label square = new Label("Side");
        TextField squarefield = new TextField();
        Button SAB = new Button("Area");
        Button SPB = new Button("parimeter");
        Label ar = new Label("?");
        Label pr = new Label("?");
        
        SAB.setOnAction(event -> {
            int s = Integer.parseInt(squarefield.getText());
            int SA = s * s;
            ar.setText(SA + "");
        });
        
        SPB.setOnAction(event -> {
            int s = Integer.parseInt(squarefield.getText());
            int SP = 4 * s;
            pr.setText(SP + "");
        });
        
        GridPane sq = new GridPane();
        sq.add(S, 0, 0, 2, 1);
        sq.add(square, 0, 1);
        sq.add(squarefield, 1, 1);
        sq.add(SAB, 0, 2);
        sq.add(SPB, 1, 2);
        sq.add(ar, 0, 3);
        sq.add(pr, 1, 3);
        sq.setAlignment(Pos.CENTER);
        sq.setVgap(10);
        sq.setHgap(10);
        sq.setPadding(Insets.EMPTY);

        // ==========================================
        // 4. دمج التخطيطات: VBox ثم FlowPane
        // ==========================================
        VBox vbox = new VBox(c, sq);
        vbox.setPadding(Insets.EMPTY);
        vbox.setSpacing(20);
        
        FlowPane flow = new FlowPane(gridpane, vbox);
        flow.setHgap(30);
        flow.setAlignment(Pos.CENTER);

        // 5. المشهد والمسرح
        Scene scene = new Scene(flow, 900, 600);
        primaryStage.setTitle("Geometry Calculator - Section 3");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

