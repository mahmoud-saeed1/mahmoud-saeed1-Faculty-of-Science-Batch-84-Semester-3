# عناصر واجهة المستخدم الأساسية (Basic Controls Snippets)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لإنشاء عناصر التحكم الأساسية: النصوص (Label)، وحقول الإدخال (TextField)، وحقول كلمة المرور (PasswordField)، والأزرار (Button)، ومربعات النصوص المتعددة (TextArea).

---

### [CTRL-LABEL-01] إنشاء وتعديل النصوص الثابتة (Label)
**Classification:** `COMPONENT`

**Purpose:**
عرض نصوص ثابتة، عناوين الحقول، أو نتائج العمليات الحسابية والرسائل للمستخدم.

**When to use:**
عندما يطلب السؤال وضع وصف بجانب كل حقل إدخال، أو تخصيص مكان لعرض ناتج الحسابات (مثل علامة الاستفهام `?`).

**Required Imports:**
```java
import javafx.scene.control.Label;
```

**Prerequisites:**
كتابة الكود داخل دالة `start`.

**Code:**
```java
// 1. إنشاء نص عادي لعناوين الحقول
Label nameLabel = new Label("Username:"); // غير النص حسب المطلوب

// 2. إنشاء نص مخصص لعرض النتائج (مثل علامة استفهام مبدئية)
Label resultLabel = new Label("?"); // سيتم تحديث هذا النص بعد الحساب

// 3. لتحديث نص الـ Label لاحقاً برمجياً:
// resultLabel.setText("النتيجة الجديدة");
```

**What to Customize:**
- اسم المتغير: `nameLabel`, `resultLabel`.
- النص المعروض: `"Username:"`, `"?"`.

**Where to Place It:**
في بداية دالة `start` قبل إضافته إلى الـ Layout.

**How to Integrate It:**
أضفه للشبكة بواسطة:
```java
gridpane.add(nameLabel, 0, 0); // عمود 0، صف 0
```

**Common Mistakes:**
- كتابة النص بدون علامات تنصيص `""`.
- محاولة وضع رقم داخل `setText` بدون تحويله لنص (الحل: `lbl.setText(myNumber + "");`).

**Related Snippets:**
- `[CTRL-TEXT-01]`: `02-CONTROLS/BasicControlsSnippets.md`
- `[LAY-GRID-01]`: `04-LAYOUTS/GridPaneSnippets.md`

---

### [CTRL-TEXT-01] حقل الإدخال النصي (TextField)
**Classification:** `COMPONENT`

**Purpose:**
استقبال مدخلات نصية أو عددية من المستخدم، قراءتها، تفريغها، أو منع التعديل عليها لعرض النتائج.

**When to use:**
عند طلب إدخال اسم، بريد إلكتروني، درجات، عرض، ارتفاع، أو نصف قطر.

**Required Imports:**
```java
import javafx.scene.control.TextField;
```

**Prerequisites:**
داخل دالة `start`.

**Code:**
```java
// إنشاء حقل إدخال نصي فارغ
TextField inputTextField = new TextField();

// خيارات مفيدة حسب أسئلة الامتحانات:
// inputTextField.setPromptText("Enter your text here..."); // نص توضيحي يختفي عند الكتابة
// inputTextField.setEditable(false); // لقفل الحقل ومنع المستخدم من التعديل (إذا كان مخصص للنتائج)
```

**What to Customize:**
- اسم المتغير: مثل `widthField`, `emailTextField`, `resultTextField`.

**Where to Place It:**
في دالة `start`، ويوضع في الـ Layout بجوار الـ Label التابع له.

**How to Integrate It:**
- للإضافة للشبكة: `gridpane.add(inputTextField, 1, 0);`
- لقراءة النص: `String val = inputTextField.getText();`
- لمسح النص: `inputTextField.clear();`

**Common Mistakes:**
- قراءة القيمة من الحقل قبل أن يكتب المستخدم شيئاً (يجب وضع `.getText()` داخل كود حدث الزر `setOnAction`).

**Related Snippets:**
- `[EVT-SUBMIT-01]`: `03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md`
- `[EVT-CLEAR-01]`: `03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md`

---

### [CTRL-PASS-01] حقل كلمة المرور المشفرة (PasswordField)
**Classification:** `COMPONENT`

**Purpose:**
استقبال كلمة المرور مع إخفاء الحروف وتشفيرها بنقاط سوداء.

**When to use:**
في شاشات تسجيل الدخول (Login) أو التسجيل (Sign up).

**Required Imports:**
```java
import javafx.scene.control.PasswordField;
```

**Prerequisites:**
داخل دالة `start`.

**Code:**
```java
// إنشاء حقل كلمة المرور
PasswordField passwordField = new PasswordField();

// مسح كلمة المرور برمجياً:
// passwordField.clear();

// قراءة كلمة المرور:
// String pass = passwordField.getText();
```

**What to Customize:**
- اسم المتغير: `passwordField` أو `passPasswordField`.

**Where to Place It:**
في دالة `start`.

**How to Integrate It:**
- للإضافة للشبكة: `gridpane.add(passwordField, 1, 1);`
- للتحقق من قيمته: `if (passwordField.getText().equals("123")) { ... }`

**Common Mistakes:**
- استخدام `TextField` العادي لكلمة المرور فيخسر الطالب درجات الأمان في الامتحان.

**Related Snippets:**
- `[CTRL-TEXT-01]`: `02-CONTROLS/BasicControlsSnippets.md`
- `[EVT-VALID-01]`: `03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md`

---

### [CTRL-BTN-01] الأزرار التفاعلية (Button)
**Classification:** `COMPONENT`

**Purpose:**
إنشاء زر تفاعلي يمكن الضغط عليه لتنفيذ أمر (حساب، تسجيل، مسح).

**When to use:**
في جميع مسائل الواجهات لتنفيذ الإجراءات.

**Required Imports:**
```java
import javafx.scene.control.Button;
```

**Prerequisites:**
داخل دالة `start`.

**Code:**
```java
// إنشاء زر وتحديد النص المكتوب عليه
Button actionButton = new Button("Submit"); // غير النص: Area, Perimeter, Login, Clear

// ملحوظة: كتابة حدث الزر مشروحة في سنيبت الأحداث [EVT-SUBMIT-01]
```

**What to Customize:**
- اسم المتغير: `submitButton`, `clearButton`, `calcButton`.
- نص الزر: `"Submit"`, `"Area"`, `"Clear"`.

**Where to Place It:**
في دالة `start`.

**How to Integrate It:**
- إضافته للـ Layout: `gridpane.add(actionButton, 0, 2);`
- ربطه بحدث: `actionButton.setOnAction(e -> { ... });`

**Related Snippets:**
- `[EVT-SUBMIT-01]`: `03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md`

---

### [CTRL-TEXTAREA-01] مربع النصوص المتعددة (TextArea)
**Classification:** `COMPONENT (SUPPLEMENTARY - NOT EXPLICITLY COVERED IN THE COURSE)`

**Purpose:**
صندوق لكتابة وقراءة عدة سطور نصية (ملاحظات، تقارير، استعراض بيانات).

**When to use:**
إذا طلب السؤال مساحة لإدخال ملاحظات أو ملخص بيانات متعدد الأسطر.

**Required Imports:**
```java
import javafx.scene.control.TextArea;
```

**Code:**
```java
TextArea notesArea = new TextArea();
notesArea.setPrefRowCount(4); // عدد الأسطر الظاهرة
notesArea.setPromptText("Enter notes here...");
```
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS">02-CONTROLS</a> ⬅️ <b>عناصر الإدخال الأساسية (BasicControlsSnippets)</b>
</div>

# عناصر واجهة المستخدم الأساسية (Basic Controls Snippets)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لإنشاء عناصر التحكم الأساسية: النصوص (Label)، وحقول الإدخال (TextField)، وحقول كلمة المرور (PasswordField)، والأزرار (Button)، ومربعات النصوص المتعددة (TextArea).

---

### [CTRL-LABEL-01] إنشاء وتعديل النصوص الثابتة (Label)
<span style="background: #0284c7; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">COMPONENT</span>

**الغرض منه:** عرض نصوص ثابتة، عناوين الحقول، أو نتائج العمليات الحسابية والرسائل للمستخدم.

**الاستيراد المطلوب:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 10px 0;">
```java
import javafx.scene.control.Label;
```
</div>

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #38bdf8; font-weight: bold;">[CTRL-LABEL-01] Label Snippet</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #0284c7; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
// 1. إنشاء نص عادي لعناوين الحقول
Label nameLabel = new Label("Username:"); // غير النص حسب المطلوب

// 2. إنشاء نص مخصص لعرض النتائج (مثل علامة استفهام مبدئية)
Label resultLabel = new Label("?"); // سيتم تحديث هذا النص بعد الحساب

// 3. لتحديث نص الـ Label لاحقاً برمجياً:
// resultLabel.setText("النتيجة الجديدة");
```
</div>

---

### [CTRL-TEXT-01] حقل الإدخال النصي (TextField)
<span style="background: #0284c7; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">COMPONENT</span>

**الغرض منه:** استقبال مدخلات نصية أو عددية، قراءتها، تفريغها، أو قفل التعديل عليها لعرض النتائج.

**الاستيراد المطلوب:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 10px 0;">
```java
import javafx.scene.control.TextField;
```
</div>

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #38bdf8; font-weight: bold;">[CTRL-TEXT-01] TextField Snippet</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #0284c7; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
// إنشاء حقل إدخال نصي فارغ
TextField inputTextField = new TextField();

// خيارات مفيدة حسب أسئلة الامتحانات:
// inputTextField.setPromptText("Enter your text here..."); // نص توضيحي يختفي عند الكتابة
// inputTextField.setEditable(false); // لقفل الحقل ومنع المستخدم من التعديل (إذا كان مخصص للنتائج)
```
</div>

---

### [CTRL-PASS-01] حقل كلمة المرور المشفرة (PasswordField)
<span style="background: #0284c7; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">COMPONENT</span>

**الغرض منه:** استقبال كلمة المرور مع إخفاء الحروف وتشفيرها بنقاط سوداء لحماية البيانات.

**الاستيراد المطلوب:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 10px 0;">
```java
import javafx.scene.control.PasswordField;
```
</div>

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #38bdf8; font-weight: bold;">[CTRL-PASS-01] PasswordField Snippet</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #0284c7; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
// إنشاء حقل كلمة المرور المشفر
PasswordField passwordField = new PasswordField();

// مسح كلمة المرور برمجياً:
// passwordField.clear();

// قراءة كلمة المرور:
// String pass = passwordField.getText();
```
</div>

---

### [CTRL-BTN-01] الأزرار التفاعلية (Button)
<span style="background: #0284c7; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">COMPONENT</span>

**الغرض منه:** زر يمكن الضغط عليه لتنفيذ حدث معين (حساب، تسجيل، تفريغ).

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #38bdf8; font-weight: bold;">[CTRL-BTN-01] Button Snippet</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #0284c7; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
// إنشاء زر وتحديد النص المكتوب عليه
Button actionButton = new Button("Submit"); // غير النص: Area, Perimeter, Login, Clear
```
</div>

---

### [CTRL-TEXTAREA-01] مربع النصوص المتعددة (TextArea)
<span style="background: #d97706; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">SUPPLEMENTARY</span>

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #fbbf24; font-weight: bold;">[CTRL-TEXTAREA-01] TextArea Snippet</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #d97706; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
import javafx.scene.control.TextArea;

TextArea notesArea = new TextArea();
notesArea.setPrefRowCount(4); // عدد الأسطر الظاهرة
notesArea.setPromptText("Enter notes here...");
```
</div>

---

## روابط التنقل السريع:
- 📁 [**الرجوع لمجلد 02-CONTROLS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS)
- 📁 [**الانتقال لأحداث الأزرار 03-EVENTS-AND-ACTIONS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS)
- 📁 [**الانتقال لشبكة الـ GridPane في 04-LAYOUTS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS)

</div>

