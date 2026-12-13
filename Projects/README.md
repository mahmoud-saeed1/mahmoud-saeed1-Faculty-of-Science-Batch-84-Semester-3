# مشروعات التخرج والتقييم الأكاديمي - الدليل الشامل الموحد

مرحباً بك! هذا المجلد يحتوي على مشروعات الفصل الدراسي كاملة ومنظمة بأعلى معايير الجودة الأكاديمية والبرمجية، بدون أي تكرار للملفات، مع توثيق شامل لكل سطر كود وأسئلة المناقشة المتوقعة بصيغتي **Markdown** و **PDF**.

---

## الهيكل العام للمشروعات (Directory Tree)

```text
E:\GoGo\Projects\
│
├── OOP\                                <-- مشروع البرمجة كائنية التوجه (Java - NetBeans)
│   ├── ClinicManagementSystem\         <-- مشروع NetBeans 8.2 الرسمي الجاهز للفتح المباشر
│   ├── docs\                           <-- ملفات الشرح والتوثيق الأكاديمي (Markdown)
│   ├── pdf\                            <-- الكتب والملفات الجاهزة للطباعة والقراءة (PDF)
│   ├── OOP_Sheets\                     <-- شيتات المعمل الأصلية للجامعة
│   ├── Project_Details\                <-- متطلبات المشروع
│   └── README.md                       <-- دليل التشغيل السريع لمشروع الـ OOP
│
├── Web\                                <-- مشروع تطوير تطبيقات الويب (HTML/CSS/JS/PHP/SQL)
│   ├── TechZone_Store\                 <-- مجلد كود الموقع وصفحات الويب بالكامل
│   ├── docs\                           <-- ملفات الشرح والتوثيق الأكاديمي (Markdown)
│   ├── pdf\                            <-- الكتب والملفات الجاهزة للطباعة والقراءة (PDF)
│   ├── Project_Details\                <-- متطلبات مشروع الويب وشيتات المعمل
│   └── README.md                       <-- دليل التشغيل السريع لمشروع الويب
│
├── FX\                                 <-- مشروع تطبيقات سطح المكتب (JavaFX + Oracle XE - CS 207)
│   ├── HotelReservationSystem\         <-- مشروع NetBeans 8.2 JavaFX الرسمي المستقل
│   ├── docs\                           <-- ملفات الشرح والتوثيق الأكاديمي (Markdown)
│   ├── pdf\                            <-- الكتب والملفات الجاهزة للطباعة والقراءة (PDF)
│   └── README.md                       <-- دليل التشغيل السريع لمشروع الـ JavaFX
│
└── README.md                           <-- هذا الدليل العام للتنقل السريع
```

---

## نظرة سريعة على المشروعات

### 1. مشروع البرمجة كائنية التوجه (OOP Project)
* **اسم المشروع:** Clinic Management System (نظام إدارة العيادات الطبية).
* **المسار:** [`OOP/`](OOP/README.md)
* **البيئة المعتمدة:** NetBeans IDE 8.2 مع JDK 8.
* **الكتاب الشامل الموحد (PDF):** [`OOP/pdf/00-OOP-COMPLETE-GUIDE.pdf`](OOP/pdf/00-OOP-COMPLETE-GUIDE.pdf)

### 2. مشروع تطوير الويب (Web Development Project)
* **اسم المشروع:** TechZone Store (متجر حواسيب وعتاد لطلبة الجامعة).
* **المسار:** [`Web/`](Web/README.md)
* **التقنيات:** HTML5 + CSS3 + JavaScript + PHP + MySQL.
* **الكتاب الشامل الموحد (PDF):** [`Web/pdf/00-WEB-COMPLETE-GUIDE.pdf`](Web/pdf/00-WEB-COMPLETE-GUIDE.pdf)

### 3. مشروع واجهات المستخدم وقواعد البيانات (JavaFX Project - CS 207)
* **اسم المشروع:** Hotel Reservation System (نظام حجز وإدارة الفنادق).
* **المسار:** [`FX/`](FX/README.md)
* **البيئة المعتمدة:** NetBeans IDE 8.2 / JDK 8 + Oracle Database 11g XE (`ojdbc6.jar`).
* **الكتاب الشامل الموحد (PDF):** [`FX/pdf/00-FX-COMPLETE-GUIDE.pdf`](FX/pdf/00-FX-COMPLETE-GUIDE.pdf)
* **أبرز المميزات:**
  - **8 مشاهد متصلة (`Scenes`)** في نفس النافذة (Login, Sign Up, Dashboard, Rooms, Guests, Booking & Calculator, Reservations & Check-Out, Reports).
  - تغطية كاملة لعناصر الشيتات (`Label`, `TextField`, `PasswordField`, `RadioButton`, `CheckBox`, `DatePicker`, `ImageView`, `TableView`, `Alert`, `style.css`).
  - **4 جداول مرتبطة في Oracle DB** (`hotel_users`, `hotel_rooms`, `hotel_guests`, `hotel_reservations`) مع تحديث تلقائي لحالة الغرف واستعلامات `JOIN` و `COUNT/SUM/AVG/MAX`.

---

## أدلة المناقشة والتحضير للـ Viva
1. **مناقشة الـ OOP:** [`OOP/pdf/03-VIVA-DEFENSE-PREPARATION.pdf`](OOP/pdf/03-VIVA-DEFENSE-PREPARATION.pdf)
2. **مناقشة الويب:** [`Web/pdf/04-VIVA-DEFENSE-PREPARATION.pdf`](Web/pdf/04-VIVA-DEFENSE-PREPARATION.pdf)
3. **مناقشة الـ JavaFX (CS 207):** [`FX/pdf/04-VIVA-DEFENSE-PREPARATION.pdf`](FX/pdf/04-VIVA-DEFENSE-PREPARATION.pdf)
