# دليل المناقشة الشفوية والأسئلة المتوقعة (Viva Defense Preparation)

تم تجهيز هذا الملف خصيصاً لمناقشة المشروع النهائي لمادة **برمجة حاسب آلي (عملي 207)**، ويضم أهم الأسئلة التي يطرحها الدكاترة والمعيدون مع الإجابة الدقيقة والمباشرة.

---

### س1: كيف تتنقل بين الـ 8 شاشات (Scenes) في مشروعك؟ وهل تفتح نافذة جديدة لكل شاشة؟
**الإجابة النموذجية:**  
لا، نستخدم نافذة واحدة فقط (`Stage primaryStage`) كما تعلمنا في **Sheet 2**، ولكل شاشة دالة خاصة تبني الـ Layout والـ `Scene` الخاص بها ثم تستدعي `stage.setScene(scene)` و `stage.setTitle(...)` لتغيير المحتوى بسلاسة داخل نفس النافذة، مع وجود زر `Back to Dashboard` للرجوع.

---

### س2: كيف ربطت التطبيق بقاعدة بيانات Oracle؟ وما وظيفة `ojdbc6.jar`؟
**الإجابة النموذجية:**  
أضفنا مكتبة **`ojdbc6.jar`** داخل مجلد `lib/` وربطناها في خصائص المشروع (`Libraries`)، لأنها تحتوي على الـ JDBC Driver الخاص بـ Oracle. وفي كلاس `dbConn.java` استدعينا:
```java
Class.forName("oracle.jdbc.driver.OracleDriver");
conn = DriverManager.getConnection("jdbc:oracle:thin:students/123@localhost:1521/XE");
```
لفتح الاتصال وإرجاع كائن `Connection` لتنفيذ أوامر SQL عبر `PreparedStatement` واستقبال النتائج عبر `ResultSet` (نفس طريقة **Sheet 6** و **Sheet 7**).

---

### س3: لماذا استخدمت `PreparedStatement` مع علامات الاستفهام `?` بدلاً من دمج النصوص مباشرة في SQL؟
**الإجابة النموذجية:**  
استخدمنا `PreparedStatement` كما هو مشروح في **Sheet 6 و 7** لسببين:
1. سهولة تمرير القيم من حقول الإدخال (`pst.setInt(1, id)`، `pst.setString(2, name)`) بدون أخطاء علامات التنصيص `'`.
2. حماية الاستعلامات من أخطاء الإدخال وثغرات SQL Injection.

---

### س4: اشرح لي كيف يعرض `TableView` البيانات من قاعدة البيانات؟
**الإجابة النموذجية:**  
نتبع خطوات **Sheet 4 و Sheet 7**:
1. أنشأنا كلاس Model لكل جدول (`Room`, `Guest`, `Reservation`) فيه الـ attributes و الـ getters/setters.
2. أنشأنا `ObservableList` (مثل `FXCollections.observableArrayList()`).
3. ربطنا كل `TableColumn` بالخاصية المقابلة باستخدام `new PropertyValueFactory<>("roomId")` التي تستدعي `getRoomId()` أوتوماتيكياً.
4. عند قراءة البيانات من `ResultSet` ننشئ كائناً لكل صف ونضيفه إلى الـ `ObservableList` المرتبطة بالـ `TableView`.

---

### س5: ما الدليل على أن الجداول في قاعدة البيانات مترابطة وليست مجرد جداول منفصلة بلا معنى؟
**الإجابة النموذجية:**  
في قاعدة البيانات يوجد جدولان أساسيان هما `hotel_guests` و `hotel_rooms`، وجدول ثالث يربطهما وهو `hotel_reservations` عبر مفتاحين أجنبيين (`FOREIGN KEY`) لـ `guest_id` و `room_id`.  
وعملياً داخل البرنامج:
- لا يمكن حجز غرفة إلا إذا كان النزيل مسجلاً فعلاً في جدول النزلاء وكانت الغرفة متاحة (`Available`).
- عند تأكيد الحجز تتغير حالة الغرفة تلقائياً إلى `Occupied` في جدول `hotel_rooms`.
- عند عمل `Check Out` من شاشة الحجوزات تتغير حالة الحجز إلى `CheckedOut` وتعود الغرفة تلقائياً لـ `Available`.
- شاشة سجل الحجوزات تنفذ استعلام `JOIN` لجلب اسم النزيل من جدول `hotel_guests` وعرضه في جدول الحجوزات.

---

### س6: كيف حسبت عدد الليالي والتكلفة الإجمالية للحجز؟
**الإجابة النموذجية:**  
في شاشة الحجز نأخذ تاريخ الدخول وتاريخ الخروج من عنصري `DatePicker` ككائنات `LocalDate` (كما في **Sheet 2**)، ونتحقق أن تاريخ الخروج بعد تاريخ الدخول، ثم نحسب فرق الأيام بـ:
```java
long nights = outDate.toEpochDay() - inDate.toEpochDay();
```
بعدها نجلب سعر الليلة للغرفة من قاعدة البيانات، وإذا كان مربع اختيار الإفطار محدداً نضيف 150 جنيه عن كل ليلة، وإذا تم اختيار خطة `VIP` من `RadioButton` نضرب الإجمالي في `0.90` لتطبيق خصم 10%.

---

### س7: كيف ربطت ملف الـ CSS وأين وضعته؟
**الإجابة النموذجية:**  
وضعنا ملف `style.css` داخل حزمة الكود `src/hotelreservationsystem/` وربطناه بكل `Scene` عبر دالة `applyStyle(Scene scene)` باستخدام:
```java
scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
```
واستخدمنا كلاسات التنسيق مثل `.root`, `.button`, `.title-label`, `.card-box`, `.table-view` بنفس أسلوب **Sheet 3 و Sheet 4**.

---

### س8: لو طلب منك الدكتور تعديلاً سريعاً وقت المناقشة، كيف تتصرف؟
- **لو طلب تغيير نسبة خصم VIP من 10% إلى 20%:** توجه لدالة `showBookingScene` وغير `0.90` إلى `0.80` في سطر حساب التكلفة في الدالتين (`btnCalc` و `btnBook`).
- **لو طلب إضافة إحصائية جديدة مثل أقل سعر غرفة `MIN(price_per_night)`:** توجه لدالة `showReportsScene` وأضف `Label` جديد مع استعلام `"SELECT NVL(MIN(price_per_night), 0) FROM hotel_rooms"`.
- **لو طلب إضافة نوع غرفة رابع (مثل `Family`):** أضف `RadioButton rbFamily = new RadioButton("Family");` لنفس الـ `ToggleGroup` في `showRoomsScene` وأضفه للشرط.
