# الدليل الشامل للامتحان العملي (JavaFX Exam Manual)

هذا الدليل يشرح لك كل ما تحتاجه للتعامل مع بيئة الامتحان العملي لمادة JavaFX في الكلية، من أول فتح برنامج NetBeans وحتى تسليم المشروع بنجاح.

---

## 1. فلسفة الامتحان العملي ومطالب الممتحن

في الامتحان العملي، الممتحن لا يطلب منك إنشاء نظام برمجي معقد بملايين السطور. الممتحن يريد التأكد من ثلاثة أمور محددة في وقت الامتحان (غالبًا 45 إلى 60 دقيقة):

1. **القدرة على تكوين واجهة مستخدم متناسقة (GUI Structure):**
   - هل وضعت العناصر في الحاوية المناسبة؟
   - هل استخدمت `GridPane` بصفوف وأعمدة صحيحة؟
   - هل الشاشة منتصفة في النافذة ومنسقة بمسافات (`setHgap`, `setVgap`)؟
2. **التعامل مع الأحداث والمدخلات (Event Handling & Input Processing):**
   - هل تعرف كيف تقرأ القيمة من الـ `TextField` باستخدام `.getText()`؟
   - هل تعرف كيف تحول النص إلى رقم عبر `Integer.parseInt` أو `Double.parseDouble` بدون أن ينهار البرنامج؟
   - هل تعرف كيف تعرض الناتج على `Label` أو داخل `Alert`؟
3. **التحقق من صحة البيانات (Data Validation & Alerts):**
   - هل يمكنك كتابة جملة `if-else` لفحص تطابق اسم المستخدم وكلمة المرور، أو التأكد من إدخال البيانات؟

---

## 2. البيئة القياسية في معامل الكلية وطريقة إنشاء المشروع

معظم معامل الكليات تستخدم برنامج **NetBeans IDE 8.2** أو ما يعادله مع **Java JDK 8**.
في هذه البيئة، تكون مكتبات JavaFX مدمجة جاهزة ولا تحتاج إلى إعدادات وحدات (Modular flags) معقدة.

### خطوات إنشاء المشروع في الامتحان:
1. أول حاجة: افتح NetBeans واضغط على **File -> New Project**.
2. بعدها: اختر من الفئات **JavaFX** ومن اليمين اختر **JavaFX Application** واضغط Next.
3. وبعدين: اكتب اسم المشروع (مثلاً `ExamProject` أو رقم جلوسك) ثم اضغط Finish.
4. وآخر حاجة: ستجد الكلاس الرئيسي جاهزًا ويمتد من `Application` وفيه دالة `start(Stage primaryStage)`.

---

## 3. شرح الحاويات وتنسيق الشاشات (Layout Management)

### 3.1 شبكة GridPane (الملك في جميع السكاشن)
هي الحاوية التي ركز عليها المعيد بنسبة 90% في الكورس، لأنها ترتب العناصر في شكل شبكة من الأعمدة والصفوف.

- **كيف تعد الشبكة؟**
  ```java
  GridPane grid = new GridPane();
  grid.setHgap(15);               // مسافة أفقية بين الأعمدة
  grid.setVgap(15);               // مسافة رأسية بين الصفوف
  grid.setAlignment(Pos.CENTER);   // وضع الشبكة في منتصف النافذة
  ```

- **قاعدة الإضافة الذهبية:**
  `grid.add(العنصر, رقم_العمود, رقم_الصف);`
  - تذكر: العمود يبدأ من 0 (يسار) والصف يبدأ من 0 (أعلى).
  - مثال:
    - `grid.add(nameLabel, 0, 0);` -> العمود الأول، الصف الأول.
    - `grid.add(nameTextField, 1, 0);` -> العمود الثاني، الصف الأول.
    - `grid.add(passwordLabel, 0, 1);` -> العمود الأول، الصف الثاني.
    - `grid.add(passwordField, 1, 1);` -> العمود الثاني، الصف الثاني.

- **دمج الأعمدة (Colspan):**
  لو أردت أن يأخذ العنوان أو الزر مساحة عمودين معًا:
  `grid.add(rectLabel, 0, 0, 2, 1);`
  *(الرقم 2 هنا يعني امتداد لعمودين، و 1 يعني صف واحد).*

### 3.2 دمج التخطيطات (Composite Layouts)
في سكشن 3، استخدم المعيد تخطيطات مدمجة:
- كل شكل هندسي تم تصميمه في `GridPane` منفصل.
- تم تجميع الشبكات في `VBox` (حاوية عمودية):
  ```java
  VBox vbox = new VBox(c, sq); // الحاوية الأولى والحاوية الثانية
  ```
- ثم تم تجميع الـ GridPane الرئيسي والـ VBox داخل `FlowPane`:
  ```java
  FlowPane flow = new FlowPane(gridpane, vbox);
  ```

---

## 4. أسرار التفاعل والأحداث (Events & Actions)

### 4.1 كتابة الحدث بأسلوب Lambda (الأسرع والأقل أخطاء)
بدل كتابة كلاس داخلي طويل، استخدم السطر السحري الذي درسته:
```java
myButton.setOnAction(e -> {
    // كود الحدث هنا
});
```

### 4.2 قراءة وتفريغ الحقول
- قراءة نص: `String text = myTextField.getText();`
- كتابة نص: `myTextField.setText("الناتج: " + value);`
- مسح النص: `myTextField.clear();`
- منع المستخدم من تعديل حقل الناتج: `myTextField.setEditable(false);`

### 4.3 تحويل النصوص إلى أرقام للحسابات
إذا كان لديك حقلين للعرض والارتفاع وتريد حساب المساحة:
```java
int w = Integer.parseInt(widthField.getText());
int h = Integer.parseInt(heightField.getText());
int area = w * h;
resultLabel.setText(area + ""); // تحويل الرقم لنص بإضافة ""
```
*ملاحظة: إذا كانت الحسابات تحتوي على كسور (مثل الدائرة والمحيط مع Math.PI):*
```java
double r = Double.parseDouble(radiusField.getText());
double area = Math.PI * r * r;
resultLabel.setText(area + "");
```

---

## 5. رسائل التنبيه والدايلوج (Alerts)

تأكد من معرفة نوعين من التنبيهات وردا في السكاشن:

### 5.1 رسالة نجاح / معلومات (Information Alert)
```java
Alert alert = new Alert(Alert.AlertType.INFORMATION);
alert.setTitle("Success");
alert.setContentText("Valid Login");
alert.show();
```

### 5.2 رسالة خطأ (Error Alert)
```java
Alert alert = new Alert(Alert.AlertType.ERROR);
alert.setTitle("Error");
alert.setContentText("Invalid Login");
alert.show();
```

---

## 6. استراتيجية إدارة الوقت وتفادي الأخطاء في الامتحان

1. **لا تبدأ بكتابة الكود فوراً:** خذ دقيقتين لقراءة السؤال وتحديد عدد الـ Labels والـ TextFields والأزرار المطلوبة.
2. **رسم سريع في المسودة:** ارسم جدولاً بسيطاً (العمود 0 والعمود 1) وضع فيه أماكن العناصر حتى لا تخطئ في إحداثيات `grid.add`.
3. **ابدأ بنسخ الهيكل الأساسي:** انسخ كود الكلاس الأساسي والمسرح والمشهد من التولكيت.
4. **تأكد من التشغيل المبدئي:** شغل المشروع فور بناء الواجهة للتأكد من ظهورها بشكل صحيح قبل كتابة كود العمليات الحسابية أو التحقق.
5. **أضف الأحداث واحداً تلو الآخر:** اختبر كل زر فور الانتهاء من كتابة حدثه.
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ <b>المانوال الشامل للامتحان (EXAM-MANUAL)</b>
</div>

# الدليل الشامل للامتحان العملي (JavaFX Exam Manual)

هذا الدليل يشرح لك كل ما تحتاجه للتعامل مع بيئة الامتحان العملي لمادة JavaFX في الكلية، من أول فتح برنامج NetBeans وحتى تسليم المشروع بنجاح.

---

## 1. فلسفة الامتحان العملي ومطالب الممتحن

في الامتحان العملي، الممتحن لا يطلب منك إنشاء نظام برمجي معقد بملايين السطور. الممتحن يريد التأكد من ثلاثة أمور محددة في وقت الامتحان (غالبًا 45 إلى 60 دقيقة):

1. **القدرة على تكوين واجهة مستخدم متناسقة (GUI Structure):**
   - هل وضعت العناصر في الحاوية المناسبة؟
   - هل استخدمت `GridPane` بصفوف وأعمدة صحيحة؟
   - هل الشاشة منتصفة في النافذة ومنسقة بمسافات (`setHgap`, `setVgap`)؟
2. **التعامل مع الأحداث والمدخلات (Event Handling & Input Processing):**
   - هل تعرف كيف تقرأ القيمة من الـ `TextField` باستخدام `.getText()`؟
   - هل تعرف كيف تحول النص إلى رقم عبر `Integer.parseInt` أو `Double.parseDouble` بدون أن ينهار البرنامج؟
   - هل تعرف كيف تعرض الناتج على `Label` أو داخل `Alert`؟
3. **التحقق من صحة البيانات (Data Validation & Alerts):**
   - هل يمكنك كتابة جملة `if-else` لفحص تطابق اسم المستخدم وكلمة المرور، أو التأكد من إدخال البيانات؟

---

## 2. البيئة القياسية في معامل الكلية وطريقة إنشاء المشروع

معظم معامل الكليات تستخدم برنامج **NetBeans IDE 8.2** أو ما يعادله مع **Java JDK 8**.
في هذه البيئة، تكون مكتبات JavaFX مدمجة جاهزة ولا تحتاج إلى إعدادات وحدات (Modular flags) معقدة.

### خطوات إنشاء المشروع في الامتحان:
1. أول حاجة: افتح NetBeans واضغط على **File -> New Project**.
2. بعدها: اختر من الفئات **JavaFX** ومن اليمين اختر **JavaFX Application** واضغط Next.
3. وبعدين: اكتب اسم المشروع (مثلاً `ExamProject` أو رقم جلوسك) ثم اضغط Finish.
4. وآخر حاجة: ستجد الكلاس الرئيسي جاهزًا ويمتد من `Application` وفيه دالة `start(Stage primaryStage)`.

---

## 3. شرح الحاويات وتنسيق الشاشات (Layout Management)

### 3.1 شبكة GridPane (الملك في جميع السكاشن)
هي الحاوية التي ركز عليها المعيد بنسبة 90% في الكورس، لأنها ترتب العناصر في شكل شبكة من الأعمدة والصفوف.

- **كيف تعد الشبكة؟**

<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #2d3748; color: #e2e8f0; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center;">
<span>GridPane Configuration</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #4a5568; color: white; border: none; padding: 3px 10px; border-radius: 4px; cursor: pointer; font-size: 12px;">📋 Copy</button>
</div>

```java
GridPane grid = new GridPane();
grid.setHgap(15);               // مسافة أفقية بين الأعمدة
grid.setVgap(15);               // مسافة رأسية بين الصفوف
grid.setAlignment(Pos.CENTER);   // وضع الشبكة في منتصف النافذة
```
</div>

- **قاعدة الإضافة الذهبية:**
  `grid.add(العنصر, رقم_العمود, رقم_الصف);`
  - تذكر: العمود يبدأ من 0 (يسار) والصف يبدأ من 0 (أعلى).
  - مثال:
    - `grid.add(nameLabel, 0, 0);` -> العمود الأول، الصف الأول.
    - `grid.add(nameTextField, 1, 0);` -> العمود الثاني، الصف الأول.
    - `grid.add(passwordLabel, 0, 1);` -> العمود الأول، الصف الثاني.
    - `grid.add(passwordField, 1, 1);` -> العمود الثاني، الصف الثاني.

- **دمج الأعمدة (Colspan):**
  لو أردت أن يأخذ العنوان أو الزر مساحة عمودين معًا:
  `grid.add(rectLabel, 0, 0, 2, 1);`
  *(الرقم 2 هنا يعني امتداد لعمودين، و 1 يعني صف واحد).*

### 3.2 دمج التخطيطات (Composite Layouts)
في سكشن 3، استخدم المعيد تخطيطات مدمجة:
- كل شكل هندسي تم تصميمه في `GridPane` منفصل.
- تم تجميع الشبكات في `VBox` (حاوية عمودية):

<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #2d3748; color: #e2e8f0; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center;">
<span>Composite Layout Integration</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #4a5568; color: white; border: none; padding: 3px 10px; border-radius: 4px; cursor: pointer; font-size: 12px;">📋 Copy</button>
</div>

```java
VBox vbox = new VBox(c, sq); // الحاوية الأولى والحاوية الثانية
FlowPane flow = new FlowPane(gridpane, vbox);
```
</div>

---

## 4. أسرار التفاعل والأحداث (Events & Actions)

### 4.1 كتابة الحدث بأسلوب Lambda (الأسرع والأقل أخطاء)
بدل كتابة كلاس داخلي طويل، استخدم السطر السحري الذي درسته:

<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #2d3748; color: #e2e8f0; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center;">
<span>Lambda Event Handler</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #4a5568; color: white; border: none; padding: 3px 10px; border-radius: 4px; cursor: pointer; font-size: 12px;">📋 Copy</button>
</div>

```java
myButton.setOnAction(e -> {
    // كود الحدث هنا
});
```
</div>

### 4.2 قراءة وتفريغ الحقول
- قراءة نص: `String text = myTextField.getText();`
- كتابة نص: `myTextField.setText("الناتج: " + value);`
- مسح النص: `myTextField.clear();`
- منع المستخدم من تعديل حقل الناتج: `myTextField.setEditable(false);`

### 4.3 تحويل النصوص إلى أرقام للحسابات
إذا كان لديك حقلين للعرض والارتفاع وتريد حساب المساحة:

<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #2d3748; color: #e2e8f0; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center;">
<span>Number Parsing & Calculation</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #4a5568; color: white; border: none; padding: 3px 10px; border-radius: 4px; cursor: pointer; font-size: 12px;">📋 Copy</button>
</div>

```java
int w = Integer.parseInt(widthField.getText());
int h = Integer.parseInt(heightField.getText());
int area = w * h;
resultLabel.setText(area + ""); // تحويل الرقم لنص بإضافة ""
```
</div>

---

## 5. رسائل التنبيه والدايلوج (Alerts)

تأكد من معرفة نوعين من التنبيهات وردا في السكاشن:

### 5.1 رسالة نجاح / معلومات (Information Alert)
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #2d3748; color: #e2e8f0; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center;">
<span>Information Alert</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #4a5568; color: white; border: none; padding: 3px 10px; border-radius: 4px; cursor: pointer; font-size: 12px;">📋 Copy</button>
</div>

```java
Alert alert = new Alert(Alert.AlertType.INFORMATION);
alert.setTitle("Success");
alert.setContentText("Valid Login");
alert.show();
```
</div>

### 5.2 رسالة خطأ (Error Alert)
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #2d3748; color: #e2e8f0; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center;">
<span>Error Alert</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #4a5568; color: white; border: none; padding: 3px 10px; border-radius: 4px; cursor: pointer; font-size: 12px;">📋 Copy</button>
</div>

```java
Alert alert = new Alert(Alert.AlertType.ERROR);
alert.setTitle("Error");
alert.setContentText("Invalid Login");
alert.show();
```
</div>

---

## 6. استراتيجية إدارة الوقت وتفادي الأخطاء في الامتحان

1. **لا تبدأ بكتابة الكود فوراً:** خذ دقيقتين لقراءة السؤال وتحديد عدد الـ Labels والـ TextFields والأزرار المطلوبة.
2. **رسم سريع في المسودة:** ارسم جدولاً بسيطاً (العمود 0 والعمود 1) وضع فيه أماكن العناصر حتى لا تخطئ في إحداثيات `grid.add`.
3. **ابدأ بنسخ الهيكل الأساسي:** انسخ كود الكلاس الأساسي والمسرح والمشهد من التولكيت.
4. **تأكد من التشغيل المبدئي:** شغل المشروع فور بناء الواجهة للتأكد من ظهورها بشكل صحيح قبل كتابة كود العمليات الحسابية أو التحقق.
5. **أضف الأحداث واحداً تلو الآخر:** اختبر كل زر فور الانتهاء من كتابة حدثه.

---

## 7. روابط المجلدات المباشرة
- 📁 [**01-UI-AND-STAGE**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/01-UI-AND-STAGE)
- 📁 [**02-CONTROLS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS)
- 📁 [**03-EVENTS-AND-ACTIONS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS)
- 📁 [**04-LAYOUTS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS)
- 📁 [**06-DIALOGS-AND-ALERTS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/06-DIALOGS-AND-ALERTS)
- 📁 [**11-EXPECTED-EXAM-QUESTIONS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/11-EXPECTED-EXAM-QUESTIONS)

</div>

