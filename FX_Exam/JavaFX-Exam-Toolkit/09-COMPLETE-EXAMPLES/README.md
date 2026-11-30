# دليل الأمثلة المتكاملة الجاهزة للتشغيل (Complete Examples Guide)

يحتوي هذا المجلد على تطبيقات JavaFX برمجية كاملة 100% وجاهزة للتشغيل المباشر داخل NetBeans أو أي بيئة Java. تم بناؤها وتطويرها مباشرة من كود السكاشن وتجميع المهارات المطلوبة في الامتحانات العملية.

---

## 1. فهرس الأمثلة الكاملة

| الملف | اسم التطبيق | السكشن المصدر | المفاهيم المطبقة |
|---|---|---|---|
| [`Example01_LoginForm.java`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES/Example01_LoginForm.java) | شاشة تسجيل الدخول والمسح وقفل الحقل | سكشن 1 (`fx1.txt`) | GridPane, Label, TextField, PasswordField, Button, setAction, getText, setText, clear, setEditable(false) |
| [`Example02_RegistrationValidation.java`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES/Example02_RegistrationValidation.java) | شاشة التسجيل وفحص البيانات مع التنبيهات | سكشن 2 (`fx2.txt`) | RadioButton, ToggleGroup, DatePicker, CheckBox, Alert (INFORMATION/ERROR), Form Validation (if-else) |
| [`Example03_GeometryCalculator.java`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES/Example03_GeometryCalculator.java) | حاسبة الأشكال الهندسية بالتخطيطات المدمجة | سكشن 3 (`fx3.txt`) | GridPane with Colspan (2,1), VBox, FlowPane, Insets.EMPTY, Integer.parseInt, Math.PI, Area & Perimeter |
| [`Example04_StudentGradeSystem.java`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES/Example04_StudentGradeSystem.java) | نظام تقييم ودرجات الطلاب الشامل | تطبيق شامل (Master App) | دمج كل ما سبق: إدخال درجات، التحقق، حساب المجموع، أزرار راديو، تفريغ حقول، وتنبيهات نجاح ورسائل خطأ |

---

## 2. كيفية تشغيل أي مثال في NetBeans خلال الامتحان

1. أول حاجة: افتح مشروعك في NetBeans.
2. بعدها: أنشئ كلاس جديد وضع الكود كاملاً داخله.
3. وبعدين: غير اسم الباكدج في أول سطر ليكون مثل باكدج مشروعك (أو احذف سطر `package examples;`).
4. وآخر حاجة: اضغط كليك يمين على الملف واختر **Run File** (أو `Shift + F6`) وشاهد الشاشة تعمل فوراً.
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES">09-COMPLETE-EXAMPLES</a> ⬅️ <b>دليل الأمثلة الكاملة (README)</b>
</div>

# دليل الأمثلة المتكاملة الجاهزة للتشغيل (Complete Examples Guide)

يحتوي هذا المجلد على تطبيقات JavaFX برمجية كاملة 100% وجاهزة للتشغيل المباشر داخل NetBeans أو أي بيئة Java. تم بناؤها وتطويرها مباشرة من كود السكاشن وتجميع المهارات المطلوبة في الامتحانات العملية.

---

## 1. فهرس الأمثلة الكاملة (اضغط على اسم الملف لفتحه)

| الملف | اسم التطبيق | السكشن المصدر | المفاهيم المطبقة |
|---|---|---|---|
| 📄 [`Example01_LoginForm.java`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES/Example01_LoginForm.java) | شاشة تسجيل الدخول والمسح وقفل الحقل | سكشن 1 (`fx1.txt`) | GridPane, Label, TextField, PasswordField, Button, setAction, getText, setText, clear, setEditable(false) |
| 📄 [`Example02_RegistrationValidation.java`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES/Example02_RegistrationValidation.java) | شاشة التسجيل وفحص البيانات مع التنبيهات | سكشن 2 (`fx2.txt`) | RadioButton, ToggleGroup, DatePicker, CheckBox, Alert (INFORMATION/ERROR), Form Validation (if-else) |
| 📄 [`Example03_GeometryCalculator.java`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES/Example03_GeometryCalculator.java) | حاسبة الأشكال الهندسية بالتخطيطات المدمجة | سكشن 3 (`fx3.txt`) | GridPane with Colspan (2,1), VBox, FlowPane, Insets.EMPTY, Integer.parseInt, Math.PI, Area & Perimeter |
| 📄 [`Example04_StudentGradeSystem.java`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES/Example04_StudentGradeSystem.java) | نظام تقييم ودرجات الطلاب الشامل | تطبيق شامل (Master App) | دمج كل ما سبق: إدخال درجات، التحقق، حساب المجموع، أزرار راديو، تفريغ حقول، وتنبيهات نجاح ورسائل خطأ |

---

## 2. كيفية تشغيل أي مثال في NetBeans خلال الامتحان

1. أول حاجة: افتح مشروعك في NetBeans.
2. بعدها: أنشئ كلاس جديد وضع الكود كاملاً داخله.
3. وبعدين: غير اسم الباكدج في أول سطر ليكون مثل باكدج مشروعك (أو احذف سطر `package examples;`).
4. وآخر حاجة: اضغط كليك يمين على الملف واختر **Run File** (أو `Shift + F6`) وشاهد الشاشة تعمل فوراً.

---

## روابط المجلدات ذات الصلة:
- 📁 [**09-COMPLETE-EXAMPLES الأساسي**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES)
- 📁 [**بنك الأسئلة المتوقعة في 11-EXPECTED-EXAM-QUESTIONS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/11-EXPECTED-EXAM-QUESTIONS)
- 📁 [**ورقة الغش السريعة في 10-QUICK-REFERENCE**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/10-QUICK-REFERENCE)

</div>

