# دليل البداية السريعة للتولكيت (JavaFX Exam Toolkit)

أهلاً بيك في نظام التحضير للامتحان العملي لمادة JavaFX. التولكيت ده معمول ومبني ومجهز مخصوص عشان يساعدك تخلص امتحانك العملي المفتوح (Open-Book Exam) بأعلى درجات ومن غير أي تشتت أو تضييع وقت في كتابة الكود من الصفر أو حل مشاكل الـ Errors.

الكود والمكتبة هنا متجمعة ومستخلصة بالكامل من السكاشن العملية للكورس اللي أخدتها في الكلية:
- سكشن 1: شاشات تسجيل الدخول، عناصر التحكم، التنسيق بشبكة الـ GridPane، وأحداث الأزرار.
- سكشن 2: عناصر الاختيار، التواريخ، مربعات الموافقة، ونوافذ التنبيهات (Alerts).
- سكشن 3: الحسابات الهندسية والرياضية، دمج التخطيطات المعقدة (GridPane + VBox + FlowPane)، والتعامل مع الأرقام.

---

## 1. خريطة مجلدات التولكيت (ازاي تلاقي اللي محتاجه في ثواني)

```text
JavaFX-Exam-Toolkit/
│
├── 00-START-HERE/                  <-- أول مكان تفتحه في الامتحان (الدليل السريع والطوارئ)
│   ├── README.md                   <-- الملف اللي بتقرأه دلوقتي
│   └── QUICK-START.md              <-- جدول الطوارئ: لو طلب منك كذا افتح كذا
│
├── 01-UI-AND-STAGE/                <-- أكواد إنشاء الشاشة والـ Stage والـ Scene
├── 02-CONTROLS/                    <-- أكواد حقول الإدخال، الأزرار، الراديو، التاريخ، الاختيارات
├── 03-EVENTS-AND-ACTIONS/          <-- أكواد الضغط على الزر، الحسابات، تفريغ الحقول، التحقق
├── 04-LAYOUTS/                     <-- تنظيم الشاشة (GridPane، VBox، FlowPane، Span)
├── 05-DATA-AND-COLLECTIONS/        <-- التعامل مع البيانات والقوائم
├── 06-DIALOGS-AND-ALERTS/          <-- رسائل الخطأ والتأكيد والمعلومات (Alerts)
├── 07-CSS-AND-STYLING/             <-- التنسيقات السريعة المباشرة (setStyle)
│
├── 09-COMPLETE-EXAMPLES/           <-- برامج كاملة شغالة تقدر ترنها وتشوفها شغالة قدامك
│
├── 10-QUICK-REFERENCE/             <-- ورقة الغش السريع، جدول كل الـ Imports، وأشهر الأخطاء
│
├── 11-EXPECTED-EXAM-QUESTIONS/     <-- بنك أسئلة الامتحانات المتوقعة ونماذج الامتحانات وحلولها
│
├── EXAM-MANUAL.md                  <-- المانوال الكامل الشامل لكل تريكات الامتحان
├── COURSE-ANALYSIS.md              <-- تحليل تفصيلي لمحتوى السكاشن الثلاثة
└── TOPIC-INDEX.md                  <-- فهرس الكورس الشامل
```

---

## 2. ازاي تحل أي سؤال في الامتحان خطوة بخطوة

في الامتحان متوترش نفسك، الخطوات واضحة وسريعة:

1. **أول حاجة:** اقرأ السؤال واعرف هو طالب منك إيه (مثلاً: شاشة فيها اسم ومرتب وزرار يحسب الضريبة ويطلع Alert).
2. **بعدها:** افتح ملف [`00-START-HERE/QUICK-START.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/QUICK-START.md) وبص في جدول الطوارئ.
3. **وبعدين:** روح للمجلد المطلوب وانسخ السنيبت الجاهز (الكود مكتوب ومعاه كومنتات بتفهمك تغير إيه).
4. **رابع حاجة:** الصق الكود في مشروعك، غير أسماء المتغيرات والنصوص المطلوبة في السؤال.
5. **وآخر حاجة:** اتأكد إن الـ Imports موجودة في أول الملف ورن البرنامج وشوف النتيجة.

---

## 3. تنبيهات هامة للامتحان
- كل كود موجود هنا جاهز ومجرب ومتوافق 100% مع بيئة NetBeans و JDK المستخدمة في المعامل.
- لما تنسخ أي كود، اتأكد دايماً إن حزم الـ `import` الخاصة بيه محطوطة فوق خالص في ملف الجافا بتاعك.
- متنساش تراجع ملف [`10-QUICK-REFERENCE/COMMON-ERRORS.md`](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/10-QUICK-REFERENCE/COMMON-ERRORS.md) عشان تتجنب مشاكل مثل `NullPointerException` أو نسيان `primaryStage.show()`.
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ <b>دليل البداية الشامل (README)</b>
</div>

<div style="background: linear-gradient(135deg, #1e3a8a, #3b82f6); color: white; padding: 18px 22px; border-radius: 10px; margin-bottom: 25px; box-shadow: 0 4px 6px -1px rgba(0,0,0,0.1);">
<h2 style="margin: 0 0 8px 0; color: #ffffff;">🚀 نظام التحضير السريع للامتحان العملي (JavaFX Exam Toolkit)</h2>
<p style="margin: 0; font-size: 15px; line-height: 1.6;">تم تصميم وبرمجة وتجهيز هذا النظام ليكون دليلك الشامل للامتحان العملي المفتوح (Open-Book Exam). يتيح لك الوصول لأي كود أو نافذة أو حل في ثوانٍ معدودة بدون تشتت أو بحث عشوائي.</p>
<div style="margin-top: 12px;">
👉 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/EXAM-DASHBOARD.html" style="background: #22c55e; color: white; text-decoration: none; padding: 7px 16px; border-radius: 6px; font-weight: bold; display: inline-block;">🌐 افتح لوحة التحكم التفاعلية للامتحان (Dashboard مع نسخ فوري)</a>
</div>
</div>

---

## 1. خريطة مجلدات التولكيت (اضغط على أي مجلد لفتحه مباشرة)

جميع أسماء المجلدات بالأسفل قابلة للنقر وتفتح لك المجلد مباشرة في النظام:

| المجلد (اضغط للفتح) | مسؤوليته ومحتواه في الامتحان |
|---|---|
| 📁 [**`00-START-HERE`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE) | نقطة البداية الأولى، دليل الاستخدام، وجدول الطوارئ السريع. |
| 📁 [**`01-UI-AND-STAGE`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/01-UI-AND-STAGE) | أكواد إنشاء النوافذ، كلاس التطبيق، المسرح والـ Scene والأبعاد. |
| 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS) | عناصر التحكم (Label, TextField, PasswordField, Buttons, Radio, DatePicker, CheckBox). |
| 📁 [**`03-EVENTS-AND-ACTIONS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS) | أحداث النقر، الحسابات الرياضية، تفريغ الحقول، والتحقق الشرطي. |
| 📁 [**`04-LAYOUTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS) | التخطيطات والتنسيق (GridPane, Colspan, VBox, FlowPane, HBox). |
| 📁 [**`05-DATA-AND-COLLECTIONS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/05-DATA-AND-COLLECTIONS) | التعامل مع القوائم الديناميكية ObservableList. |
| 📁 [**`06-DIALOGS-AND-ALERTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/06-DIALOGS-AND-ALERTS) | نوافذ التنبيهات (رسائل النجاح INFORMATION ورسائل الخطأ ERROR). |
| 📁 [**`07-CSS-AND-STYLING`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/07-CSS-AND-STYLING) | التنسيقات السريعة المباشرة عبر setStyle لتلوين الأزرار وتكبير الخطوط. |
| 📁 [**`09-COMPLETE-EXAMPLES`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES) | 4 تطبيقات برمجية كاملة 100% وجاهزة للتشغيل المباشر في NetBeans. |
| 📁 [**`10-QUICK-REFERENCE`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/10-QUICK-REFERENCE) | ورقة الغش السريع، جدول كل الـ Imports، ودليل علاج أشهر الأخطاء. |
| 📁 [**`11-EXPECTED-EXAM-QUESTIONS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/11-EXPECTED-EXAM-QUESTIONS) | بنك الأسئلة المتوقعة (صعبة، متوسطة، سهلة) ونماذج الامتحانات وحلولها. |

---

## 2. كيفية حل أي مسألة في الامتحان خطوة بخطوة

1. **أول حاجة:** اقرأ السؤال واعرف المطلوب الأساسي (شاشة تسجيل دخول، حاسبة أشكال، فورم تسجيل، أم جمع أرقام؟).
2. **بعدها:** افتح ملف الطوارئ: [**`00-START-HERE/QUICK-START.md`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/QUICK-START.md) وابحث في الجدول عن طلبك.
3. **وبعدين:** اضغط على الرابط في الجدول لتنتقل لملف السنيبت المطلوب، ثم اضغط على زر النسخ الموجود أعلى الكود.
4. **رابع حاجة:** الصق الكود داخل مشروعك في NetBeans، وغير أسماء المتغيرات والنصوص المطلوبة في السؤال.
5. **وآخر حاجة:** انسخ باقة الـ Imports الجاهزة من [**`10-QUICK-REFERENCE/IMPORTS-MASTER.md`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/10-QUICK-REFERENCE/IMPORTS-MASTER.md) ورن المشروع.

---

## 3. الروابط المرجعية السريعة (Quick Jump)

- 📋 [**دليل الطوارئ للامتحان (QUICK-START.md)**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/QUICK-START.md)
- 📖 [**المانوال الشامل لشرح الامتحان (EXAM-MANUAL.md)**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/EXAM-MANUAL.md)
- 📑 [**فهرس موضوعات الكورس (TOPIC-INDEX.md)**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/TOPIC-INDEX.md)
- 🎯 [**فهرس بنك الأسئلة المتوقعة (05-QUESTION-INDEX.md)**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/11-EXPECTED-EXAM-QUESTIONS/05-QUESTION-INDEX.md)
- 📊 [**مصفوفة تغطية المنهج (06-COVERAGE-MATRIX.md)**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/11-EXPECTED-EXAM-QUESTIONS/06-COVERAGE-MATRIX.md)
- 🧠 [**استراتيجية إدارة وقت الامتحان (07-EXAM-STRATEGY.md)**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/11-EXPECTED-EXAM-QUESTIONS/07-EXAM-STRATEGY.md)

</div>

