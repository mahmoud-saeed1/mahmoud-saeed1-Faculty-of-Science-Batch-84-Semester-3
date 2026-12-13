# مشروع JavaFX المتكامل - نظام حجز وإدارة الفنادق (Hotel Reservation System)

> **المادة:** برمجة حاسب آلي (عملي 207 - CS 207)  
> **البيئة المعتمدة:** NetBeans 8.2 / JDK 8 + JavaFX 8  
> **قاعدة البيانات:** Oracle Database 11g XE (`ojdbc6.jar`)  

---

## هيكلية المجلد (Directory Structure)

```text
FX/
│
├── HotelReservationSystem/             <-- مشروع NetBeans 8.2 الرسمي المستقل (افتح هذا المجلد في NetBeans)
│   ├── nbproject/                      <-- إعدادات وتكوين مشروع NetBeans JavaFX
│   ├── lib/
│   │   └── ojdbc6.jar                  <-- مكتبة الاتصال بقاعدة بيانات Oracle XE
│   ├── src/hotelreservationsystem/     <-- ملفات الكود والواجهة والتنسيق
│   │   ├── HotelReservationApp.java    (الكلاس الرئيسي ويحتوي على 8 مشاهد متصلة Scenes)
│   │   ├── dbConn.java                 (كلاس الاتصال بقاعدة بيانات Oracle XE)
│   │   ├── Room.java                   (Model للغرف وربطها بالـ TableView)
│   │   ├── Guest.java                  (Model للنزلاء وربطهم بالـ TableView)
│   │   ├── Reservation.java            (Model للحجوزات المربوطة بالنزلاء والغرف)
│   │   ├── style.css                   (ملف التنسيق الخارجي CSS لكل الشاشات)
│   │   └── hotel_logo.png              (شعار الفندق المستخدم في ImageView)
│   ├── database_oracle.sql             <-- سكريبت إنشاء الجداول الـ 4 والبيانات الأولية في Oracle
│   ├── build.xml
│   └── manifest.mf
│
├── docs/                               <-- ملفات التوثيق الأكاديمي بصيغة Markdown
│   ├── 01-SYSTEM-ARCHITECTURE.md
│   ├── 02-SYNTAX-AND-CODE-WALKTHROUGH.md
│   ├── 03-DATABASE-AND-SQL-EXPLANATION.md
│   ├── 04-VIVA-DEFENSE-PREPARATION.md
│   ├── 05-HOW-TO-RUN.md
│   └── 06-AUDIT-AND-VERIFICATION-REPORT.md
│
├── pdf/                                <-- ملفات التوثيق بصيغة PDF عالية الدقة (RTL للعربي / LTR للكود)
│   ├── 00-FX-COMPLETE-GUIDE.pdf        <-- الكتاب الشامل الموحد المدمج
│   ├── 01-SYSTEM-ARCHITECTURE.pdf
│   ├── 02-SYNTAX-AND-CODE-WALKTHROUGH.pdf
│   ├── 03-DATABASE-AND-SQL-EXPLANATION.pdf
│   ├── 04-VIVA-DEFENSE-PREPARATION.pdf
│   ├── 05-HOW-TO-RUN.pdf
│   ├── 06-AUDIT-AND-VERIFICATION-REPORT.pdf
│   └── README.pdf
│
└── README.md                           <-- هذا الدليل
```

---

## نبذة سريعة عن مميزات المشروع وتغطية الشيتات
- **8 مشاهد متكاملة (`Scenes`):** شاشة الدخول، إنشاء حساب موظف، لوحة التحكم، إدارة الغرف، تسجيل النزلاء، حجز غرفة وحاسبة الفاتورة، سجل الحجوزات والمغادرة (`Check-Out`)، وشاشة التقارير والإحصائيات.
- **كل عناصر التحكم المطلوبة في الشيتات:** `Label`, `TextField`, `PasswordField`, `Button`, `RadioButton` + `ToggleGroup`, `CheckBox`, `DatePicker`, `ImageView`, `TableView` مع `PropertyValueFactory` و `ObservableList`, ونوافذ `Alert`.
- **ملف CSS موحد (`style.css`):** لتنسيق الخلفية والأزرار وتأثيرات التمرير وجداول البيانات والبطاقات.
- **ربط حقيقي مع Oracle Database 11g XE (4 جداول مرتبطة):** `hotel_users`, `hotel_rooms`, `hotel_guests`, `hotel_reservations` باستخدام `dbConn` و `ojdbc6.jar` و `PreparedStatement` و `JOIN` ودوال التجميع (`COUNT`, `SUM`, `AVG`, `MAX`).

---

## كيفية الفتح والتشغيل السريع
1. شغّل سكريبت [`database_oracle.sql`](HotelReservationSystem/database_oracle.sql) داخل Oracle XE (`students/123@localhost:1521/XE`).
2. افتح **NetBeans 8.2** واختر `File -> Open Project` ثم حدد المجلد [`HotelReservationSystem`](HotelReservationSystem).
3. اضغط **F6** وسجل الدخول بحساب الموظف الجاهز (`admin` / `123`).

---

## ملفات التوثيق المرفقة (Markdown و PDF)

| الموضوع | ملف الـ Markdown | ملف الـ PDF |
| :--- | :--- | :--- |
| **الكتاب الموحد الشامل (All-in-One)** | — | [00-FX-COMPLETE-GUIDE.pdf](pdf/00-FX-COMPLETE-GUIDE.pdf) |
| **المعمارية وجدول المتطلبات والـ 8 مشاهد** | [01-SYSTEM-ARCHITECTURE.md](docs/01-SYSTEM-ARCHITECTURE.md) | [01-SYSTEM-ARCHITECTURE.pdf](pdf/01-SYSTEM-ARCHITECTURE.pdf) |
| **شرح السنتكس والأكواد سطر بسطر** | [02-SYNTAX-AND-CODE-WALKTHROUGH.md](docs/02-SYNTAX-AND-CODE-WALKTHROUGH.md) | [02-SYNTAX-AND-CODE-WALKTHROUGH.pdf](pdf/02-SYNTAX-AND-CODE-WALKTHROUGH.pdf) |
| **تصميم قاعدة البيانات الـ 4 جداول والـ SQL** | [03-DATABASE-AND-SQL-EXPLANATION.md](docs/03-DATABASE-AND-SQL-EXPLANATION.md) | [03-DATABASE-AND-SQL-EXPLANATION.pdf](pdf/03-DATABASE-AND-SQL-EXPLANATION.pdf) |
| **دليل أسئلة المناقشة الشفوية (Viva)** | [04-VIVA-DEFENSE-PREPARATION.md](docs/04-VIVA-DEFENSE-PREPARATION.md) | [04-VIVA-DEFENSE-PREPARATION.pdf](pdf/04-VIVA-DEFENSE-PREPARATION.pdf) |
| **دليل التجهيز والتشغيل في المعمل** | [05-HOW-TO-RUN.md](docs/05-HOW-TO-RUN.md) | [05-HOW-TO-RUN.pdf](pdf/05-HOW-TO-RUN.pdf) |
| **تقرير التدقيق والفحص الفني الشامل** | [06-AUDIT-AND-VERIFICATION-REPORT.md](docs/06-AUDIT-AND-VERIFICATION-REPORT.md) | [06-AUDIT-AND-VERIFICATION-REPORT.pdf](pdf/06-AUDIT-AND-VERIFICATION-REPORT.pdf) |
| **ملخص المشروع** | [README.md](README.md) | [README.pdf](pdf/README.pdf) |
