# [Database] تصميم وشرح قاعدة البيانات (Database & Backend Architecture)

دليل مفصل عن هيكلية قاعدة البيانات العلائقية (Relational Database) المستخدمة في المشروع، وكيفية استيرادها والتعامل معها برمجياً عبر الـ PHP.

---

## 1. مخطط جدول الاستفسارات والطلبات (`contact_messages`)

تم تصميم الجدول داخل قاعدة بيانات باسم `techzone_db` ليغطي كافة بيانات نموذج التواصل وحجوزات الطلبة:

```sql
CREATE TABLE contact_messages (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    student_id VARCHAR(50) DEFAULT 'N/A',
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(25) NOT NULL,
    hardware_interest VARCHAR(100) DEFAULT 'General',
    inquiry_type VARCHAR(50) DEFAULT 'General',
    message TEXT NOT NULL,
    submission_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### شرح الحقول وأنواع البيانات (Data Types):
1. **`id` (INT AUTO_INCREMENT PRIMARY KEY):**
   - رقم تعريفي فريد لكل استفسار، يزيد تلقائياً مع كل رسالة جديدة، وهو المفتاح الأساسي (Primary Key).
2. **`full_name` (VARCHAR(100) NOT NULL):**
   - اسم الطالب أو العميل، نص بحد أقصى 100 حرف، وإجباري لا يقبل الفراغ.
3. **`student_id` (VARCHAR(50)):**
   - الرقم الجامعي للتحقق من خصم الطالب.
4. **`email` (VARCHAR(100) NOT NULL):**
   - البريد الإلكتروني للمراسلة والتأكيد.
5. **`phone` (VARCHAR(25) NOT NULL):**
   - رقم هاتف التواصل.
6. **`hardware_interest` (VARCHAR(100)):**
   - اسم الجهاز أو القطعة التي يسأل عنها (تم اختياره من الـ Dropdown).
7. **`inquiry_type` (VARCHAR(50)):**
   - تصنيف الاستفسار (طلب شراء، صيانة وضمان، دعم معامل).
8. **`message` (TEXT NOT NULL):**
   - نص الرسالة والتفاصيل، نوعه `TEXT` ليتحمل نصوصاً طويلة وملاحظات متعددة الأسطر.
9. **`submission_date` (TIMESTAMP DEFAULT CURRENT_TIMESTAMP):**
   - وقت وتاريخ إرسال الرسالة، يسجله خادم MySQL تلقائياً في لحظة التنفيذ دون تدخل يدوي.

---

## 2. خطوات استيراد قاعدة البيانات في phpMyAdmin (محلياً)

1. افتحي لوحة تحكم **XAMPP Control Panel** وشغلي زراري **Apache** و **MySQL** (يصبح لونهما أخضر).
2. افتحي المتصفح واكتبي الرابط:
   [http://localhost/phpmyadmin](http://localhost/phpmyadmin)
3. من القائمة العلوية اضغطي على تبويب **Import** (استيراد).
4. اضغطي زر **Choose File** (اختيار ملف).
5. توجهي إلى مسار المشروع واختاري ملف:
   `E:\GoGo\Projects\Web\Web_Final_Project\project\database.sql`
6. انزلي لأسفل الصفحة واضغطي زر **Import** (أو **Go**).
7. ستظهر لك رسالة نجاح خضراء:
   `Import has been successfully finished, 3 queries executed.`
   وقاعدة البيانات `techzone_db` أصبحت جاهزة وبها بيانات تجريبية فوراً!

---

## 3. دورة حياة البيانات (Data Life Cycle: From Form to Database)

```mermaid
sequenceDiagram
    autonumber
    actor Student as Student / User
    participant Browser as Browser (contact.html + contact.js)
    participant PHP as Server (submit_contact.php)
    participant DB as MySQL (techzone_db)

    Student->>Browser: Fills form (Name, Email, Message, etc.)
    Student->>Browser: Clicks "Submit to Database"
    Browser->>Browser: JavaScript validates all fields locally
    Browser->>PHP: Sends data via HTTP POST
    PHP->>PHP: Sanitizes inputs with mysqli_real_escape_string()
    PHP->>DB: Executes INSERT INTO contact_messages query
    DB-->>PHP: Returns Success + Generated ID
    PHP-->>Browser: Renders Confirmation Screen with reference #
    Browser->>Student: Displays confirmation + link to view_messages.php
```
