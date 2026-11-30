# رسائل التنبيه والدايلوج (Alert Dialogs Snippets)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لإنشاء وعرض رسائل التنبيه (Alerts) بنوعيها الأساسيين اللذين وردا في سكشن 2: رسالة المعلومات والنجاح (INFORMATION) ورسالة الخطأ والتحذير (ERROR).

---

### [DLG-INFO-01] رسالة النجاح والمعلومات (Information Alert)
**Classification:** `COMPONENT`

**Purpose:**
إظهار نافذة منبثقة تحمل أيقونة المعلومات الزرقاء لإخبار المستخدم بنجاح العملية (مثل: Valid login، تم الحفظ، تمت العملية بنجاح).

**When to use:**
عند تحقق الشروط المطلوبة وصحة بيانات المستخدم كما في سكشن 2: `alertvalid.show()`.

**Required Imports:**
```java
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
```

**Prerequisites:**
يمكن إنشاؤه في أي مكان داخل دالة `start`.

**Code:**
```java
// 1. أول حاجة: إنشاء كائن Alert من نوع INFORMATION
Alert alertvalid = new Alert(Alert.AlertType.INFORMATION);

// 2. بعدها: تحديد عنوان النافذة المنبثقة
alertvalid.setTitle("signin"); // غير العنوان حسب المطلوب

// 3. وبعدين: كتابة نص الرسالة داخل النافذة
alertvalid.setContentText("Valid"); // نص الرسالة: Valid, Success, Calculation Done

// 4. وآخر حاجة: إظهار الرسالة للمستخدم (توضع داخل حدث الزر)
alertvalid.show();
```

**What to Customize:**
- اسم المتغير: `alertvalid` أو `successAlert`.
- العنوان: `"signin"` أو `"Information"`.
- النص: `"Valid"` أو `"Welcome to system"`.

**Where to Place It:**
التعريف يكون في دالة `start`، والاستدعاء `.show()` يكون داخل حدث الضغط على الزر `setOnAction`.

**Common Mistakes:**
- نسيان استدعاء `alertvalid.show();` (الدايلوج تم إنشاؤه في الذاكرة لكن لن يظهر للمستخدم أبداً).

**Related Snippets:**
- `[DLG-ERR-01]`: `06-DIALOGS-AND-ALERTS/AlertSnippets.md`
- `[EVT-VALID-01]`: `03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md`

---

### [DLG-ERR-01] رسالة الخطأ (Error Alert)
**Classification:** `COMPONENT`

**Purpose:**
إظهار نافذة منبثقة تحمل علامة الخطأ الحمراء لتنبيه المستخدم بوجود خطأ في المدخلات (مثل: Invalid login، حقل فارغ، كلمة مرور خاطئة).

**When to use:**
في حالة فشل شرط التحقق (Else condition) كما في سكشن 2: `inalertvalid.show()`.

**Required Imports:**
```java
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
```

**Prerequisites:**
داخل دالة `start`.

**Code:**
```java
// 1. إنشاء كائن Alert من نوع ERROR
Alert inalertvalid = new Alert(Alert.AlertType.ERROR);

// 2. تحديد العنوان
inalertvalid.setTitle("signin");

// 3. كتابة نص رسالة الخطأ
inalertvalid.setContentText("Invalid"); // مثل: "Invalid email or password", "Please enter valid numbers"

// 4. إظهار رسالة الخطأ
inalertvalid.show();
```

**What to Customize:**
- اسم المتغير: `inalertvalid` أو `errorAlert`.
- نص الرسالة والعنوان.

**Where to Place It:**
التعريف في دالة `start`، و `.show()` توضع في الـ `else` أو الـ `catch`.

**Related Snippets:**
- `[DLG-INFO-01]`: `06-DIALOGS-AND-ALERTS/AlertSnippets.md`
- `[EVT-VALID-01]`: `03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md`

---

### [DLG-CONF-01] نافذة التأكيد مع انتظار رد المستخدم (Confirmation Dialog)
**Classification:** `COMPONENT (SUPPLEMENTARY - NOT EXPLICITLY COVERED IN THE COURSE)`

**Purpose:**
إظهار نافذة تأكيد تسأل المستخدم (هل أنت متأكد من الحذف؟ أو هل تريد الخروج؟) مع زري OK و Cancel وتعليق التنفيذ حتى يختار أحدهما.

**When to use:**
إذا طلب السؤال التأكيد قبل مسح الحقول أو إغلاق التطبيق.

**Required Imports:**
```java
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.Optional;
```

**Code:**
```java
Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
confirmAlert.setTitle("Confirmation");
confirmAlert.setHeaderText(null);
confirmAlert.setContentText("Are you sure you want to proceed?");

Optional<ButtonType> result = confirmAlert.showAndWait();
if (result.isPresent() && result.get() == ButtonType.OK) {
    // المستخدم ضغط OK
}
```
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/06-DIALOGS-AND-ALERTS">06-DIALOGS-AND-ALERTS</a> ⬅️ <b>رسائل التنبيه والدايلوج (AlertSnippets)</b>
</div>

# رسائل التنبيه والدايلوج (Alert Dialogs Snippets)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لإنشاء وعرض رسائل التنبيه (Alerts) بنوعيها الأساسيين اللذين وردا في سكشن 2: رسالة المعلومات والنجاح (INFORMATION) ورسالة الخطأ والتحذير (ERROR).

---

### [DLG-INFO-01] رسالة النجاح والمعلومات (Information Alert)
<span style="background: #0284c7; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">COMPONENT</span>

**الغرض منه:** إظهار نافذة منبثقة تحمل أيقونة المعلومات الزرقاء لإخبار المستخدم بنجاح العملية (Valid login، تم الحفظ، تمت العملية بنجاح).

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #38bdf8; font-weight: bold;">[DLG-INFO-01] Information Alert</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #0284c7; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

// 1. إنشاء كائن Alert من نوع INFORMATION
Alert alertvalid = new Alert(Alert.AlertType.INFORMATION);

// 2. تحديد عنوان النافذة المنبثقة
alertvalid.setTitle("signin"); // غير العنوان حسب المطلوب

// 3. كتابة نص الرسالة داخل النافذة
alertvalid.setContentText("Valid"); // نص الرسالة: Valid, Success, Calculation Done

// 4. إظهار الرسالة للمستخدم
alertvalid.show();
```
</div>

---

### [DLG-ERR-01] رسالة الخطأ (Error Alert)
<span style="background: #dc2626; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">COMPONENT</span>

**الغرض منه:** إظهار نافذة منبثقة تحمل علامة الخطأ الحمراء لتنبيه المستخدم بوجود خطأ في المدخلات (Invalid login، حقل فارغ، رقم غير صالح).

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #f87171; font-weight: bold;">[DLG-ERR-01] Error Alert</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #dc2626; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

// 1. إنشاء كائن Alert من نوع ERROR
Alert inalertvalid = new Alert(Alert.AlertType.ERROR);

// 2. تحديد العنوان
inalertvalid.setTitle("signin");

// 3. كتابة نص رسالة الخطأ
inalertvalid.setContentText("Invalid");

// 4. إظهار رسالة الخطأ
inalertvalid.show();
```
</div>

---

### [DLG-CONF-01] نافذة التأكيد (Confirmation Dialog)
<span style="background: #d97706; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">SUPPLEMENTARY</span>

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #fbbf24; font-weight: bold;">[DLG-CONF-01] Confirmation Dialog with showAndWait</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #d97706; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.Optional;

Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
confirmAlert.setTitle("Confirmation");
confirmAlert.setHeaderText(null);
confirmAlert.setContentText("Are you sure you want to proceed?");

Optional<ButtonType> result = confirmAlert.showAndWait();
if (result.isPresent() && result.get() == ButtonType.OK) {
    // المستخدم ضغط OK
}
```
</div>

---

## روابط المجلدات ذات الصلة:
- 📁 [**06-DIALOGS-AND-ALERTS الأساسي**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/06-DIALOGS-AND-ALERTS)
- 📁 [**أحداث التحقق في 03-EVENTS-AND-ACTIONS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS)
- 📁 [**عناصر التحكم في 02-CONTROLS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS)

</div>

