# دليل التجهيز والتشغيل خطوة بخطوة (How to Run Guide)

اتبع هذه الخطوات البسيطة لتشغيل مشروع **نظام حجز الفنادق (HotelReservationSystem)** على جهازك أو داخل معمل الكلية بنجاح.

---

## الخطوة الأولى: تجهيز قاعدة بيانات Oracle XE

1. تأكد أن خدمة قاعدة البيانات **OracleServiceXE** تعمل على الجهاز (في معمل الكلية تكون تعمل تلقائياً في الخلفية).
2. افتح نافذة الأوامر **SQL*Plus** (أو Run SQL Command Line):
   - إذا لم يكن حساب `students` مُنشأ بعد على هذا الجهاز، سجّل الدخول كمدير أولاً ثم أنشئ الحساب:
     ```sql
     CONNECT / AS SYSDBA
     CREATE USER students IDENTIFIED BY 123;
     GRANT CONNECT, RESOURCE TO students;
     ```
3. سجّل الدخول بحساب الطالب:
   ```sql
   CONNECT students/123@localhost:1521/XE
   ```
4. شغّل محتويات ملف [`database_oracle.sql`](../HotelReservationSystem/database_oracle.sql) لإنشاء الجداول الأربعة (`hotel_users`, `hotel_rooms`, `hotel_guests`, `hotel_reservations`) وإدخال البيانات الأولية الجاهزة للتجربة، إما عبر النسخ واللصق داخل SQL*Plus أو بتنفيذ:
   ```sql
   @"E:\GoGo\Projects\FX\HotelReservationSystem\database_oracle.sql"
   ```

---

## الخطوة الثانية: فتح وتشغيل المشروع في NetBeans 8.2

1. افتح برنامج **NetBeans IDE 8.2**.
2. من القائمة العلوية اختر:  
   `File -> Open Project...`
3. اختر المجلد المستقل للمشروع:
   ```text
   E:\GoGo\Projects\FX\HotelReservationSystem
   ```
   (سيظهر لك بأيقونة فنجان القهوة لأن ملفات `nbproject/` مجهزة بالكامل).
4. تأكد من عدم وجود أي علامة تعجب حمراء على المشروع:
   - مكتبة `ojdbc6.jar` مربوطة بمسار نسبي تلقائياً داخل مجلد `lib/ojdbc6.jar`.
   - وإذا احتجت إضافتها يدوياً في أي جهاز: كليك يمين على `Libraries -> Add JAR/Folder` واختر `lib\ojdbc6.jar`.
5. اضغط زر التشغيل الأخضر أو مفتاح **F6** لتشغيل النظام!

---

## الخطوة الثالثة: بيانات الدخول الجاهزة وسيناريو العرض أمام الدكتور

عند تشغيل المشروع ستفتح لك مباشرة **شاشة تسجيل الدخول (Scene 1)**:
- **اسم المستخدم (Username):** `admin`
- **كلمة المرور (Password):** `123`  
*(أو حساب موظف آخر: `staff` / `123`، أو يمكنك الضغط على `Sign Up` لإنشاء حساب موظف جديد وحفظه فعلياً في Oracle!)*

### مسار العرض السريع أمام الدكتور/المعيد في المناقشة:
1. اعرض شاشة الدخول مع اللوجو (`Scene 1`) وجرب `Sign Up` (`Scene 2`) أو ادخل مباشرة بحساب `admin / 123`.
2. من لوحة التحكم الرئيسية (`Scene 3`)، افتح **Rooms Management** (`Scene 4`) وأضف غرفة جديدة (مثلاً رقم `305`، نوع `Suite`، سعر `3000`، حالة `Available`) لتظهر فوراً في الجدول.
3. ارجع وافتح **Guests Registration** (`Scene 5`) وأضف نزيلاً جديداً (مثلاً رقم `10`) لتظهر بياناته في الجدول.
4. ارجع وافتح **New Reservation & Billing** (`Scene 6`)، لاحظ أن الغرفة `305` ظهرت في جدول الغرف المتاحة، أدخل بيانات الحجز واختر تاريخ الدخول والخروج ثم اضغط **Calculate Cost** ثم **Confirm Booking** — ستتحول الغرفة تلقائياً إلى محجوزة وتختفي من جدول المتاح!
5. افتح **Reservations & Check-Out** (`Scene 7`) لتظهر الفاتورة كاملة مع اسم النزيل عبر `JOIN`، وجرب عمل **Check Out** لرقم الحجز فترجع الغرفة متاحة من جديد.
6. أخيراً افتح **Hotel Reports & Statistics** (`Scene 8`) لاستعراض الإحصائيات المحسوبة مباشرة من Oracle بدوال التجميع `COUNT`, `SUM`, `AVG`, `MAX`.
