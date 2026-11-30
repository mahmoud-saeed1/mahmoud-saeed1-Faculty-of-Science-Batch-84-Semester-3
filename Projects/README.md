# 🎓 مشروعات التخرج والتقييم الأكاديمي - الدليل الشامل الموحد

مرحباً بك! هذا المجلد يحتوي على مشروعي الفصل الدراسي كاملين ومنظمين بأعلى معايير الجودة الأكاديمية والاحترافية البرمجية، بدون أي تكرار للملفات، مع توثيق شامل لكل سطر كود وأسئلة المناقشة المتوقعة بصيغتي **Markdown** و **PDF**.

---

## 🗂️ الهيكل العام للمشروعات (Directory Tree)

```text
E:\GoGo\Projects\
│
├── 📁 OOP\                             <-- مشروع البرمجة كائنية التوجه (Java - NetBeans)
│   ├── 📁 ClinicManagementSystem\      <-- مشروع NetBeans 8.2 الرسمي الجاهز للفتح المباشر
│   ├── 📁 docs\                        <-- ملفات الشرح والتوثيق الأكاديمي (Markdown)
│   ├── 📁 pdf\                         <-- الكتب والملفات الجاهزة للطباعة والقراءة (PDF)
│   ├── 📁 OOP_Sheets\                  <-- شيتات المعمل الأصلية للجامعة (من شيت 1 إلى 10)
│   ├── 📁 Project_Details\             <-- متطلبات المشروع والتسجيل الصوتي للمُعيد
│   └── 📄 README.md                    <-- دليل التشغيل السريع لمشروع الـ OOP
│
├── 📁 Web\                             <-- مشروع تطوير تطبيقات الويب (HTML/CSS/JS/PHP/SQL)
│   ├── 📁 TechZone_Store\              <-- مجلد كود الموقع وصفحات الويب بالكامل
│   ├── 📁 docs\                        <-- ملفات الشرح والتوثيق الأكاديمي (Markdown)
│   ├── 📁 pdf\                         <-- الكتب والملفات الجاهزة للطباعة والقراءة (PDF)
│   ├── 📁 Project_Details\             <-- متطلبات مشروع الويب الرسمية وشيتات المعمل
│   └── 📄 README.md                    <-- دليل التشغيل السريع لمشروع الويب
│
└── 📄 README.md                        <-- هذا الدليل العام للتنقل السريع
```

---

## 🚀 نظرة سريعة على المشروعات

### 1️⃣ مشروع البرمجة كائنية التوجه (OOP Project)
* **اسم المشروع:** Clinic Management System (نظام إدارة العيادات الطبية).
* **المسار:** [`OOP/`](OOP/README.md)
* **البيئة المعتمدة:** NetBeans IDE 8.2 مع JDK 8.
* **كيفية الفتح:** افتح NetBeans واختر `File -> Open Project` ثم اختر مجلد [`OOP/ClinicManagementSystem`](OOP/ClinicManagementSystem).
* **الكتاب الشامل الموحد (PDF):** [`OOP/pdf/00-OOP-COMPLETE-GUIDE.pdf`](OOP/pdf/00-OOP-COMPLETE-GUIDE.pdf)
* **أبرز المفاهيم المطبقة:**
  - الوراثة والتعددية (`Person` -> `Doctor`, `Patient`).
  - العلاقات الكبرى: `Association` (Appointment)، `Aggregation` (Clinic)، `Composition` (MedicalRecord).
  - خوارزميات يدوية بدون دوال جاهزة: `Linear Search` بالـ ID و `Selection Sort` للترتيب.
  - البونص الكامل (+2 درجات): `abstract class Person` و `interface Payable`.

---

### 2️⃣ مشروع تطوير الويب (Web Development Project)
* **اسم المشروع:** TechZone Store (متجر حواسيب وعتاد لطلبة الجامعة).
* **المسار:** [`Web/`](Web/README.md)
* **التقنيات:** HTML5 (Pure Vanilla) + CSS3 (Animations) + JavaScript (ES6 DOM) + PHP + MySQL.
* **كيفية الفتح والتجربة:**
  - افتح ملف [`Web/TechZone_Store/index.html`](Web/TechZone_Store/index.html) في أي متصفح مباشرة.
  - أو شغل عبر سيرفر محلي (XAMPP / Apache) لربط قاعدة البيانات عبر ملف [`Web/TechZone_Store/database.sql`](Web/TechZone_Store/database.sql).
* **الكتاب الشامل الموحد (PDF):** [`Web/pdf/00-WEB-COMPLETE-GUIDE.pdf`](Web/pdf/00-WEB-COMPLETE-GUIDE.pdf)
* **أبرز المميزات:**
  - 5 صفحات متصلة بالكامل بدون أي رابط معطل.
  - 12 أيقونة SVG أصلية ومصممة خصيصاً للمشروع (بدل الإيموجيز).
  - حاسبة أسعار وخصومات فورية وتاريخ اليوم الحي.
  - نموذج تواصل تفاعلي مرتبط بجدول MySQL.

---

## 📚 أدلة المناقشة والتحضير للـ Viva (الدرجة الكاملة)
لتحقيق أعلى درجة في المناقشة مع المعيد أو الدكتور، يرجى مراجعة ملفات المناقشة المخصصة:
1. **مناقشة الـ OOP (7 درجات):** موجودة في [`OOP/pdf/03-VIVA-DEFENSE-PREPARATION.pdf`](OOP/pdf/03-VIVA-DEFENSE-PREPARATION.pdf) أو بصيغة الماركداون في [`OOP/docs/03-VIVA-DEFENSE-PREPARATION.md`](OOP/docs/03-VIVA-DEFENSE-PREPARATION.md).
2. **مناقشة الويب:** موجودة في [`Web/pdf/04-VIVA-DEFENSE-PREPARATION.pdf`](Web/pdf/04-VIVA-DEFENSE-PREPARATION.pdf) أو بصيغة الماركداون في [`Web/docs/04-VIVA-DEFENSE-PREPARATION.md`](Web/docs/04-VIVA-DEFENSE-PREPARATION.md).

---

> **ملاحظة هامة:** جميع الأكواد مجربة ومفحوصة بنسبة 100% بدون أي أخطاء syntax أو runtime، والملفات منظمة ذاتياً داخل مجلداتها بدون أي تشويش أو تكرار.
