# معماريّة وهيكلية نظام حجز الفنادق (System Architecture)

> **المادة:** برمجة حاسب آلي (عملي 207 - CS 207)  
> **البيئة المعتمدة:** NetBeans 8.2 / JDK 8 + JavaFX 8  
> **قاعدة البيانات:** Oracle Database 11g XE (`ojdbc6.jar`)  
> **الفكرة المختارة:** نظام إدارة وحجز الفنادق (Hotel Reservation System)  

---

## 1. نظرة عامة على المشروع

تم تصميم وتنفيذ مشروع **نظام حجز وإدارة الفنادق (Grand Nile Hotel Reservation System)** ليكون تطبيق JavaFX متكامل يربط بين **8 شاشات (Scenes)** متصلة منطقياً ومتصلة مباشرة بقاعدة بيانات **Oracle** مكونة من **4 جداول مرتبطة**، مع الالتزام الكامل بما تم دراسته في شيتات المعمل من **Sheet 1 إلى Sheet 7** دون أي تعقيد برمجي أو مكتبات خارجية.

---

## 2. جدول مطابقة متطلبات المشروع النهائي (CS 207)

| م | متطلب الدكتور / المشروع الرسمي | التطبيق الفعلي في المشروع | الشيت المرجعي |
|---|---|---|---|
| **1** | اختيار فكرة هادفة من القائمة المعتمدة | **Hotel Reservation System** (ربط منطقي كامل بين الموظفين والغرف والنزلاء والحجوزات والفواتير) | مواصفات المشروع |
| **2** | **7 مشاهد (Scenes) على الأقل** منظمة ومترابطة | تم بناء **8 مشاهد كاملة** مترابطة بسلاسة على نفس الـ `Stage` | Sheet 2 |
| **3** | استخدام عناصر التحكم الأساسية والمتقدمة | `Label`, `TextField`, `PasswordField`, `Button`, `RadioButton`, `ToggleGroup`, `CheckBox`, `DatePicker`, `ImageView`, `TableView`, `Alert` | Sheet 1, 2, 4, 7 |
| **4** | استخدام **CSS** لتنسيق الواجهات | ملف [`style.css`](../HotelReservationSystem/src/hotelreservationsystem/style.css) مربوط بكافة الـ 8 Scenes | Sheet 3 & Sheet 4 |
| **5** | الاتصال بقاعدة البيانات بنفس أسلوب آخر شيت | كلاس `dbConn` مع `OracleDriver` و `ojdbc6.jar` و `PreparedStatement` و `ResultSet` | Sheet 6 & Sheet 7 |
| **6** | وجود **أكثر من جدول** في قاعدة البيانات | **4 جداول مرتبطة** بمفاتيح أساسية وأجنبية (`hotel_users`, `hotel_rooms`, `hotel_guests`, `hotel_reservations`) | Sheet 6 & Sheet 7 + المشروع |
| **7** | عمليات الحساب والمنطق | حساب عدد الليالي آلياً من `DatePicker` + حساب تكلفة الغرفة والإفطار وخصم VIP | Sheet 3 + المشروع |

---

## 3. خريطة المشاهد الـ 8 (Scenes Map)

1. **المشهد الأول - شاشة تسجيل الدخول (`showLoginScene`):**
   - تعرض شعار الفندق (`ImageView`)، وحقول اسم المستخدم وكلمة المرور (`PasswordField`)، وتتحقق من صحة الحساب مباشرة من جدول `hotel_users` في Oracle.
2. **المشهد الثاني - شاشة إنشاء حساب موظف (`showSignUpScene`):**
   - مطابقة لتصميم شيت 2 (`TextField`, `PasswordField`, `RadioButton` للنوع مع `ToggleGroup`, `DatePicker` لتاريخ الميلاد، `CheckBox` للموافقة)، وتقوم بحفظ الموظف الجديد في جدول `hotel_users`.
3. **المشهد الثالث - لوحة التحكم الرئيسية (`showDashboardScene`):**
   - تعرض اسم الموظف المسجل حالياً مع أزرار تنقل واضحة ومنظمة إلى جميع أقسام الفندق الخمسة وزر تسجيل الخروج.
4. **المشهد الرابع - إدارة الغرف (`showRoomsScene`):**
   - إضافة غرفة، تعديل سعر الليلة، حذف غرفة، وعرض جميع الغرف لحظياً في `TableView<Room>` مربوط بجدول `hotel_rooms`، مع اختيار نوع الغرفة وحالتها عبر `RadioButton`.
5. **المشهد الخامس - تسجيل وإدارة النزلاء (`showGuestsScene`):**
   - تسجيل بيانات النزلاء، تعديل رقم الهاتف، حذف نزيل، وتحديد حالة العضوية `VIP` عبر `CheckBox` مع العرض الفوري في `TableView<Guest>`.
6. **المشهد السادس - حجز غرفة وحساب الفاتورة (`showBookingScene`):**
   - القلب المنطقي للنظام: يختار الموظف رقم النزيل ورقم الغرفة المتاحة وتاريخ الدخول والخروج (`DatePicker`) وخيار الإفطار (`CheckBox`) وخطة الخصم (`RadioButton`)، ثم يحسب عدد الليالي والتكلفة الإجمالية، وعند التأكيد يسجل الحجز في `hotel_reservations` ويحدث حالة الغرفة تلقائياً إلى `Occupied` في `hotel_rooms`.
7. **المشهد السابع - سجل الحجوزات والمغادرة (`showReservationsScene`):**
   - يعرض كافة الحجوزات مع أسماء النزلاء عبر استعلام `JOIN` بين `hotel_reservations` و `hotel_guests`، ويتيح تنفيذ عملية **Check-Out** التي تحوّل الحجز إلى `CheckedOut` وتُعيد الغرفة إلى حالة `Available` تلقائياً.
8. **المشهد الثامن - التقارير والإحصائيات الحية (`showReportsScene`):**
   - يطبق دوال التجميع في SQL (`COUNT`, `SUM`, `AVG`, `MAX` مع `NVL` كما في شيت 7) لعرض إجمالي الغرف، المتاحة، المشغولة، عدد النزلاء، إجمالي الإيرادات، متوسط تكلفة الحجز، وأعلى سعر غرفة.

---

## 4. مخطط تدفق المشاهد (Navigation Flow)

```mermaid
flowchart TD
    S1["Scene 1: Staff Login"] -->|"Sign Up Button"| S2["Scene 2: Staff Sign Up"]
    S2 -->|"Register / Back"| S1
    S1 -->|"Valid Oracle Login"| S3["Scene 3: Main Dashboard"]
    S3 -->|"Sign Out"| S1
    S3 -->|"Rooms"| S4["Scene 4: Rooms Management"]
    S3 -->|"Guests"| S5["Scene 5: Guests Registration"]
    S3 -->|"New Booking"| S6["Scene 6: Booking & Calculator"]
    S3 -->|"History & Check-Out"| S7["Scene 7: Reservations & Check-Out"]
    S3 -->|"Reports"| S8["Scene 8: Hotel Statistics"]
    S4 -->|"Back"| S3
    S5 -->|"Back"| S3
    S6 -->|"Back"| S3
    S7 -->|"Back"| S3
    S8 -->|"Back"| S3
```
