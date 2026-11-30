# مصفوفة التغطية والربط الشامل (Coverage Matrix)

تربط هذه المصفوفة بين مفاهيم السكاشن الفعلية، والأكواد المرجعية في التولكيت، والأسئلة المتوقعة في بنك الأسئلة لضمان تغطية 100% لكافة المهارات بدون ثغرات.

---

## 1. جدول مصفوفة التغطية

| مفهوم السكشن | السكشن المصدر | مجلد التولكيت | كود السنيبت المرجعي | الأسئلة التي تطبق المفهوم | كفاية التغطية العملية |
|---|---|---|---|---|---|
| هيكل التطبيق ووراثة Application | السكاشن 1، 2، 3 | `01-UI-AND-STAGE` | `[UI-APP-01]` | جميع الأسئلة بلا استثناء | مغطى بالكامل (9 أسئلة + نموذجين امتحان) |
| ضبط المسرح والمشهد والأبعاد | السكاشن 1، 2، 3 | `01-UI-AND-STAGE` | `[UI-STAGE-01]` | جميع الأسئلة بلا استثناء | مغطى بالكامل |
| النصوص الثابتة (Label) | السكاشن 1، 2، 3 | `02-CONTROLS` | `[CTRL-LABEL-01]` | جميع الأسئلة | مغطى بالكامل |
| حقول الإدخال (TextField) | السكاشن 1، 2، 3 | `02-CONTROLS` | `[CTRL-TEXT-01]` | Q-EASY-01, Q-EASY-02, Q-MED-01, Q-MED-02, Q-MED-03, Q-HARD-01, Q-HARD-02, Q-HARD-03 | مغطى بالكامل |
| حقل كلمة المرور (PasswordField) | السكاشن 1، 2 | `02-CONTROLS` | `[CTRL-PASS-01]` | Q-MED-02, Q-HARD-02 | مغطى بالكامل |
| الأزرار (Button) | السكاشن 1، 2، 3 | `02-CONTROLS` | `[CTRL-BTN-01]` | جميع الأسئلة | مغطى بالكامل |
| أزرار الراديو (RadioButton & ToggleGroup) | سكشن 2 | `02-CONTROLS` | `[CTRL-RADIO-01]` | Q-HARD-02, Example02, Example04 | مغطى بالكامل |
| منتقي التاريخ (DatePicker) | سكشن 2 | `02-CONTROLS` | `[CTRL-DATE-01]` | Q-EASY-03, Q-HARD-02, Example02 | مغطى بالكامل |
| مربع الاختيار (CheckBox) | سكشن 2 | `02-CONTROLS` | `[CTRL-CHECK-01]` | Q-HARD-02, Example02, Example04 | مغطى بالكامل |
| نوافذ التنبيه (Alert INFORMATION & ERROR) | سكشن 2 | `06-DIALOGS-AND-ALERTS` | `[DLG-INFO-01]`, `[DLG-ERR-01]` | Q-EASY-03, Q-MED-02, Q-HARD-02, Q-HARD-03 | مغطى بالكامل |
| شبكة الـ GridPane (Hgap, Vgap, Pos.CENTER) | السكاشن 1، 2، 3 | `04-LAYOUTS` | `[LAY-GRID-01]` | جميع الأسئلة | مغطى بالكامل |
| دمج الأعمدة (GridPane Colspan) | سكشن 3 | `04-LAYOUTS` | `[LAY-SPAN-01]` | Q-MED-03, Q-HARD-01, Q-HARD-03, Example03 | مغطى بالكامل |
| التخطيط العمودي (VBox) | سكشن 3 | `04-LAYOUTS` | `[LAY-VBOX-01]` | Q-HARD-01, Example03 | مغطى بالكامل |
| التخطيط المتدفق (FlowPane) | سكشن 3 | `04-LAYOUTS` | `[LAY-FLOW-01]` | Q-HARD-01, Example03 | مغطى بالكامل |
| تفريغ الحقول (clear) | سكشن 1 | `03-EVENTS-AND-ACTIONS` | `[EVT-CLEAR-01]` | Q-EASY-01, Q-EASY-02, Q-MED-01, Q-MED-02, Q-HARD-01, Q-HARD-02, Q-HARD-03 | مغطى بالكامل |
| قفل حقل النتيجة (setEditable false) | سكشن 1 | `03-EVENTS-AND-ACTIONS` | `[EVT-SUBMIT-01]` | Q-EASY-01, Q-HARD-03, Example01, Example04 | مغطى بالكامل |
| تحويل النصوص لأرقام وحساب المعادلات | سكشن 3 | `03-EVENTS-AND-ACTIONS` | `[EVT-MATH-01]` | Q-EASY-02, Q-MED-01, Q-MED-03, Q-HARD-01, Q-HARD-03 | مغطى بالكامل |
| استخدام Math.PI للدائرة والمجسمات | سكشن 3 | `03-EVENTS-AND-ACTIONS` | `[EVT-MATH-01]` | Q-MED-03, Q-HARD-01, Example03 | مغطى بالكامل |
| التحقق الشرطي من المدخلات (Validation) | سكشن 2 | `03-EVENTS-AND-ACTIONS` | `[EVT-VALID-01]` | Q-MED-02, Q-HARD-02, Q-HARD-03 | مغطى بالكامل |

---

## 2. تقييم التغطية والجاهزية
- **نسبة تغطية كود السكاشن:** 100% من جميع الأسطر والمفاهيم الواردة في ملفات `fx1.txt`, `fx2.txt`, `fx3.txt` تم تفكيكها إلى سنيبتس وإعادة تجميعها في أسئلة تطبيقية تحاكي الامتحان.
- **تنوع مستويات الصعوبة:** تم توفير أسئلة تناسب الطالب المبتدئ جداً الذي يريد ضمان النجاح (EASY)، وأسئلة تضمن الدرجة النهائية للطالب المتميز (HARD).
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/11-EXPECTED-EXAM-QUESTIONS">11-EXPECTED-EXAM-QUESTIONS</a> ⬅️ <b>مصفوفة التغطية (06-COVERAGE-MATRIX)</b>
</div>

# مصفوفة التغطية والربط الشامل (Coverage Matrix)

تربط هذه المصفوفة بين مفاهيم السكاشن الفعلية، والأكواد المرجعية في التولكيت، والأسئلة المتوقعة في بنك الأسئلة لضمان تغطية 100% لكافة المهارات بدون ثغرات.

---

## 1. جدول مصفوفة التغطية

| مفهوم السكشن | السكشن المصدر | مجلد التولكيت (اضغط للفتح) | كود السنيبت المرجعي | الأسئلة التي تطبق المفهوم | كفاية التغطية العملية |
|---|---|---|---|---|---|
| هيكل التطبيق ووراثة Application | السكاشن 1، 2، 3 | 📁 [**`01-UI-AND-STAGE`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/01-UI-AND-STAGE) | `[UI-APP-01]` | جميع الأسئلة بلا استثناء | مغطى بالكامل (9 أسئلة + نموذجين امتحان) |
| ضبط المسرح والمشهد والأبعاد | السكاشن 1، 2، 3 | 📁 [**`01-UI-AND-STAGE`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/01-UI-AND-STAGE) | `[UI-STAGE-01]` | جميع الأسئلة بلا استثناء | مغطى بالكامل |
| النصوص الثابتة (Label) | السكاشن 1، 2، 3 | 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS) | `[CTRL-LABEL-01]` | جميع الأسئلة | مغطى بالكامل |
| حقول الإدخال (TextField) | السكاشن 1، 2، 3 | 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS) | `[CTRL-TEXT-01]` | Q-EASY-01, Q-EASY-02, Q-MED-01, Q-MED-02, Q-MED-03, Q-HARD-01, Q-HARD-02, Q-HARD-03 | مغطى بالكامل |
| حقل كلمة المرور (PasswordField) | السكاشن 1، 2 | 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS) | `[CTRL-PASS-01]` | Q-MED-02, Q-HARD-02 | مغطى بالكامل |
| الأزرار (Button) | السكاشن 1، 2، 3 | 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS) | `[CTRL-BTN-01]` | جميع الأسئلة | مغطى بالكامل |
| أزرار الراديو (RadioButton & ToggleGroup) | سكشن 2 | 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS) | `[CTRL-RADIO-01]` | Q-HARD-02, Example02, Example04 | مغطى بالكامل |
| منتقي التاريخ (DatePicker) | سكشن 2 | 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS) | `[CTRL-DATE-01]` | Q-EASY-03, Q-HARD-02, Example02 | مغطى بالكامل |
| مربع الاختيار (CheckBox) | سكشن 2 | 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS) | `[CTRL-CHECK-01]` | Q-HARD-02, Example02, Example04 | مغطى بالكامل |
| نوافذ التنبيه (Alert INFORMATION & ERROR) | سكشن 2 | 📁 [**`06-DIALOGS-AND-ALERTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/06-DIALOGS-AND-ALERTS) | `[DLG-INFO-01]`, `[DLG-ERR-01]` | Q-EASY-03, Q-MED-02, Q-HARD-02, Q-HARD-03 | مغطى بالكامل |
| شبكة الـ GridPane (Hgap, Vgap, Pos.CENTER) | السكاشن 1، 2، 3 | 📁 [**`04-LAYOUTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS) | `[LAY-GRID-01]` | جميع الأسئلة | مغطى بالكامل |
| دمج الأعمدة (GridPane Colspan) | سكشن 3 | 📁 [**`04-LAYOUTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS) | `[LAY-SPAN-01]` | Q-MED-03, Q-HARD-01, Q-HARD-03, Example03 | مغطى بالكامل |
| التخطيط العمودي (VBox) | سكشن 3 | 📁 [**`04-LAYOUTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS) | `[LAY-VBOX-01]` | Q-HARD-01, Example03 | مغطى بالكامل |
| التخطيط المتدفق (FlowPane) | سكشن 3 | 📁 [**`04-LAYOUTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS) | `[LAY-FLOW-01]` | Q-HARD-01, Example03 | مغطى بالكامل |
| تفريغ الحقول (clear) | سكشن 1 | 📁 [**`03-EVENTS-AND-ACTIONS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS) | `[EVT-CLEAR-01]` | Q-EASY-01, Q-EASY-02, Q-MED-01, Q-MED-02, Q-HARD-01, Q-HARD-02, Q-HARD-03 | مغطى بالكامل |
| قفل حقل النتيجة (setEditable false) | سكشن 1 | 📁 [**`03-EVENTS-AND-ACTIONS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS) | `[EVT-SUBMIT-01]` | Q-EASY-01, Q-HARD-03, Example01, Example04 | مغطى بالكامل |
| تحويل النصوص لأرقام وحساب المعادلات | سكشن 3 | 📁 [**`03-EVENTS-AND-ACTIONS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS) | `[EVT-MATH-01]` | Q-EASY-02, Q-MED-01, Q-MED-03, Q-HARD-01, Q-HARD-03 | مغطى بالكامل |
| استخدام Math.PI للدائرة والمجسمات | سكشن 3 | 📁 [**`03-EVENTS-AND-ACTIONS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS) | `[EVT-MATH-01]` | Q-MED-03, Q-HARD-01, Example03 | مغطى بالكامل |
| التحقق الشرطي من المدخلات (Validation) | سكشن 2 | 📁 [**`03-EVENTS-AND-ACTIONS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS) | `[EVT-VALID-01]` | Q-MED-02, Q-HARD-02, Q-HARD-03 | مغطى بالكامل |

</div>

