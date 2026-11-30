# أشهر أخطاء الامتحان وكيفية علاجها في دقيقة (Common Errors & Fixes)

أثناء الامتحان العملي وتحت ضغط الوقت، قد تظهر لك أخطاء غير متوقعة. هذا الدليل يوضح لك أشهر 7 أخطاء تقع في امتحانات JavaFX وكيف تعالج كل خطأ في أقل من دقيقة.

---

### 1. الشاشة لا تظهر إطلاقاً والبرنامج ينتهي فوراً (Process Finished)
- **السبب:** نسيان استدعاء دالة العرض.
- **الحل:** تأكد من وجود السطر التالي في نهاية دالة `start`:
  ```java
  primaryStage.show();
  ```

---

### 2. خطأ: `NumberFormatException: For input string: ""`
- **السبب:** قمت بالضغط على زر الحساب (Area أو Sum) بينما حقل الإدخال فارغ، فدالة `Integer.parseInt("")` تفشل.
- **الحل:**
  1. أثناء تجربة البرنامج في الامتحان، اكتب أرقاماً في الحقول قبل الضغط على الزر.
  2. أو أضف فحصاً بسيطاً:
     ```java
     if (!widthField.getText().isEmpty() && !hField.getText().isEmpty()) {
         int w = Integer.parseInt(widthField.getText());
         int h = Integer.parseInt(hField.getText());
         // الحساب هنا
     }
     ```

---

### 3. إحداثيات العناصر ملخبطة والعناصر متراكمة فوق بعض في الـ GridPane
- **السبب:** كتابة رقم الصف قبل رقم العمود أو تكرار نفس الإحداثيات لعنصرين.
- **الحل:**
  تذكر أن الترتيب الإجباري في `gridpane.add` هو:
  `gridpane.add(العنصر, رقم_العمود, رقم_الصف);`
  - العمود 0 دائمًا للـ Labels (على الشمال).
  - العمود 1 دائمًا للـ TextFields (على اليمين).
  - الصفوف تزيد لأسفل: 0، 1، 2، 3...

---

### 4. أزرار الراديو يمكن اختيارها جميعاً في نفس الوقت (Male & Female معاً)
- **السبب:** نسيت ربط أزرار الراديو بنفس كائن الـ `ToggleGroup`.
- **الحل:**
  تأكد من وجود الأسطر التالية:
  ```java
  ToggleGroup group = new ToggleGroup();
  maleRadio.setToggleGroup(group);
  femaleRadio.setToggleGroup(group);
  ```

---

### 5. خطأ: `IllegalArgumentException: Children: duplicate children added`
- **السبب:** قمت بإضافة نفس العنصر (نفس الـ Label أو Button) مرتين إلى الحاوية أو حاويتين مختلفتين.
- **الحل:** في JavaFX لا يمكن للعنصر أن يضاف إلا مرة واحدة في مكان واحد. راجع سطور `gridpane.add` وتأكد أن كل عنصر يضاف مرة واحدة فقط.

---

### 6. خطأ استيراد AWT بدلاً من JavaFX
- **السبب:** عند عمل `Ctrl + Shift + I` قمت باختيار `java.awt.Button` أو `java.awt.Label`.
- **الحل:**
  امسح أي سطر استيراد فيه كلمة `awt` من أعلى الملف، واستبدله بـ:
  ```java
  import javafx.scene.control.*;
  ```

---

### 7. الـ Alert تم إنشاؤه ولكن لا يظهر عند الضغط على الزر
- **السبب:** كتابة كود الـ Alert ولكن نسيان استدعاء `.show()`.
- **الحل:**
  تأكد من كتابة:
  ```java
  alertvalid.show();
  ```
  داخل كود حدث الزر `setOnAction(e -> { ... });`.
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/10-QUICK-REFERENCE">10-QUICK-REFERENCE</a> ⬅️ <b>أشهر الأخطاء وحلولها (COMMON-ERRORS)</b>
</div>

# أشهر أخطاء الامتحان وكيفية علاجها في دقيقة (Common Errors & Fixes)

أثناء الامتحان العملي وتحت ضغط الوقت، قد تظهر لك أخطاء غير متوقعة. هذا الدليل يوضح لك أشهر 7 أخطاء تقع في امتحانات JavaFX وكيف تعالج كل خطأ في أقل من دقيقة.

---

### 1. الشاشة لا تظهر إطلاقاً والبرنامج ينتهي فوراً (Process Finished)
- **السبب:** نسيان استدعاء دالة العرض.
- **الحل:** تأكد من وجود السطر التالي في نهاية دالة `start`:
<div dir="ltr" style="direction: ltr; text-align: left; margin: 10px 0;">
```java
primaryStage.show();
```
</div>

---

### 2. خطأ: `NumberFormatException: For input string: ""`
- **السبب:** قمت بالضغط على زر الحساب (Area أو Sum) بينما حقل الإدخال فارغ، فدالة `Integer.parseInt("")` تفشل.
- **الحل:**
  1. أثناء تجربة البرنامج في الامتحان، اكتب أرقاماً في الحقول قبل الضغط على الزر.
  2. أو أضف فحصاً بسيطاً:
<div dir="ltr" style="direction: ltr; text-align: left; margin: 10px 0;">
```java
if (!widthField.getText().isEmpty() && !hField.getText().isEmpty()) {
    int w = Integer.parseInt(widthField.getText());
    int h = Integer.parseInt(hField.getText());
    // الحساب هنا
}
```
</div>

---

### 3. إحداثيات العناصر ملخبطة والعناصر متراكمة فوق بعض في الـ GridPane
- **السبب:** كتابة رقم الصف قبل رقم العمود أو تكرار نفس الإحداثيات لعنصرين.
- **الحل:**
  تذكر أن الترتيب الإجباري في `gridpane.add` هو:
  `gridpane.add(العنصر, رقم_العمود, رقم_الصف);`
  - العمود 0 دائمًا للـ Labels (على الشمال).
  - العمود 1 دائمًا للـ TextFields (على اليمين).
  - الصفوف تزيد لأسفل: 0، 1، 2، 3...

---

### 4. أزرار الراديو يمكن اختيارها جميعاً في نفس الوقت (Male & Female معاً)
- **السبب:** نسيت ربط أزرار الراديو بنفس كائن الـ `ToggleGroup`.
- **الحل:**
  تأكد من وجود الأسطر التالية:
<div dir="ltr" style="direction: ltr; text-align: left; margin: 10px 0;">
```java
ToggleGroup group = new ToggleGroup();
maleRadio.setToggleGroup(group);
femaleRadio.setToggleGroup(group);
```
</div>

---

### 5. خطأ: `IllegalArgumentException: Children: duplicate children added`
- **السبب:** قمت بإضافة نفس العنصر (نفس الـ Label أو Button) مرتين إلى الحاوية أو حاويتين مختلفتين.
- **الحل:** في JavaFX لا يمكن للعنصر أن يضاف إلا مرة واحدة في مكان واحد. راجع سطور `gridpane.add` وتأكد أن كل عنصر يضاف مرة واحدة فقط.

---

### 6. خطأ استيراد AWT بدلاً من JavaFX
- **السبب:** عند عمل `Ctrl + Shift + I` قمت باختيار `java.awt.Button` أو `java.awt.Label`.
- **الحل:**
  امسح أي سطر استيراد فيه كلمة `awt` من أعلى الملف، واستبدله بـ:
<div dir="ltr" style="direction: ltr; text-align: left; margin: 10px 0;">
```java
import javafx.scene.control.*;
```
</div>

---

### 7. الـ Alert تم إنشاؤه ولكن لا يظهر عند الضغط على الزر
- **السبب:** كتابة كود الـ Alert ولكن نسيان استدعاء `.show()`.
- **الحل:**
  تأكد من كتابة:
<div dir="ltr" style="direction: ltr; text-align: left; margin: 10px 0;">
```java
alertvalid.show();
```
</div>
  داخل كود حدث الزر `setOnAction(e -> { ... });`.

---

## روابط المجلدات ذات الصلة:
- 📁 [**10-QUICK-REFERENCE**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/10-QUICK-REFERENCE)
- 📁 [**00-START-HERE/QUICK-START.md**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/QUICK-START.md)

</div>

