# النموذج الامتحاني الثاني لمادة JavaFX (Mock Exam 02)

`PRACTICE MOCK EXAM - NOT A CONFIRMED OFFICIAL EXAM`

---

## 1. بيانات الامتحان والتعليمات العامة

- **المقرر:** برمجة الواجهات الرسومية وتطبيقات JavaFX.
- **الزمن المتاح:** 50 دقيقة.
- **الدرجة الكلية:** 20 درجة.
- **طبيعة الامتحان:** كتاب مفتوح (Open-Book Practical Examination).
- **البيئة المعتمدة:** NetBeans IDE / Java JDK.

### تعليمات للطالب:
1. أنشئ مشروعاً جديداً وضع الكود في كلاس رئيسي يرث من `Application`.
2. استخدم المخططات المدمجة (Nested Layouts) واستفد من التولكيت لتنسيق الشاشة.
3. التزم بتنفيذ جميع المتطلبات وربط الأحداث بالصيغ المحددة.
4. حلول الامتحان بطريقة الملاحة خطوة بخطوة متوفرة بالكامل في القسم الأخير من هذا الملف.

---

## 2. ورقة الأسئلة (Exam Questions)

### السؤال الأول [10 درجات] - استمارة تسجيل العضوية المتكاملة (Membership Registration)
صمم استمارة تسجيل أعضاء بنادي الجامعة بنافذة أبعادها (750x550) وعنوان `"Club Membership Registration"`:
1. **عناصر الاستمارة (5 درجات):**
   - عنوان رئيسي ممتد `"New Member Registration Form"` (Colspan = 2).
   - حقل لاسم العضو (`Full Name:`).
   - تحديد نوع العضوية باستخدام زري راديو (`Student`, `Staff`) مربوطين بـ `ToggleGroup` واحدة، مع جعل اختيار `Student` هو الافتراضي.
   - تاريخ الالتحاق باستخدام `DatePicker` بنص توضيحي `"mm/dd/yy"`.
   - مربع اختيار (`CheckBox`) يحمل نص `"Accept club regulations and terms"`.
   - زر `"Submit Application"` وزر `"Reset Form"`.
2. **برمجة الأحداث والتحقق (5 درجات):**
   - عند الضغط على `"Submit Application"`:
     - إذا كان الاسم غير فارغ ومربع الاختيار محدد: أظهر تنبيه `INFORMATION` بعنوان `"Success"` ومحتوى `"Application accepted for: "` مع اسم العضو وتاريخ التسجيل.
     - إذا لم يتم تحديد مربع الاختيار أو كان الاسم فارغاً: أظهر تنبيه `ERROR` بعنوان `"Missing Info"` ومحتوى `"Please enter name and accept terms!"`.
   - عند الضغط على `"Reset Form"`: امسح حقل الاسم، وأعد تحديد راديو `Student`، والغِ تحديد مربع الشروط.

---

### السؤال الثاني [10 درجات] - حاسبة مساحة ومحيط الدائرة مع تنسيق النتائج وقفلها
قم بتطوير حاسبة هندسية لحساب خصائص الدائرة:
1. **عناصر الواجهة (4 درجات):**
   - حقل إدخال لنصف القطر (`Radius (r):`).
   - زر لحساب المساحة (`Compute Area`).
   - زر لحساب المحيط (`Compute Perimeter`).
   - حقل نصي لعرض ناتج المساحة مع قفل التعديل (`setEditable(false)`).
   - حقل نصي لعرض ناتج المحيط مع قفل التعديل (`setEditable(false)`).
2. **برمجة العمليات الحسابية (6 درجات):**
   - استخدم الثابت `Math.PI` لإجراء العمليات الحسابية:
     - المساحة: $\pi \times r^2$
     - المحيط: $2 \times \pi \times r$
   - اعرض النواتج في الحقول المقفولة بصيغة رقمين بعد العلامة العشرية.

---

## 3. دليل الحلول بطريقة الملاحة المكتبية (Step-by-Step Navigation Solutions)

---

### حل السؤال الأول (Membership Registration)

#### الخطوة 1 — إنشاء المسرح وشبكة الـ GridPane
1. افتح الملف: [`01-UI-AND-STAGE/StageAndSceneSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/01-UI-AND-STAGE/StageAndSceneSnippets.md).
2. انسخ سنيبت `[UI-APP-01]`. اضبط العنوان `"Club Membership Registration"` والأبعاد `(750, 550)`.
3. افتح الملف: [`04-LAYOUTS/GridPaneSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS/GridPaneSnippets.md).
4. انسخ سنيبت `[LAY-GRID-01]`. اضبط المسافات بـ 15 والمحاذاة في المنتصف.

#### الخطوة 2 — تعريف العناصر ومجموعة الراديو
1. افتح الملف: [`02-CONTROLS/BasicControlsSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS/BasicControlsSnippets.md):
   - انسخ `[CTRL-LABEL-01]` لتعريف نصوص العناوين.
   - انسخ `[CTRL-TEXT-01]` لتعريف `fullNameField`.
   - انسخ `[CTRL-BTN-01]` لتعريف `submitBtn` و `resetBtn`.
2. افتح الملف: [`02-CONTROLS/SelectionControlsSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS/SelectionControlsSnippets.md):
   - انسخ `[CTRL-RADIO-01]` لتعريف:
     ```java
     RadioButton studentRadio = new RadioButton("Student");
     RadioButton staffRadio = new RadioButton("Staff");
     ToggleGroup typeGroup = new ToggleGroup();
     studentRadio.setToggleGroup(typeGroup);
     staffRadio.setToggleGroup(typeGroup);
     studentRadio.setSelected(true);
     ```
   - انسخ `[CTRL-DATE-01]` لتعريف `joinDatePicker` مع `setPromptText("mm/dd/yy")`.
   - انسخ `[CTRL-CHECK-01]` لتعريف `termsCheckBox`.
3. افتح الملف: [`06-DIALOGS-AND-ALERTS/AlertSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/06-DIALOGS-AND-ALERTS/AlertSnippets.md):
   - انسخ `[DLG-INFO-01]` لإنشاء `successAlert` و `[DLG-ERR-01]` لإنشاء `errorAlert`.

#### الخطوة 3 — رص العناصر في الشبكة
1. افتح `[LAY-SPAN-01]` في ملف GridPaneSnippets وأضف العنوان في `(0, 0, 2, 1)`.
2. صف 1: لابل الاسم في `(0, 1)`، وحقل الاسم في `(1, 1)`.
3. صف 2: لابل النوع في `(0, 2)`، وراديو Student في `(1, 2)`، وراديو Staff في `(2, 2)`.
4. صف 3: لابل التاريخ في `(0, 3)`، والـ DatePicker في `(1, 3)`.
5. صف 4: الـ CheckBox في `(1, 4)`.
6. صف 5: زر Submit في `(0, 5)`، وزر Reset في `(1, 5)`.

#### الخطوة 4 — برمجة الأحداث
1. افتح الملف: [`03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md).
2. طبق سنيبت `[EVT-VALID-01]` داخل `submitBtn.setOnAction(e -> ...)`:
   ```java
   if (!fullNameField.getText().isEmpty() && termsCheckBox.isSelected()) {
       successAlert.setContentText("Application accepted for: " + fullNameField.getText());
       successAlert.show();
   } else {
       errorAlert.setContentText("Please enter name and accept terms!");
       errorAlert.show();
   }
   ```
3. افتح الملف: [`03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md).
4. طبق سنيبت `[EVT-CLEAR-01]` داخل `resetBtn.setOnAction(e -> ...)`:
   ```java
   fullNameField.clear();
   studentRadio.setSelected(true);
   termsCheckBox.setSelected(false);
   ```

---

### حل السؤال الثاني (Circle Area & Perimeter with Locked Fields)

#### الخطوة 1 — إنشاء عناصر الدائرة وحقول النتائج المقفولة
1. افتح الملف: [`02-CONTROLS/BasicControlsSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS/BasicControlsSnippets.md).
   - عرف لابل نصف القطر `radiusLabel` وحقله `radiusField`.
   - عرف زري الحساب `calcAreaBtn = new Button("Compute Area");` و `calcPerimBtn = new Button("Compute Perimeter");`.
   - عرف حقول النتائج: `areaField = new TextField();` و `perimField = new TextField();`.
2. طبق سنيبت `[CTRL-TEXT-01]` لقفل حقول النتائج:
   ```java
   areaField.setEditable(false);
   perimField.setEditable(false);
   ```

#### الخطوة 2 — رص عناصر الدائرة في الشبكة
1. صف 0: نصف القطر في `(0, 0)` وحقله في `(1, 0)`.
2. صف 1: زر المساحة في `(0, 1)` وزر المحيط في `(1, 1)`.
3. صف 2: لابل ناتج المساحة في `(0, 2)` وحقل ناتج المساحة في `(1, 2)`.
4. صف 3: لابل ناتج المحيط في `(0, 3)` وحقل ناتج المحيط في `(1, 3)`.

#### الخطوة 3 — برمجة حسابات الدائرة و Math.PI
1. افتح الملف: [`03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md).
2. طبق سنيبت `[EVT-MATH-01]`:
   - لحساب المساحة:
     ```java
     calcAreaBtn.setOnAction(e -> {
         double r = Double.parseDouble(radiusField.getText());
         double area = Math.PI * r * r;
         areaField.setText(String.format("%.2f", area));
     });
     ```
   - لحساب المحيط:
     ```java
     calcPerimBtn.setOnAction(e -> {
         double r = Double.parseDouble(radiusField.getText());
         double perim = 2 * Math.PI * r;
         perimField.setText(String.format("%.2f", perim));
     });
     ```

#### الخطوة 4 — العرض النهائي
- مرر الشبكة لـ `Scene` واستدعِ `primaryStage.show()`.
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/11-EXPECTED-EXAM-QUESTIONS">11-EXPECTED-EXAM-QUESTIONS</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/11-EXPECTED-EXAM-QUESTIONS/04-MOCK-EXAMS">04-MOCK-EXAMS</a> ⬅️ <b>MOCK-EXAM-02</b>
</div>

# النموذج الامتحاني الثاني لمادة JavaFX (Mock Exam 02)

`PRACTICE MOCK EXAM - NOT A CONFIRMED OFFICIAL EXAM`

---

## 1. بيانات الامتحان والتعليمات العامة

- **المقرر:** برمجة الواجهات الرسومية وتطبيقات JavaFX.
- **الزمن المتاح:** 50 دقيقة.
- **الدرجة الكلية:** 20 درجة.
- **طبيعة الامتحان:** كتاب مفتوح (Open-Book Practical Examination).
- **البيئة المعتمدة:** NetBeans IDE / Java JDK.

### تعليمات للطالب:
1. أنشئ مشروعاً جديداً وضع الكود في كلاس رئيسي يرث من `Application`.
2. استخدم المخططات المدمجة (Nested Layouts) واستفد من التولكيت لتنسيق الشاشة.
3. التزم بتنفيذ جميع المتطلبات وربط الأحداث بالصيغ المحددة.
4. حلول الامتحان بطريقة الملاحة خطوة بخطوة متوفرة بالكامل في القسم الأخير من هذا الملف.

---

## 2. ورقة الأسئلة (Exam Questions)

### السؤال الأول [10 درجات] - استمارة تسجيل العضوية المتكاملة (Membership Registration)
صمم استمارة تسجيل أعضاء بنادي الجامعة بنافذة أبعادها (750x550) وعنوان `"Club Membership Registration"`:
1. **عناصر الاستمارة (5 درجات):**
   - عنوان رئيسي ممتد `"New Member Registration Form"` (Colspan = 2).
   - حقل لاسم العضو (`Full Name:`).
   - تحديد نوع العضوية باستخدام زري راديو (`Student`, `Staff`) مربوطين بـ `ToggleGroup` واحدة، مع جعل اختيار `Student` هو الافتراضي.
   - تاريخ الالتحاق باستخدام `DatePicker` بنص توضيحي `"mm/dd/yy"`.
   - مربع اختيار (`CheckBox`) يحمل نص `"Accept club regulations and terms"`.
   - زر `"Submit Application"` وزر `"Reset Form"`.
2. **برمجة الأحداث والتحقق (5 درجات):**
   - عند الضغط على `"Submit Application"`:
     - إذا كان الاسم غير فارغ ومربع الاختيار محدد: أظهر تنبيه `INFORMATION` بعنوان `"Success"` ومحتوى `"Application accepted for: "` مع اسم العضو.
     - إذا لم يتم تحديد مربع الاختيار أو كان الاسم فارغاً: أظهر تنبيه `ERROR` بعنوان `"Missing Info"` ومحتوى `"Please enter name and accept terms!"`.
   - عند الضغط على `"Reset Form"`: امسح حقل الاسم، وأعد تحديد راديو `Student`، والغِ تحديد مربع الشروط.

---

### السؤال الثاني [10 درجات] - حاسبة مساحة ومحيط الدائرة مع تنسيق النتائج وقفلها
قم بتطوير حاسبة هندسية لحساب خصائص الدائرة:
1. **عناصر الواجهة (4 درجات):**
   - حقل إدخال لنصف القطر (`Radius (r):`).
   - زر لحساب المساحة (`Compute Area`).
   - زر لحساب المحيط (`Compute Perimeter`).
   - حقل نصي لعرض ناتج المساحة مع قفل التعديل (`setEditable(false)`).
   - حقل نصي لعرض ناتج المحيط مع قفل التعديل (`setEditable(false)`).
2. **برمجة العمليات الحسابية (6 درجات):**
   - استخدم الثابت `Math.PI` لإجراء العمليات الحسابية:
     - المساحة: $\pi \times r^2$
     - المحيط: $2 \times \pi \times r$
   - اعرض النواتج في الحقول المقفولة بصيغة رقمين بعد العلامة العشرية.

---

## 3. دليل الحلول بطريقة الملاحة المكتبية (Step-by-Step Navigation Solutions)

---

### حل السؤال الأول (Membership Registration)

#### الخطوة 1 — إنشاء المسرح وشبكة الـ GridPane
1. افتح الملف: [`01-UI-AND-STAGE/StageAndSceneSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/01-UI-AND-STAGE/StageAndSceneSnippets.md).
2. انسخ سنيبت `[UI-APP-01]`. اضبط العنوان `"Club Membership Registration"` والأبعاد `(750, 550)`.
3. افتح الملف: [`04-LAYOUTS/GridPaneSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS/GridPaneSnippets.md).
4. انسخ سنيبت `[LAY-GRID-01]`. اضبط المسافات بـ 15 والمحاذاة في المنتصف.

#### الخطوة 2 — برمجة الأحداث
1. افتح الملف: [`03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md).
2. طبق سنيبت `[EVT-VALID-01]` داخل `submitBtn.setOnAction(e -> ...)`:
<div dir="ltr" style="direction: ltr; text-align: left; margin: 10px 0;">
```java
if (!fullNameField.getText().isEmpty() && termsCheckBox.isSelected()) {
    successAlert.setContentText("Application accepted for: " + fullNameField.getText());
    successAlert.show();
} else {
    errorAlert.setContentText("Please enter name and accept terms!");
    errorAlert.show();
}
```
</div>
3. افتح الملف: [`03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md).
4. طبق سنيبت `[EVT-CLEAR-01]` داخل `resetBtn.setOnAction(e -> ...)`:
<div dir="ltr" style="direction: ltr; text-align: left; margin: 10px 0;">
```java
fullNameField.clear();
studentRadio.setSelected(true);
termsCheckBox.setSelected(false);
```
</div>

---

### حل السؤال الثاني (Circle Area & Perimeter with Locked Fields)

#### الخطوة 1 — برمجة حسابات الدائرة و Math.PI
1. افتح الملف: [`03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md).
2. طبق سنيبت `[EVT-MATH-01]`:
<div dir="ltr" style="direction: ltr; text-align: left; margin: 10px 0;">
```java
calcAreaBtn.setOnAction(e -> {
    double r = Double.parseDouble(radiusField.getText());
    double area = Math.PI * r * r;
    areaField.setText(String.format("%.2f", area));
});

calcPerimBtn.setOnAction(e -> {
    double r = Double.parseDouble(radiusField.getText());
    double perim = 2 * Math.PI * r;
    perimField.setText(String.format("%.2f", perim));
});
```
</div>

---

## روابط المجلدات ذات الصلة:
- 📁 [**04-MOCK-EXAMS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/11-EXPECTED-EXAM-QUESTIONS/04-MOCK-EXAMS)
- 📁 [**النموذج الأول MOCK-EXAM-01.md**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/11-EXPECTED-EXAM-QUESTIONS/04-MOCK-EXAMS/MOCK-EXAM-01.md)

</div>

