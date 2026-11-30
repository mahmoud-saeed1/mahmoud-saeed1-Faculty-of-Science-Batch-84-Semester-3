# ورقة المرجع السريع للامتحان (JavaFX Exam Cheatsheet)

ورقة واحدة تجمع كل أكواد وتراكيب JavaFX الأساسية التي تحتاجها في الامتحان العملي بدون حشو.

---

## 1. هيكل الكلاس الأساسي
```java
public class MyApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        GridPane grid = new GridPane();
        // أضف العناصر هنا
        Scene scene = new Scene(grid, 700, 500);
        primaryStage.setTitle("Exam App");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void main(String[] args) { launch(args); }
}
```

---

## 2. إعدادات الشبكة (GridPane)
```java
GridPane grid = new GridPane();
grid.setHgap(15);               // مسافة أفقية بين الأعمدة
grid.setVgap(15);               // مسافة رأسية بين الصفوف
grid.setAlignment(Pos.CENTER);   // وضع الشبكة في منتصف النافذة
grid.setPadding(Insets.EMPTY);   // تصفير الهوامش الخارجية

grid.add(myNode, col, row);              // إضافة عادية (العمود ثم الصف)
grid.add(titleLabel, 0, 0, 2, 1);        // دمج عمودين لعنوان (colspan=2, rowspan=1)
```

---

## 3. عناصر التحكم (Controls)
```java
// نصوص
Label lbl = new Label("Text:");
lbl.setText("New Value");

// حقول إدخال
TextField txt = new TextField();
String s = txt.getText();
txt.setText("Result");
txt.clear();
txt.setEditable(false);

// حقول كلمة المرور
PasswordField pass = new PasswordField();
String p = pass.getText();
pass.clear();

// أزرار
Button btn = new Button("Click Me");

// أزرار راديو (مجموعة واحدة)
RadioButton r1 = new RadioButton("Male");
RadioButton r2 = new RadioButton("Female");
ToggleGroup tg = new ToggleGroup();
r1.setToggleGroup(tg);
r2.setToggleGroup(tg);
boolean isMale = r1.isSelected();

// مربع اختيار
CheckBox chk = new CheckBox("I Agree");
boolean isAgreed = chk.isSelected();

// منتقي التاريخ
DatePicker dp = new DatePicker();
dp.setPromptText("mm/dd/yy");
```

---

## 4. رسائل التنبيه (Alerts)
```java
// رسالة نجاح / معلومات
Alert info = new Alert(Alert.AlertType.INFORMATION);
info.setTitle("Title");
info.setContentText("Operation successful");
info.show();

// رسالة خطأ
Alert err = new Alert(Alert.AlertType.ERROR);
err.setTitle("Error");
err.setContentText("Invalid input");
err.show();
```

---

## 5. الأحداث والعمليات الرياضية
```java
btn.setOnAction(e -> {
    // قراءة وتحويل الأرقام
    int num1 = Integer.parseInt(txt1.getText());
    int num2 = Integer.parseInt(txt2.getText());
    
    // عملية حسابية
    int sum = num1 + num2;
    
    // عرض الناتج على Label أو TextField
    resultLabel.setText(sum + "");
});

// ثوابت وحسابات الدائرة
double r = Double.parseDouble(txtRadius.getText());
double area = Math.PI * r * r;
double perimeter = 2 * Math.PI * r;
```

---

## 6. تجميع التخطيطات (Composite Layouts)
```java
VBox vbox = new VBox(grid1, grid2);       // رص رأسي
FlowPane flow = new FlowPane(grid, vbox);  // رص متدفق أفقي
```
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/10-QUICK-REFERENCE">10-QUICK-REFERENCE</a> ⬅️ <b>ورقة المرجع السريع (CHEATSHEET)</b>
</div>

# ورقة المرجع السريع للامتحان (JavaFX Exam Cheatsheet)

ورقة واحدة تجمع كل أكواد وتراكيب JavaFX الأساسية التي تحتاجها في الامتحان العملي بدون حشو.

---

## 1. هيكل الكلاس الأساسي
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #38bdf8; font-weight: bold;">Basic Class Blueprint</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #0284c7; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
public class MyApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        GridPane grid = new GridPane();
        // أضف العناصر هنا
        Scene scene = new Scene(grid, 700, 500);
        primaryStage.setTitle("Exam App");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void main(String[] args) { launch(args); }
}
```
</div>

---

## 2. إعدادات الشبكة (GridPane)
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #34d399; font-weight: bold;">GridPane Configuration</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #059669; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
GridPane grid = new GridPane();
grid.setHgap(15);               // مسافة أفقية بين الأعمدة
grid.setVgap(15);               // مسافة رأسية بين الصفوف
grid.setAlignment(Pos.CENTER);   // وضع الشبكة في منتصف النافذة
grid.setPadding(Insets.EMPTY);   // تصفير الهوامش الخارجية

grid.add(myNode, col, row);              // إضافة عادية (العمود ثم الصف)
grid.add(titleLabel, 0, 0, 2, 1);        // دمج عمودين لعنوان (colspan=2, rowspan=1)
```
</div>

---

## 3. عناصر التحكم (Controls)
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #38bdf8; font-weight: bold;">Common Controls</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #0284c7; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
// نصوص
Label lbl = new Label("Text:");
lbl.setText("New Value");

// حقول إدخال
TextField txt = new TextField();
String s = txt.getText();
txt.setText("Result");
txt.clear();
txt.setEditable(false);

// حقول كلمة المرور
PasswordField pass = new PasswordField();
String p = pass.getText();
pass.clear();

// أزرار
Button btn = new Button("Click Me");

// أزرار راديو (مجموعة واحدة)
RadioButton r1 = new RadioButton("Male");
RadioButton r2 = new RadioButton("Female");
ToggleGroup tg = new ToggleGroup();
r1.setToggleGroup(tg);
r2.setToggleGroup(tg);
boolean isMale = r1.isSelected();

// مربع اختيار
CheckBox chk = new CheckBox("I Agree");
boolean isAgreed = chk.isSelected();

// منتقي التاريخ
DatePicker dp = new DatePicker();
dp.setPromptText("mm/dd/yy");
```
</div>

---

## 4. رسائل التنبيه (Alerts)
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #f87171; font-weight: bold;">Alert Dialogs</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #dc2626; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
// رسالة نجاح / معلومات
Alert info = new Alert(Alert.AlertType.INFORMATION);
info.setTitle("Title");
info.setContentText("Operation successful");
info.show();

// رسالة خطأ
Alert err = new Alert(Alert.AlertType.ERROR);
err.setTitle("Error");
err.setContentText("Invalid input");
err.show();
```
</div>

---

## 5. الأحداث والعمليات الرياضية
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #c084fc; font-weight: bold;">Math & Event Calculation</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #7c3aed; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
btn.setOnAction(e -> {
    int num1 = Integer.parseInt(txt1.getText());
    int num2 = Integer.parseInt(txt2.getText());
    int sum = num1 + num2;
    resultLabel.setText(sum + "");
});

// ثوابت وحسابات الدائرة
double r = Double.parseDouble(txtRadius.getText());
double area = Math.PI * r * r;
double perimeter = 2 * Math.PI * r;
```
</div>

---

## 6. تجميع التخطيطات (Composite Layouts)
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #34d399; font-weight: bold;">Composite Layouts</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #059669; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
VBox vbox = new VBox(grid1, grid2);       // رص رأسي
FlowPane flow = new FlowPane(grid, vbox);  // رص متدفق أفقي
```
</div>

---

## روابط المجلدات ذات الصلة:
- 📁 [**10-QUICK-REFERENCE الأساسي**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/10-QUICK-REFERENCE)
- 📁 [**أكواد التحكم في 02-CONTROLS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS)
- 📁 [**أكواد التخطيطات في 04-LAYOUTS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS)

</div>

