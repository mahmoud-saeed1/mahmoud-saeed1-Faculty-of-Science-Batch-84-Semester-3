# شرح السنتكس والأكواد سطر بسطر (Syntax & Code Walkthrough)

يوضح هذا الدليل كل جزء برمجي داخل مشروع **نظام حجز الفنادق (`HotelReservationSystem`)** ويربطه مباشرة بالشيت العملي الذي تم شرح الفكرة فيه حتى تكون مستعداً تماماً لشرح أي سطر في المناقشة.

---

## 1. هيكل الملفات والكلاسات داخل `src/hotelreservationsystem/`

1. **`HotelReservationApp.java`:** الكلاس الرئيسي الذي يرث من `Application` ويحتوي على دالة `start(Stage primaryStage)` ودوال بناء المشاهد الـ 8.
2. **`dbConn.java`:** كلاس مساعد يحتوي على دالة `DBConnection()` للاتصال بقاعدة بيانات Oracle 11g XE (نفس أسلوب شيت 6 وشيت 7).
3. **`Room.java`:** كلاس يمثل صفاً واحداً في جدول الغرف `hotel_rooms` لربطه مع `TableView<Room>`.
4. **`Guest.java`:** كلاس يمثل صفاً واحداً في جدول النزلاء `hotel_guests` لربطه مع `TableView<Guest>`.
5. **`Reservation.java`:** كلاس يمثل سجل الحجز مع اسم النزيل للعرض في `TableView<Reservation>`.
6. **`style.css`:** ملف التنسيق الخارجي لجميع الواجهات والأزرار والجداول.
7. **`hotel_logo.png`:** صورة الشعار المعروضة في شاشة تسجيل الدخول عبر `ImageView`.

---

## 2. التنقل بين الـ 8 مشاهد (Multi-Scene Switching - Sheet 2)

بدلاً من فتح 8 نوافذ منفصلة تزعج المستخدم، نحتفظ بمرجع النافذة الرئيسية `Stage stage` ونمرره لكل دالة لبناء المشهد الجديد واستبداله عبر `stage.setScene(scene)`:

```java
// في نقطة البداية نستدعي المشهد الأول
@Override
public void start(Stage primaryStage) {
    showLoginScene(primaryStage);
}

// وعند الضغط على زر الانتقال إلى الشاشة التالية:
btnRooms.setOnAction((ActionEvent e) -> showRoomsScene(stage));
```

---

## 3. عناصر التحكم والتخطيطات (Controls & Layouts - Sheet 1, 2, 3)

### أ. تخطيط الشبكة والبطاقات (`GridPane`, `HBox`, `VBox`)
نستخدم `GridPane` لترتيب التسميات (`Label`) أمام حقول الإدخال (`TextField`, `PasswordField`, `DatePicker`)، مع خاصية `colspan` لدمج عمودين لعنوان الشاشة أو الأزرار كما في شيت 1 و 3:

```java
GridPane grid = new GridPane();
grid.setHgap(12);
grid.setVgap(12);
grid.setAlignment(Pos.CENTER);
grid.setPadding(new Insets(25));
grid.getStyleClass().add("card-box");

grid.add(logoView, 0, 0, 2, 1); // العمود 0، الصف 0، يمتد على عمودين وصف واحد
grid.add(userLbl, 0, 2);
grid.add(txtUser, 1, 2);
```

### ب. أزرار الاختيار (`RadioButton` & `ToggleGroup` - Sheet 2)
لضمان اختيار قيمة واحدة فقط (مثل نوع الغرفة `Single` أو `Double` أو `Suite`، أو النوع `Male`/`Female`) نضع الأزرار داخل `ToggleGroup` واحد:

```java
ToggleGroup typeGroup = new ToggleGroup();
RadioButton rbSingle = new RadioButton("Single");
rbSingle.setToggleGroup(typeGroup);
rbSingle.setSelected(true);
RadioButton rbDouble = new RadioButton("Double");
rbDouble.setToggleGroup(typeGroup);
RadioButton rbSuite = new RadioButton("Suite");
rbSuite.setToggleGroup(typeGroup);
```

### ج. مربع الاختيار ومنتقي التاريخ (`CheckBox` & `DatePicker` - Sheet 2)
في شاشة إنشاء الحساب وشاشة الحجز نستخدم `DatePicker` لاختيار التواريخ بسهولة، ونحسب فرق الأيام لعدد الليالي باستخدام `toEpochDay()`:

```java
LocalDate inDate = dpCheckIn.getValue();
LocalDate outDate = dpCheckOut.getValue();
if (inDate == null || outDate == null || !outDate.isAfter(inDate)) {
    showAlert(Alert.AlertType.WARNING, "Invalid Dates", "Check-Out date must be after Check-In date.");
    return;
}
long nights = outDate.toEpochDay() - inDate.toEpochDay();
```

---

## 4. الجداول وربط البيانات (`TableView` & `PropertyValueFactory` - Sheet 4 & 7)

لربط بيانات قاعدة البيانات بجدول `TableView` داخل JavaFX:
1. ننشئ قائمة مراقبة `ObservableList<Room> roomList = FXCollections.observableArrayList();`.
2. ننشئ أعمدة الجدول `TableColumn<Room, Type>` ونربط كل عمود باسم الخاصية (التي تقابل دالة `get...()` في كلاس `Room.java`) باستخدام `PropertyValueFactory`:

```java
TableColumn<Room, Integer> colId = new TableColumn<>("Room ID");
colId.setCellValueFactory(new PropertyValueFactory<>("roomId")); // يستدعي getRoomId() تلقائياً

TableColumn<Room, Double> colPrice = new TableColumn<>("Price/Night");
colPrice.setCellValueFactory(new PropertyValueFactory<>("pricePerNight")); // يستدعي getPricePerNight()

roomTable.setItems(roomList);
```

عند استدعاء `loadRooms(roomList, false)`، يتم تفريغ القائمة بـ `list.clear()` وإعادة تعبئتها من `ResultSet`، فيتحدث الجدول على الشاشة فوراً.

---

## 5. تنسيق CSS والصور (`style.css` & `ImageView` - Sheet 2, 3, 4)

نحفظ ملف [`style.css`](../HotelReservationSystem/src/hotelreservationsystem/style.css) وصورة [`hotel_logo.png`](../HotelReservationSystem/src/hotelreservationsystem/hotel_logo.png) داخل نفس حزمة المشروع `hotelreservationsystem/`، ونقوم بتحميل الـ CSS على كل مشهد عبر دالة موحدة:

```java
private void applyStyle(Scene scene) {
    URL cssUrl = getClass().getResource("style.css");
    if (cssUrl != null) {
        scene.getStylesheets().add(cssUrl.toExternalForm());
    }
}
```

وفي ملف `style.css` استخدمنا كلاسات التنسيق القياسية الخاصة بـ JavaFX مثل:
- `.root` لتحديد لون الخلفية والخط العام.
- `.button` و `.button:hover` لتلوين الأزرار وإضافة تأثير عند مرور الماوس.
- `.title-label` و `.card-box` و `.result-label` لعرض العناوين والبطاقات ونتائج الحسابات بشكل احترافي مرتب.
- `.table-view .column-header-background` لتلوين رأس الجدول باللون الكحلي الداكن `#1e3a5f` مع خط أبيض واضح.
