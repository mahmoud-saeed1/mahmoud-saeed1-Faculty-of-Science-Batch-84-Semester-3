# أحداث الأزرار والتعامل مع المدخلات (Button and Input Events)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لربط الأزرار بالأحداث باستخدام دوال Lambda، وقراءة المدخلات وعرض الرسائل وتفريغ الحقول وقفل التعديل.

---

### [EVT-SUBMIT-01] حدث القراءة والترحيب وقفل التعديل
**Classification:** `EVENT`

**Purpose:**
قراءة الاسم أو البيانات المكتوبة في حقل نصي، وعرض رسالة ترحيبية أو نتيجة في حقل آخر، وقفل حقل النتيجة لمنع التعديل اليدوي عليه.

**When to use:**
مطلوب في شاشات تسجيل الدخول، أو عند الضغط على زر Submit / OK لمعالجة الاسم المدخل وعرض رسالة للمستخدم.

**Required Imports:**
```java
import javafx.event.ActionEvent; // اختياري عند استخدام Lambda
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
```

**Prerequisites:**
وجود `submitButton` و `nameTextField` و `resultTextField` معرفين مسبقاً.

**Code:**
```java
// ربط زر الـ Submit بحدث النقر عبر Lambda
SubmitButton.setOnAction(e -> {
    // 1. أول حاجة: قراءة القيمة من الحقل النصي
    String name = NameTextField.getText();

    // 2. بعدها: وضع رسالة الترحيب مع الاسم في حقل النتيجة
    ResultTextField.setText("welcome " + name);

    // 3. وآخر حاجة: قفل حقل النتيجة عشان المستخدم ميعرفش يكتب جواه بإيده
    ResultTextField.setEditable(false);
});
```

**What to Customize:**
- أسماء المتغيرات: `SubmitButton`, `NameTextField`, `ResultTextField`.
- نص الترحيب: `"welcome "` أو أي نص يطلبه السؤال.

**Where to Place It:**
داخل دالة `start`، ويفضل وضعه بعد تعريف العناصر وإضافتها للشبكة.

**Common Mistakes:**
- كتابة `nameTextField.getText()` خارج الـ `setOnAction` (سيعطي نصاً فارغاً لأن الكود سيتنفذ لحظة فتح البرنامج قبل أن يكتب المستخدم).
- نسيان علامة السهم `->` في الـ Lambda.

**Related Snippets:**
- `[CTRL-TEXT-01]`: `02-CONTROLS/BasicControlsSnippets.md`
- `[EVT-CLEAR-01]`: `03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md`

---

### [EVT-CLEAR-01] حدث تفريغ الحقول ومسح الشاشة
**Classification:** `EVENT`

**Purpose:**
مسح كافة النصوص والبيانات المكتوبة داخل حقول الإدخال وإعادتها فارغة بنقرة زر واحدة.

**When to use:**
عندما يطلب السؤال وضع زرار Clear أو Reset لمسح الحقول.

**Required Imports:**
```java
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
```

**Prerequisites:**
وجود زر Clear والحقول النصية التي يراد مسحها.

**Code:**
```java
// ربط زر الـ Clear بحدث مسح محتويات الشاشة
ClearButton.setOnAction(e -> {
    // أول حاجة: مسح حقل الاسم
    NameTextField.clear();

    // بعدها: مسح حقل كلمة السر
    PasswordField.clear();

    // وآخر حاجة: مسح حقل النتيجة
    ResultTextField.clear();
});
```

**What to Customize:**
- أسماء المتغيرات والحقول التي تريد مسحها.

**Where to Place It:**
داخل دالة `start`.

**Related Snippets:**
- `[EVT-SUBMIT-01]`: `03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md`
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS">03-EVENTS-AND-ACTIONS</a> ⬅️ <b>أحداث الأزرار والمدخلات (ButtonAndInputEventSnippets)</b>
</div>

# أحداث الأزرار والتعامل مع المدخلات (Button and Input Events)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لربط الأزرار بالأحداث باستخدام دوال Lambda، وقراءة المدخلات وعرض الرسائل وتفريغ الحقول وقفل التعديل.

---

### [EVT-SUBMIT-01] حدث القراءة والترحيب وقفل التعديل
<span style="background: #7c3aed; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">EVENT</span>

**الغرض منه:** قراءة الاسم أو النص المدخل، وعرض رسالة ترحيبية أو نتيجة في حقل آخر، وقفل حقل النتيجة لمنع التعديل اليدوي عليه (`setEditable(false)`).

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #c084fc; font-weight: bold;">[EVT-SUBMIT-01] Submit, Welcome & Field Lock</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #7c3aed; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
// ربط زر الـ Submit بحدث النقر عبر Lambda
SubmitButton.setOnAction(e -> {
    // 1. أول حاجة: قراءة القيمة من الحقل النصي
    String name = NameTextField.getText();

    // 2. بعدها: وضع رسالة الترحيب مع الاسم في حقل النتيجة
    ResultTextField.setText("welcome " + name);

    // 3. وآخر حاجة: قفل حقل النتيجة عشان المستخدم ميعرفش يكتب جواه بإيده
    ResultTextField.setEditable(false);
});
```
</div>

---

### [EVT-CLEAR-01] حدث تفريغ الحقول ومسح الشاشة
<span style="background: #7c3aed; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">EVENT</span>

**الغرض منه:** مسح كافة النصوص والبيانات المكتوبة داخل حقول الإدخال وإعادتها فارغة بنقرة زر واحدة.

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #c084fc; font-weight: bold;">[EVT-CLEAR-01] Reset / Clear Form Action</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #7c3aed; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
// ربط زر الـ Clear بحدث مسح محتويات الشاشة
ClearButton.setOnAction(e -> {
    // أول حاجة: مسح حقل الاسم
    NameTextField.clear();

    // بعدها: مسح حقل كلمة السر
    PasswordField.clear();

    // وآخر حاجة: مسح حقل النتيجة
    ResultTextField.clear();
});
```
</div>

---

## روابط المجلدات ذات الصلة:
- 📁 [**03-EVENTS-AND-ACTIONS الأساسي**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS)
- 📁 [**الحسابات والـ Validation في ValidationAndMathEventSnippets.md**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md)
- 📁 [**حقول الإدخال في 02-CONTROLS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS)

</div>

