# النموذج الامتحاني الأول لمادة JavaFX (Mock Exam 01)

`PRACTICE MOCK EXAM - NOT A CONFIRMED OFFICIAL EXAM`

---

## 1. بيانات الامتحان والتعليمات العامة

- **المقرر:** برمجة الواجهات الرسومية (JavaFX Practical Exam).
- **الزمن المتاح:** 50 دقيقة.
- **الدرجة الكلية:** 20 درجة.
- **طبيعة الامتحان:** كتاب مفتوح (Open-Book Practical Examination).
- **البيئة المعتمدة:** NetBeans IDE / Java JDK.

### تعليمات للطالب:
1. قم بإنشاء مشروع JavaFX Application جديد باسمك أو رقم جلوسك.
2. احرص على استخدام تخطيط `GridPane` وتنسيق العناصر في منتصف الشاشة بمسافات مناسبة.
3. التزم بتسمية المتغيرات والأزرار كما هو محدد في نص الأسئلة.
4. يمنع منعاً باتاً استيراد كلاسات من حزمة `java.awt`.
5. حلول الأسئلة التفصيلية خطوة بخطوة بطريقة الملاحة المكتبية موجودة في نهاية هذا الملف.

---

## 2. ورقة الأسئلة (Exam Questions)

### السؤال الأول [8 درجات] - واجهة تسجيل الدخول والتحقق (Authentication Screen)
صمم تطبيق JavaFX بنافذة أبعادها (650x450) وعنوان `"Student Portal Login"`:
1. **عناصر الواجهة (3 درجات):**
   - شبكة `GridPane` بمسافات أفقية ورأسية 15 ومحاذاة بالمنتصف.
   - حقل لاسم المستخدم مع لابل مناسب (`Username:`).
   - حقل لكلمة المرور مشفر (`Password:`) مع لابل مناسب.
   - زر للدخول (`Login`) وزر للمسح (`Clear`).
2. **برمجة الأحداث والتنبيهات (5 درجات):**
   - عند الضغط على زر `Login`: افحص هل اسم المستخدم يساوي `"admin"` وكلمة المرور تساوي `"javafx2026"`.
     - إذا كانت البيانات صحيحة: أظهر نافذة تنبيه `Alert` من نوع `INFORMATION` بعنوان `"Access"` ومحتوى `"Valid Login"`.
     - إذا كانت البيانات غير مطابقة: أظهر نافذة تنبيه `Alert` من نوع `ERROR` بعنوان `"Access"` ومحتوى `"Invalid Username or Password"`.
   - عند الضغط على زر `Clear`: قم بتفريغ حقل الاسم وحقل كلمة المرور.

---

### السؤال الثاني [12 درجة] - حاسبة الأشكال الهندسية ومحيط المربع (Geometry & Calculations)
في نفس التطبيق أو في شاشة منفصلة، قم بإنشاء نافذة لحساب خصائص المربع والمستطيل:
1. **عناصر وتخطيط لوحة الحساب (4 درجات):**
   - عنوان رئيسي `"Square & Rectangle Area Calculator"` يمتد على عمودين (Colspan = 2).
   - حقل إدخال طول ضلع المربع (`Side Length:`).
   - زر `"Calculate Square Area"` ولابل لعرض الناتج يبدأ بالقيمة `?`.
   - حقلين إضافيين للمستطيل (`Width:` و `Height:`).
   - زر `"Calculate Rectangle Area"` ولابل لعرض الناتج.
   - زر `"Reset All"` لمسح كافة الحقول وإعادة نواتج اللابل إلى `?`.
2. **برمجة العمليات الحسابية (8 درجات):**
   - عند الضغط على زر مساحة المربع: اقرأ طول الضلع واحسب المساحة بالمعادلة ($S \times S$) واعرض الناتج على اللابل.
   - عند الضغط على زر مساحة المستطيل: اقرأ العرض والارتفاع واحسب المساحة بالمعادلة ($W \times H$) واعرض الناتج.
   - عند الضغط على `Reset All`: امسح حقول الإدخال الثلاثة وأعد لابلز النتائج إلى `?`.

---

## 3. دليل الحلول بطريقة الملاحة المكتبية (Step-by-Step Navigation Solutions)

---

### حل السؤال الأول (Authentication Screen)

#### الخطوة 1 — إنشاء المسرح والشبكة
1. افتح الملف: [`01-UI-AND-STAGE/StageAndSceneSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/01-UI-AND-STAGE/StageAndSceneSnippets.md).
2. انسخ سنيبت `[UI-APP-01]`. غير العنوان إلى `"Student Portal Login"` والأبعاد إلى `(650, 450)`.
3. افتح الملف: [`04-LAYOUTS/GridPaneSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS/GridPaneSnippets.md).
4. انسخ سنيبت `[LAY-GRID-01]` واضبط المسافات بـ 15 والمحاذاة في المنتصف.

#### الخطوة 2 — تعريف العناصر والـ Alerts
1. افتح الملف: [`02-CONTROLS/BasicControlsSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS/BasicControlsSnippets.md).
   - انسخ `[CTRL-LABEL-01]` لتعريف نصوص `userLabel` و `passLabel`.
   - انسخ `[CTRL-TEXT-01]` لتعريف حقل `userField`.
   - انسخ `[CTRL-PASS-01]` لتعريف حقل `passField`.
   - انسخ `[CTRL-BTN-01]` لتعريف زري `loginButton` و `clearButton`.
2. افتح الملف: [`06-DIALOGS-AND-ALERTS/AlertSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/06-DIALOGS-AND-ALERTS/AlertSnippets.md).
   - انسخ `[DLG-INFO-01]` لإنشاء `successAlert` واضبط العنوان `"Access"` والنص `"Valid Login"`.
   - انسخ `[DLG-ERR-01]` لإنشاء `failAlert` واضبط العنوان `"Access"` والنص `"Invalid Username or Password"`.

#### الخطوة 3 — رص العناصر في الشبكة
1. أضف `userLabel` في `(0, 0)` و `userField` في `(1, 0)`.
2. أضف `passLabel` في `(0, 1)` و `passField` في `(1, 1)`.
3. أضف `loginButton` في `(0, 2)` و `clearButton` في `(1, 2)`.

#### الخطوة 4 — برمجة الأحداث
1. افتح الملف: [`03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md).
2. طبق سنيبت `[EVT-VALID-01]` داخل `loginButton.setOnAction(e -> ...)`:
   ```java
   if (userField.getText().equals("admin") && passField.getText().equals("javafx2026")) {
       successAlert.show();
   } else {
       failAlert.show();
   }
   ```
3. افتح الملف: [`03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md).
4. طبق سنيبت `[EVT-CLEAR-01]` لمسح الحقلين `userField.clear(); passField.clear();`.

#### الخطوة 5 — التحقق والتشغيل
- تأكد من وجود استيرادات `javafx.scene.control.*` و `javafx.scene.layout.*`.
- شغل البرنامج بالضغط على `Shift + F6` وتأكد من عمل الزرين والـ Alerts.

---

### حل السؤال الثاني (Geometry & Calculations)

#### الخطوة 1 — إنشاء شبكة الحسابات وعنوان الامتداد (Colspan)
1. افتح الملف: [`04-LAYOUTS/GridPaneSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS/GridPaneSnippets.md).
2. أنشئ شبكة جديدة `GridPane calcGrid = new GridPane();` واضبط مسافاتها بـ 12 ومحاذاتها بالمنتصف.
3. انسخ سنيبت `[LAY-SPAN-01]` لإضافة عنوان ممتد على عمودين:
   `calcGrid.add(titleLabel, 0, 0, 2, 1);`

#### الخطوة 2 — تعريف حقول وأزرار المربع والمستطيل
1. افتح الملف: [`02-CONTROLS/BasicControlsSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS/BasicControlsSnippets.md).
   - عرف لابل الضلع `sideLabel` وحقله `sideField`.
   - عرف زر مساحة المربع `calcSquareBtn` ولابل الناتج `squareResultLabel = new Label("?");`.
   - عرف لابل العرض والارتفاع `widthLabel`, `heightLabel` وحقولهما `widthField`, `heightField`.
   - عرف زر مساحة المستطيل `calcRectBtn` ولابل الناتج `rectResultLabel = new Label("?");`.
   - عرف زر المسح الشامل `resetAllBtn = new Button("Reset All");`.

#### الخطوة 3 — رص العناصر في الشبكة
1. صف 1: الضلع `(0, 1)` وحقله `(1, 1)`.
2. صف 2: زر مساحة المربع `(0, 2)` ولابل نتيجته `(1, 2)`.
3. صف 3: العرض `(0, 3)` وحقله `(1, 3)`.
4. صف 4: الارتفاع `(0, 4)` وحقله `(1, 4)`.
5. صف 5: زر مساحة المستطيل `(0, 5)` ولابل نتيجته `(1, 5)`.
6. صف 6: زر `resetAllBtn` ممتداً على عمودين `(0, 6, 2, 1)`.

#### الخطوة 4 — برمجة الأحداث والمعادلات
1. افتح الملف: [`03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md).
2. طبق سنيبت `[EVT-MATH-01]`:
   - لحساب المربع:
     ```java
     calcSquareBtn.setOnAction(e -> {
         int s = Integer.parseInt(sideField.getText());
         int area = s * s;
         squareResultLabel.setText(area + "");
     });
     ```
   - لحساب المستطيل:
     ```java
     calcRectBtn.setOnAction(e -> {
         int w = Integer.parseInt(widthField.getText());
         int h = Integer.parseInt(heightField.getText());
         int area = w * h;
         rectResultLabel.setText(area + "");
     });
     ```
3. افتح الملف: [`03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md).
4. طبق سنيبت `[EVT-CLEAR-01]` لزر `resetAllBtn`:
   ```java
   resetAllBtn.setOnAction(e -> {
       sideField.clear();
       widthField.clear();
       heightField.clear();
       squareResultLabel.setText("?");
       rectResultLabel.setText("?");
   });
   ```

#### الخطوة 5 — العرض والتأكد النهائي
- اربط `calcGrid` بالمشهد `Scene` وأظهر النافذة عبر `primaryStage.show()`.
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/11-EXPECTED-EXAM-QUESTIONS">11-EXPECTED-EXAM-QUESTIONS</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/11-EXPECTED-EXAM-QUESTIONS/04-MOCK-EXAMS">04-MOCK-EXAMS</a> ⬅️ <b>MOCK-EXAM-01</b>
</div>

# النموذج الامتحاني الأول لمادة JavaFX (Mock Exam 01)

`PRACTICE MOCK EXAM - NOT A CONFIRMED OFFICIAL EXAM`

---

## 1. بيانات الامتحان والتعليمات العامة

- **المقرر:** برمجة الواجهات الرسومية (JavaFX Practical Exam).
- **الزمن المتاح:** 50 دقيقة.
- **الدرجة الكلية:** 20 درجة.
- **طبيعة الامتحان:** كتاب مفتوح (Open-Book Practical Examination).
- **البيئة المعتمدة:** NetBeans IDE / Java JDK.

### تعليمات للطالب:
1. قم بإنشاء مشروع JavaFX Application جديد باسمك أو رقم جلوسك.
2. احرص على استخدام تخطيط `GridPane` وتنسيق العناصر في منتصف الشاشة بمسافات مناسبة.
3. التزم بتسمية المتغيرات والأزرار كما هو محدد في نص الأسئلة.
4. يمنع منعاً باتاً استيراد كلاسات من حزمة `java.awt`.
5. حلول الأسئلة التفصيلية خطوة بخطوة بطريقة الملاحة المكتبية موجودة في نهاية هذا الملف.

---

## 2. ورقة الأسئلة (Exam Questions)

### السؤال الأول [8 درجات] - واجهة تسجيل الدخول والتحقق (Authentication Screen)
صمم تطبيق JavaFX بنافذة أبعادها (650x450) وعنوان `"Student Portal Login"`:
1. **عناصر الواجهة (3 درجات):**
   - شبكة `GridPane` بمسافات أفقية ورأسية 15 ومحاذاة بالمنتصف.
   - حقل لاسم المستخدم مع لابل مناسب (`Username:`).
   - حقل لكلمة المرور مشفر (`Password:`) مع لابل مناسب.
   - زر للدخول (`Login`) وزر للمسح (`Clear`).
2. **برمجة الأحداث والتنبيهات (5 درجات):**
   - عند الضغط على زر `Login`: افحص هل اسم المستخدم يساوي `"admin"` وكلمة المرور تساوي `"javafx2026"`.
     - إذا كانت البيانات صحيحة: أظهر نافذة تنبيه `Alert` من نوع `INFORMATION` بعنوان `"Access"` ومحتوى `"Valid Login"`.
     - إذا كانت البيانات غير مطابقة: أظهر نافذة تنبيه `Alert` من نوع `ERROR` بعنوان `"Access"` ومحتوى `"Invalid Username or Password"`.
   - عند الضغط على زر `Clear`: قم بتفريغ حقل الاسم وحقل كلمة المرور.

---

### السؤال الثاني [12 درجة] - حاسبة الأشكال الهندسية ومحيط المربع (Geometry & Calculations)
في نفس التطبيق أو في شاشة منفصلة، قم بإنشاء نافذة لحساب خصائص المربع والمستطيل:
1. **عناصر وتخطيط لوحة الحساب (4 درجات):**
   - عنوان رئيسي `"Square & Rectangle Area Calculator"` يمتد على عمودين (Colspan = 2).
   - حقل إدخال طول ضلع المربع (`Side Length:`).
   - زر `"Calculate Square Area"` ولابل لعرض الناتج يبدأ بالقيمة `?`.
   - حقلين إضافيين للمستطيل (`Width:` و `Height:`).
   - زر `"Calculate Rectangle Area"` ولابل لعرض الناتج.
   - زر `"Reset All"` لمسح كافة الحقول وإعادة نواتج اللابل إلى `?`.
2. **برمجة العمليات الحسابية (8 درجات):**
   - عند الضغط على زر مساحة المربع: اقرأ طول الضلع واحسب المساحة بالمعادلة ($S \times S$) واعرض الناتج على اللابل.
   - عند الضغط على زر مساحة المستطيل: اقرأ العرض والارتفاع واحسب المساحة بالمعادلة ($W \times H$) واعرض الناتج.
   - عند الضغط على `Reset All`: امسح حقول الإدخال الثلاثة وأعد لابلز النتائج إلى `?`.

---

## 3. دليل الحلول بطريقة الملاحة المكتبية (Step-by-Step Navigation Solutions)

---

### حل السؤال الأول (Authentication Screen)

#### الخطوة 1 — إنشاء المسرح والشبكة
1. افتح الملف: [`01-UI-AND-STAGE/StageAndSceneSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/01-UI-AND-STAGE/StageAndSceneSnippets.md).
2. انسخ سنيبت `[UI-APP-01]`. غير العنوان إلى `"Student Portal Login"` والأبعاد إلى `(650, 450)`.
3. افتح الملف: [`04-LAYOUTS/GridPaneSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS/GridPaneSnippets.md).
4. انسخ سنيبت `[LAY-GRID-01]` واضبط المسافات بـ 15 والمحاذاة في المنتصف.

#### الخطوة 2 — تعريف العناصر والـ Alerts
1. افتح الملف: [`02-CONTROLS/BasicControlsSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS/BasicControlsSnippets.md).
   - انسخ `[CTRL-LABEL-01]` لتعريف نصوص `userLabel` و `passLabel`.
   - انسخ `[CTRL-TEXT-01]` لتعريف حقل `userField`.
   - انسخ `[CTRL-PASS-01]` لتعريف حقل `passField`.
   - انسخ `[CTRL-BTN-01]` لتعريف زري `loginButton` و `clearButton`.
2. افتح الملف: [`06-DIALOGS-AND-ALERTS/AlertSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/06-DIALOGS-AND-ALERTS/AlertSnippets.md).
   - انسخ `[DLG-INFO-01]` لإنشاء `successAlert` واضبط العنوان `"Access"` والنص `"Valid Login"`.
   - انسخ `[DLG-ERR-01]` لإنشاء `failAlert` واضبط العنوان `"Access"` والنص `"Invalid Username or Password"`.

#### الخطوة 3 — رص العناصر في الشبكة
1. أضف `userLabel` في `(0, 0)` و `userField` في `(1, 0)`.
2. أضف `passLabel` في `(0, 1)` و `passField` في `(1, 1)`.
3. أضف `loginButton` في `(0, 2)` و `clearButton` في `(1, 2)`.

#### الخطوة 4 — برمجة الأحداث
1. افتح الملف: [`03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md).
2. طبق سنيبت `[EVT-VALID-01]` داخل `loginButton.setOnAction(e -> ...)`:
<div dir="ltr" style="direction: ltr; text-align: left; margin: 10px 0;">
```java
if (userField.getText().equals("admin") && passField.getText().equals("javafx2026")) {
    successAlert.show();
} else {
    failAlert.show();
}
```
</div>
3. افتح الملف: [`03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ButtonAndInputEventSnippets.md).
4. طبق سنيبت `[EVT-CLEAR-01]` لمسح الحقلين `userField.clear(); passField.clear();`.

---

### حل السؤال الثاني (Geometry & Calculations)

#### الخطوة 1 — إنشاء شبكة الحسابات وعنوان الامتداد (Colspan)
1. افتح الملف: [`04-LAYOUTS/GridPaneSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS/GridPaneSnippets.md).
2. أنشئ شبكة جديدة `GridPane calcGrid = new GridPane();` واضبط مسافاتها بـ 12 ومحاذاتها بالمنتصف.
3. انسخ سنيبت `[LAY-SPAN-01]` لإضافة عنوان ممتد على عمودين: `calcGrid.add(titleLabel, 0, 0, 2, 1);`.

#### الخطوة 2 — برمجة الأحداث والمعادلات
1. افتح الملف: [`03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS/ValidationAndMathEventSnippets.md).
2. طبق سنيبت `[EVT-MATH-01]`:
<div dir="ltr" style="direction: ltr; text-align: left; margin: 10px 0;">
```java
calcSquareBtn.setOnAction(e -> {
    int s = Integer.parseInt(sideField.getText());
    int area = s * s;
    squareResultLabel.setText(area + "");
});

calcRectBtn.setOnAction(e -> {
    int w = Integer.parseInt(widthField.getText());
    int h = Integer.parseInt(heightField.getText());
    int area = w * h;
    rectResultLabel.setText(area + "");
});
```
</div>
3. زر المسح:
<div dir="ltr" style="direction: ltr; text-align: left; margin: 10px 0;">
```java
resetAllBtn.setOnAction(e -> {
    sideField.clear();
    widthField.clear();
    heightField.clear();
    squareResultLabel.setText("?");
    rectResultLabel.setText("?");
});
```
</div>

---

## روابط المجلدات ذات الصلة:
- 📁 [**04-MOCK-EXAMS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/11-EXPECTED-EXAM-QUESTIONS/04-MOCK-EXAMS)
- 📁 [**النموذج الثاني MOCK-EXAM-02.md**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/11-EXPECTED-EXAM-QUESTIONS/04-MOCK-EXAMS/MOCK-EXAM-02.md)

</div>

