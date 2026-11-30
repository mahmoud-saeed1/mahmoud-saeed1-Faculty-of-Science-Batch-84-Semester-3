# أحداث التحقق والحسابات الرياضية (Validation & Math Event Snippets)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لمنطق التحقق من صحة المدخلات (Validation)، وتحويل النصوص لأرقام، وإجراء العمليات الحسابية (مساحة ومحيط الدائرة، المربع، المستطيل).

---

### [EVT-VALID-01] التحقق من صحة الدخول وإظهار الـ Alert
**Classification:** `EVENT`

**Purpose:**
التحقق من تطابق البريد الإلكتروني أو اسم المستخدم وكلمة السر مع قيم محددة، وإظهار رسالة نجاح في حالة المطابقة أو رسالة خطأ في حالة عدم المطابقة.

**When to use:**
في مسائل تسجيل الدخول (Sign In / Login Validation) عندما يطلب فحص اسم محدد (مثل "nour" و "123") وعرض Dialog.

**Required Imports:**
```java
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Alert;
```

**Prerequisites:**
وجود كائني الـ Alert جاهزين (`alertvalid` و `inalertvalid`).

**Code:**
```java
// ربط زر تسجيل الدخول بفحص المدخلات
signinButton.setOnAction(e -> {
    // أول حاجة: فحص الشرط والمطابقة
    if (emailTextField.getText().equals("nour") && passPasswordField.getText().equals("123")) {
        // لو البيانات صح أظهر رسالة النجاح
        alertvalid.show();
    } else {
        // لو في غلط أظهر رسالة الخطأ
        inalertvalid.show();
    }
});
```

**What to Customize:**
- نصوص المطابقة: `"nour"` و `"123"` حسب ما يطلبه السؤال في الامتحان.
- أسماء المتغيرات: `signinButton`, `emailTextField`, `passPasswordField`.

**Common Mistakes:**
- استخدام `==` لمقارنة النصوص (في الجافا يجب دائمًا استخدام `.equals(...)`).
- نسيان كتابة `.show()` للـ Alert.

**Related Snippets:**
- `[DLG-INFO-01]`: `06-DIALOGS-AND-ALERTS/AlertSnippets.md`
- `[DLG-ERR-01]`: `06-DIALOGS-AND-ALERTS/AlertSnippets.md`

---

### [EVT-MATH-01] تحويل المدخلات وحساب المساحة والمحيط
**Classification:** `EVENT`

**Purpose:**
قراءة النصوص من الـ TextFields وتحويلها إلى أعداد صحيحة (`int`) أو عشرية (`double`)، ثم حساب المعادلات الرياضية وتحديث الـ Label بالنتيجة.

**When to use:**
في المسائل الحسابية وحاسبات الأشكال الهندسية (المستطيل، الدائرة، المربع، أو حساب المرتب والضرائب).

**Required Imports:**
```java
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
```

**Prerequisites:**
وجود حقول الإدخال، وأزرار الحساب، ولابل عرض النتيجة.

**Code:**
```java
// 1. حساب مساحة المستطيل (Area = w * h)
RAB.setOnAction(event -> {
    // قراءة وتحويل النصوص لأرقام صحيحة
    int w = Integer.parseInt(widthField.getText());
    int h = Integer.parseInt(hField.getText());

    int RA = h * w;
    rectarearesult.setText(RA + ""); // تحويل الرقم لنص وعرضه
});

// 2. حساب محيط المستطيل (Perimeter = (w + h) * 2 أو أسلوب المعيد (h * w) * 2)
RPB.setOnAction(event -> {
    int w = Integer.parseInt(widthField.getText());
    int h = Integer.parseInt(hField.getText());

    int RP = (w + h) * 2; // محيط المستطيل الصحيح رياضياً
    parimeterresult.setText(RP + "");
});

// 3. حساب مساحة الدائرة مع الثابت Math.PI
AB.setOnAction(event -> {
    int R = Integer.parseInt(r.getText());
    double CA = Math.PI * R * R;
    arearesult.setText(CA + "");
});

// 4. حساب محيط الدائرة (Perimeter = 2 * PI * R)
PB.setOnAction(event -> {
    int R = Integer.parseInt(r.getText());
    double CP = 2 * Math.PI * R;
    perimeterresult.setText(CP + "");
});

// 5. حساب المربع (Square Area = s * s, Perimeter = 4 * s)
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
```

**What to Customize:**
- أسماء حقول الإدخال ومتغيرات النتائج.
- المعادلة الحسابية حسب المطلوب بالسؤال.

**Common Mistakes:**
- `NumberFormatException`: يحدث إذا ضغط المستخدم على الزر بينما الحقل فارغ أو يحتوي على حروف بدلاً من الأرقام (تأكد من إدخال أرقام أثناء التجربة).
- نسيان تحويل الناتج لنص عبر `+ ""` عند وضعه داخل `setText`.

**Related Snippets:**
- `[CTRL-TEXT-01]`: `02-CONTROLS/BasicControlsSnippets.md`
- `[CTRL-LABEL-01]`: `02-CONTROLS/BasicControlsSnippets.md`
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS">03-EVENTS-AND-ACTIONS</a> ⬅️ <b>أحداث التحقق والرياضيات (ValidationAndMathEventSnippets)</b>
</div>

# أحداث التحقق والحسابات الرياضية (Validation & Math Event Snippets)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لمنطق التحقق من صحة المدخلات (Validation)، وتحويل النصوص لأرقام، وإجراء العمليات الحسابية (مساحة ومحيط الدائرة، المربع، المستطيل).

---

### [EVT-VALID-01] التحقق من صحة الدخول وإظهار الـ Alert
<span style="background: #7c3aed; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">EVENT</span>

**الغرض منه:** التحقق من تطابق اسم المستخدم وكلمة السر مع قيم محددة، وإظهار رسالة نجاح في حالة المطابقة أو رسالة خطأ في حالة عدم المطابقة.

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #c084fc; font-weight: bold;">[EVT-VALID-01] Form Authentication & Alert Display</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #7c3aed; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
// ربط زر تسجيل الدخول بفحص المدخلات
signinButton.setOnAction(e -> {
    // أول حاجة: فحص الشرط والمطابقة (.equals ضرورية لمقارنة النصوص)
    if (emailTextField.getText().equals("nour") && passPasswordField.getText().equals("123")) {
        // لو البيانات صح أظهر رسالة النجاح
        alertvalid.show();
    } else {
        // لو في غلط أظهر رسالة الخطأ
        inalertvalid.show();
    }
});
```
</div>

---

### [EVT-MATH-01] تحويل المدخلات وحساب المساحة والمحيط
<span style="background: #7c3aed; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">EVENT</span>

**الغرض منه:** قراءة النصوص من الـ TextFields وتحويلها إلى أعداد صحيحة (`int`) أو عشرية (`double`)، ثم حساب المعادلات وتحديث الـ Label بالنتيجة.

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #c084fc; font-weight: bold;">[EVT-MATH-01] Math Calculation Suite (Rect, Circle, Square)</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #7c3aed; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
// 1. حساب مساحة المستطيل (Area = w * h)
RAB.setOnAction(event -> {
    int w = Integer.parseInt(widthField.getText());
    int h = Integer.parseInt(hField.getText());
    int RA = h * w;
    rectarearesult.setText(RA + ""); // تحويل الرقم لنص وعرضه
});

// 2. حساب محيط المستطيل
RPB.setOnAction(event -> {
    int w = Integer.parseInt(widthField.getText());
    int h = Integer.parseInt(hField.getText());
    int RP = (w + h) * 2;
    parimeterresult.setText(RP + "");
});

// 3. حساب مساحة الدائرة مع الثابت Math.PI
AB.setOnAction(event -> {
    int R = Integer.parseInt(r.getText());
    double CA = Math.PI * R * R;
    arearesult.setText(String.format("%.2f", CA));
});

// 4. حساب محيط الدائرة (Perimeter = 2 * PI * R)
PB.setOnAction(event -> {
    int R = Integer.parseInt(r.getText());
    double CP = 2 * Math.PI * R;
    perimeterresult.setText(String.format("%.2f", CP));
});

// 5. حساب المربع (Square Area = s * s, Perimeter = 4 * s)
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
```
</div>

---

## روابط المجلدات ذات الصلة:
- 📁 [**03-EVENTS-AND-ACTIONS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS)
- 📁 [**نوافذ التنبيهات في 06-DIALOGS-AND-ALERTS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/06-DIALOGS-AND-ALERTS)
- 📁 [**أمثلة المشاريع الكاملة في 09-COMPLETE-EXAMPLES**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES)

</div>

