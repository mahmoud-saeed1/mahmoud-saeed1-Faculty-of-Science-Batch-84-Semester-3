# تصميم قاعدة البيانات والربط مع Oracle 11g XE (Database & SQL)

يعتمد النظام على قاعدة بيانات **Oracle Database 11g Express Edition** باستخدام مكتبة **`ojdbc6.jar`**، وهي نفس التقنية والكلاس المستخدمين في **Sheet 6** و **Sheet 7** بالكورس.

---

## 1. الاتصال بقاعدة البيانات (`dbConn.java`)

تم كتابة كلاس [`dbConn.java`](../HotelReservationSystem/src/hotelreservationsystem/dbConn.java) بنفس التوقيع والميكانيكية الموجودة في آخر شيت:

```java
public static Connection DBConnection() {
    Connection conn = null;
    try {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        conn = DriverManager.getConnection("jdbc:oracle:thin:students/123@localhost:1521/XE");
    } catch (Exception ex) {
        System.out.println("Database connection error: " + ex.toString());
    }
    return conn;
}
```

> **لماذا اسم المستخدم `students` وكلمة المرور `123`؟**  
> هذا هو الحساب الافتراضي المستخدم في شيت 7 بالمعمل، مما يضمن أن المشروع سيعمل مباشرة على أجهزة المعمل بدون أي تعديل في الإعدادات. وإذا كنت تشغل على جهاز جديد، تم وضع أوامر إنشاء الحساب في أول سطرين من ملف [`database_oracle.sql`](../HotelReservationSystem/database_oracle.sql).

---

## 2. الجداول الأربعة وعلاقاتها (Database Schema)

لتحقيق شرط وجود **أكثر من جدول** مع ترابط منطقي حقيقي، تم تصميم **4 جداول**:

```mermaid
erDiagram
    HOTEL_USERS {
        NUMBER user_id PK
        VARCHAR2 full_name
        VARCHAR2 username
        VARCHAR2 password
        VARCHAR2 gender
        VARCHAR2 birth_date
    }
    HOTEL_ROOMS {
        NUMBER room_id PK
        VARCHAR2 room_type
        NUMBER price_per_night
        VARCHAR2 room_status
    }
    HOTEL_GUESTS {
        NUMBER guest_id PK
        VARCHAR2 guest_name
        VARCHAR2 phone
        VARCHAR2 gender
        VARCHAR2 is_vip
    }
    HOTEL_RESERVATIONS {
        NUMBER res_id PK
        NUMBER guest_id FK
        NUMBER room_id FK
        VARCHAR2 check_in
        VARCHAR2 check_out
        NUMBER nights
        VARCHAR2 breakfast
        NUMBER total_cost
        VARCHAR2 res_status
    }

    HOTEL_GUESTS ||--o{ HOTEL_RESERVATIONS : books
    HOTEL_ROOMS ||--o{ HOTEL_RESERVATIONS : assigned_to
```

---

## 3. دورة حياة البيانات وتحديث حالتها (Business Logic in SQL)

أهم ما يميز مشروعنا ويمنع أن يكون مجرد جداول منفصلة بلا معنى هو **التفاعل الآلي بين الجداول**:

1. **التحقق قبل الحجز (Scene 6):**
   - قبل تسجيل أي حجز في `hotel_reservations`، ينفذ النظام استعلام `SELECT` للتأكد أن رقم النزيل `guest_id` مسجل بالفعل في `hotel_guests`، وأن الغرفة `room_id` موجودة في `hotel_rooms` وحالتها `'Available'`.
2. **تأكيد الحجز (`INSERT` + `UPDATE`):**
   - يتم إدخال بيانات الحجز والتكلفة المحسوبة في جدول `hotel_reservations` بحالة `'Active'`.
   - في نفس اللحظة، يتم تنفيذ استعلام `UPDATE hotel_rooms SET room_status = 'Occupied' WHERE room_id = ?` فتختفي الغرفة تلقائياً من قائمة الغرف المتاحة للحجز!
3. **عرض السجل بالربط (`JOIN Query` - Scene 7):**
   - لعرض اسم النزيل بجانب رقم الحجز ورقم الغرفة في جدول `TableView`، نستخدم استعلام الربط القياسي:
   ```sql
   SELECT r.res_id, r.guest_id, g.guest_name, r.room_id,
          r.check_in, r.check_out, r.nights, r.breakfast,
          r.total_cost, r.res_status
   FROM hotel_reservations r
   JOIN hotel_guests g ON r.guest_id = g.guest_id
   ORDER BY r.res_id
   ```
4. **عملية المغادرة (`Check Out` - Scene 7):**
   - عند ضغط الموظف على زر **Check Out** برقم الحجز، يتحول `res_status` إلى `'CheckedOut'` وتعود الغرفة تلقائياً إلى `'Available'` في جدول `hotel_rooms`.
5. **الإحصائيات ودوال التجميع (`Aggregate Queries` - Scene 8):**
   - تطبيق مباشر لفكرة آخر زر في شيت 7 باستخدام `COUNT(*)`, `SUM()`, `AVG()`, `MAX()` مع دالة `NVL(..., 0)` الخاصة بـ Oracle لتفادي القيم الفارغة `NULL` عند خلو الجدول.
