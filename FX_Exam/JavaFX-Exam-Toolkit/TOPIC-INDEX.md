# فهرس موضوعات الكورس والروابط السريعة (Topic Index)

دليل سريع يربط كل مفهوم درسته في السكاشن بمكانه في التوليت (Toolkit) ومسارات الملفات والأكواد الجاهزة.

---

## 1. الفهرس حسب الموضوع البرمجي

### 1.1 هيكل التطبيق والشاشة (Stage & Scene)
- **المفهوم:** إنشاء الكلاس، دالة `start`، ضبط العنوان والحجم، إظهار النافذة `primaryStage.show()`.
- **الملف المصدري بالكورس:** `fx1.txt`, `fx3.txt`
- **ملف التولكيت:** [`01-UI-AND-STAGE/StageAndSceneSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/01-UI-AND-STAGE/StageAndSceneSnippets.md)
- **الأكواد الجاهزة (Snippets):**
  - `[UI-APP-01]`: الهيكل الأساسي الكامل لكلاس JavaFX Application.
  - `[UI-STAGE-01]`: ضبط خصائص المسرح والمشهد (Title, Size, SetScene, Show).

---

### 1.2 عناصر الإدخال الأساسية (Basic Controls)
- **المفهوم:** Label, TextField, PasswordField, Button.
- **الملف المصدري بالكورس:** `fx1.txt`, `fx2.txt`, `fx3.txt`
- **ملف التولكيت:** [`02-CONTROLS/BasicControlsSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS/BasicControlsSnippets.md)
- **الأكواد الجاهزة (Snippets):**
  - `[CTRL-LABEL-01]`: إنشاء وتعديل النصوص الثابتة (Label).
  - `[CTRL-TEXT-01]`: إنشاء حقل نصي وقراءة ومسح نصوصه (TextField).
  - `[CTRL-PASS-01]`: إنشاء حقل كلمة المرور (PasswordField).
  - `[CTRL-BTN-01]`: إنشاء الأزرار العادية (Button).

---

### 1.3 عناصر الاختيار والتواريخ (Selection & Date Controls)
- **المفهوم:** RadioButton, ToggleGroup, CheckBox, DatePicker.
- **الملف المصدري بالكورس:** `fx2.txt`
- **ملف التولكيت:** [`02-CONTROLS/SelectionControlsSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS/SelectionControlsSnippets.md)
- **الأكواد الجاهزة (Snippets):**
  - `[CTRL-RADIO-01]`: إنشاء أزرار الاختيار وربطها بـ ToggleGroup لمنع التكرار.
  - `[CTRL-CHECK-01]`: إنشاء مربع الاختيار (CheckBox).
  - `[CTRL-DATE-01]`: إنشاء منتقي التاريخ وضبط النص التوضيحي (DatePicker).
  - `[CTRL-COMBO-01]` *(SUPPLEMENTARY)*: القائمة المنسدلة (ComboBox).

---

### 1.4 الأحداث والتفاعل (Events & Actions)
- **المفهوم:** النقر على الزر عبر Lambda، قراءة المدخلات، الحسابات الرياضية، تفريغ الحقول، تعطيل التعديل.
- **الملف المصدري بالكورس:** `fx1.txt`, `fx2.txt`, `fx3.txt`
- **ملف التولكيت:** 
  - [`03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md)
  - [`03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md)
- **الأكواد الجاهزة (Snippets):**
  - `[EVT-SUBMIT-01]`: قراءة النص وإظهار رسالة ترحيبية وتثبيت النتيجة (setEditable false).
  - `[EVT-CLEAR-01]`: تفريغ حقول الإدخال كاملة بضغطة زر.
  - `[EVT-VALID-01]`: التحقق من صحة اسم المستخدم وكلمة السر (Validation).
  - `[EVT-MATH-01]`: تحويل النص لرقم وحساب المساحة والمحيط وعرض الناتج.

---

### 1.5 تنظيم الشاشات والتخطيطات (Layouts)
- **المفهوم:** GridPane (الأعمدة والصفوف والمسافات وColspan)، التخطيط العمودي VBox، التخطيط المتدفق FlowPane.
- **الملف المصدري بالكورس:** `fx1.txt`, `fx2.txt`, `fx3.txt`
- **ملف التولكيت:** 
  - [`04-LAYOUTS/GridPaneSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS/GridPaneSnippets.md)
  - [`04-LAYOUTS/CompositeLayoutSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS/CompositeLayoutSnippets.md)
- **الأكواد الجاهزة (Snippets):**
  - `[LAY-GRID-01]`: إعداد شبكة GridPane وتحديد المسافات والمحاذاة بالمنتصف.
  - `[LAY-SPAN-01]`: إضافة عنصر ممتد على عمودين أو صفين (Colspan/Rowspan).
  - `[LAY-VBOX-01]`: تجميع الحاويات عمودياً VBox.
  - `[LAY-FLOW-01]`: دمج الحاويات بالتخطيط المتدفق FlowPane.
  - `[LAY-HBOX-01]` *(SUPPLEMENTARY)*: التخطيط الأفقي HBox.

---

### 1.6 نوافذ التنبيه والرسائل (Alerts & Dialogs)
- **المفهوم:** رسائل النجاح والمعلومات (INFORMATION)، رسائل الخطأ (ERROR).
- **الملف المصدري بالكورس:** `fx2.txt`
- **ملف التولكيت:** [`06-DIALOGS-AND-ALERTS/AlertSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/06-DIALOGS-AND-ALERTS/AlertSnippets.md)
- **الأكواد الجاهزة (Snippets):**
  - `[DLG-INFO-01]`: إنشاء وعرض تنبيه معلوماتي ناجح.
  - `[DLG-ERR-01]`: إنشاء وعرض تنبيه خطأ.
  - `[DLG-CONF-01]` *(SUPPLEMENTARY)*: نافذة تأكيد للموافقة أو الإلغاء.

---

### 1.7 التنسيق السريع (Styling)
- **المفهوم:** ألوان الخلفية، الحدود، وحجم الخطوط.
- **ملف التولكيت:** [`07-CSS-AND-STYLING/StylingSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/07-CSS-AND-STYLING/StylingSnippets.md)
- **الأكواد الجاهزة (Snippets):**
  - `[STYLE-INLINE-01]` *(SUPPLEMENTARY)*: تنسيق الأزرار والحقول المباشر عبر `setStyle`.

---

## 2. جدول التطبيقات الكاملة الجاهزة للتشغيل (Complete Examples)

| رقم المثال | اسم التطبيق | الملف | الموضوعات المطبقة |
|---|---|---|---|
| مثال 1 | فورم تسجيل الدخول وتفريغ الحقول | [`Example01_LoginForm.java`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES/Example01_LoginForm.java) | مستوحى مباشرة من `fx1.txt` |
| مثال 2 | فورم التسجيل والتحقق مع الـ Alerts | [`Example02_RegistrationValidation.java`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES/Example02_RegistrationValidation.java) | مستوحى مباشرة من `fx2.txt` |
| مثال 3 | حاسبة الأشكال الهندسية بالتخطيطات المدمجة | [`Example03_GeometryCalculator.java`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES/Example03_GeometryCalculator.java) | مستوحى مباشرة من `fx3.txt` |
| مثال 4 | نظام درجات الطلاب والتقديرات الشامل | [`Example04_StudentGradeSystem.java`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES/Example04_StudentGradeSystem.java) | تطبيق امتحاني شامل متقدم يربط كل المهارات |
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ <b>فهرس موضوعات الكورس (TOPIC-INDEX)</b>
</div>

# فهرس موضوعات الكورس والروابط السريعة (Topic Index)

دليل سريع يربط كل مفهوم درسته في السكاشن بمكانه في التوليت (Toolkit) ومسارات الملفات والأكواد الجاهزة. اضغط على أي مجلد أو ملف للوصول إليه مباشرة.

---

## 1. الفهرس حسب الموضوع البرمجي

### 1.1 هيكل التطبيق والشاشة (Stage & Scene)
- **المفهوم:** إنشاء الكلاس، دالة `start`، ضبط العنوان والحجم، إظهار النافذة `primaryStage.show()`.
- **الملف المصدري بالكورس:** `fx1.txt`, `fx3.txt`
- **المجلد المباشر:** 📁 [**`01-UI-AND-STAGE`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/01-UI-AND-STAGE)
- **ملف التولكيت:** [`01-UI-AND-STAGE/StageAndSceneSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/01-UI-AND-STAGE/StageAndSceneSnippets.md)
- **الأكواد الجاهزة (Snippets):**
  - `[UI-APP-01]`: الهيكل الأساسي الكامل لكلاس JavaFX Application.
  - `[UI-STAGE-01]`: ضبط خصائص المسرح والمشهد (Title, Size, SetScene, Show).

---

### 1.2 عناصر الإدخال الأساسية (Basic Controls)
- **المفهوم:** Label, TextField, PasswordField, Button.
- **الملف المصدري بالكورس:** `fx1.txt`, `fx2.txt`, `fx3.txt`
- **المجلد المباشر:** 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS)
- **ملف التولكيت:** [`02-CONTROLS/BasicControlsSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS/BasicControlsSnippets.md)
- **الأكواد الجاهزة (Snippets):**
  - `[CTRL-LABEL-01]`: إنشاء وتعديل النصوص الثابتة (Label).
  - `[CTRL-TEXT-01]`: إنشاء حقل نصي وقراءة ومسح نصوصه (TextField).
  - `[CTRL-PASS-01]`: إنشاء حقل كلمة المرور (PasswordField).
  - `[CTRL-BTN-01]`: إنشاء الأزرار العادية (Button).

---

### 1.3 عناصر الاختيار والتواريخ (Selection & Date Controls)
- **المفهوم:** RadioButton, ToggleGroup, CheckBox, DatePicker.
- **الملف المصدري بالكورس:** `fx2.txt`
- **المجلد المباشر:** 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS)
- **ملف التولكيت:** [`02-CONTROLS/SelectionControlsSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS/SelectionControlsSnippets.md)
- **الأكواد الجاهزة (Snippets):**
  - `[CTRL-RADIO-01]`: إنشاء أزرار الاختيار وربطها بـ ToggleGroup لمنع التكرار.
  - `[CTRL-CHECK-01]`: إنشاء مربع الاختيار (CheckBox).
  - `[CTRL-DATE-01]`: إنشاء منتقي التاريخ وضبط النص التوضيحي (DatePicker).
  - `[CTRL-COMBO-01]` *(SUPPLEMENTARY)*: القائمة المنسدلة (ComboBox).

---

### 1.4 الأحداث والتفاعل (Events & Actions)
- **المفهوم:** النقر على الزر عبر Lambda، قراءة المدخلات، الحسابات الرياضية، تفريغ الحقول، تعطيل التعديل.
- **الملف المصدري بالكورس:** `fx1.txt`, `fx2.txt`, `fx3.txt`
- **المجلد المباشر:** 📁 [**`03-EVENTS-AND-ACTIONS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS)
- **ملفات التولكيت:** 
  - [`03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md)
  - [`03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md)
- **الأكواد الجاهزة (Snippets):**
  - `[EVT-SUBMIT-01]`: قراءة النص وإظهار رسالة ترحيبية وتثبيت النتيجة (setEditable false).
  - `[EVT-CLEAR-01]`: تفريغ حقول الإدخال كاملة بضغطة زر.
  - `[EVT-VALID-01]`: التحقق من صحة اسم المستخدم وكلمة السر (Validation).
  - `[EVT-MATH-01]`: تحويل النص لرقم وحساب المساحة والمحيط وعرض الناتج.

---

### 1.5 تنظيم الشاشات والتخطيطات (Layouts)
- **المفهوم:** GridPane (الأعمدة والصفوف والمسافات وColspan)، التخطيط العمودي VBox، التخطيط المتدفق FlowPane.
- **الملف المصدري بالكورس:** `fx1.txt`, `fx2.txt`, `fx3.txt`
- **المجلد المباشر:** 📁 [**`04-LAYOUTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS)
- **ملفات التولكيت:** 
  - [`04-LAYOUTS/GridPaneSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS/GridPaneSnippets.md)
  - [`04-LAYOUTS/CompositeLayoutSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS/CompositeLayoutSnippets.md)
- **الأكواد الجاهزة (Snippets):**
  - `[LAY-GRID-01]`: إعداد شبكة GridPane وتحديد المسافات والمحاذاة بالمنتصف.
  - `[LAY-SPAN-01]`: إضافة عنصر ممتد على عمودين أو صفين (Colspan/Rowspan).
  - `[LAY-VBOX-01]`: تجميع الحاويات عمودياً VBox.
  - `[LAY-FLOW-01]`: دمج الحاويات بالتخطيط المتدفق FlowPane.
  - `[LAY-HBOX-01]` *(SUPPLEMENTARY)*: التخطيط الأفقي HBox.

---

### 1.6 نوافذ التنبيه والرسائل (Alerts & Dialogs)
- **المفهوم:** رسائل النجاح والمعلومات (INFORMATION)، رسائل الخطأ (ERROR).
- **الملف المصدري بالكورس:** `fx2.txt`
- **المجلد المباشر:** 📁 [**`06-DIALOGS-AND-ALERTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/06-DIALOGS-AND-ALERTS)
- **ملف التولكيت:** [`06-DIALOGS-AND-ALERTS/AlertSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/06-DIALOGS-AND-ALERTS/AlertSnippets.md)
- **الأكواد الجاهزة (Snippets):**
  - `[DLG-INFO-01]`: إنشاء وعرض تنبيه معلوماتي ناجح.
  - `[DLG-ERR-01]`: إنشاء وعرض تنبيه خطأ.
  - `[DLG-CONF-01]` *(SUPPLEMENTARY)*: نافذة تأكيد للموافقة أو الإلغاء.

---

### 1.7 التنسيق السريع (Styling)
- **المفهوم:** ألوان الخلفية، الحدود، وحجم الخطوط عبر `setStyle`.
- **المجلد المباشر:** 📁 [**`07-CSS-AND-STYLING`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/07-CSS-AND-STYLING)
- **ملف التولكيت:** [`07-CSS-AND-STYLING/StylingSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/07-CSS-AND-STYLING/StylingSnippets.md)
- **الأكواد الجاهزة (Snippets):**
  - `[STYLE-INLINE-01]` *(SUPPLEMENTARY)*: تنسيق الأزرار والحقول المباشر عبر `setStyle`.

---

## 2. جدول التطبيقات الكاملة الجاهزة للتشغيل (Complete Examples)

المجلد المباشر: 📁 [**`09-COMPLETE-EXAMPLES`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES)

| رقم المثال | اسم التطبيق | الملف المباشر | الموضوعات المطبقة |
|---|---|---|---|
| مثال 1 | فورم تسجيل الدخول وتفريغ الحقول | [`Example01_LoginForm.java`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES/Example01_LoginForm.java) | مستوحى مباشرة من `fx1.txt` |
| مثال 2 | فورم التسجيل والتحقق مع الـ Alerts | [`Example02_RegistrationValidation.java`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES/Example02_RegistrationValidation.java) | مستوحى مباشرة من `fx2.txt` |
| مثال 3 | حاسبة الأشكال الهندسية بالتخطيطات المدمجة | [`Example03_GeometryCalculator.java`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES/Example03_GeometryCalculator.java) | مستوحى مباشرة من `fx3.txt` |
| مثال 4 | نظام درجات الطلاب والتقديرات الشامل | [`Example04_StudentGradeSystem.java`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES/Example04_StudentGradeSystem.java) | تطبيق امتحاني شامل متقدم يربط كل المهارات |

</div>

