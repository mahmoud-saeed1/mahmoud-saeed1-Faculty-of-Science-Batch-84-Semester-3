# [Syntax] شرح السنتكس والأكواد سطر بسطر (Web Syntax & Code Walkthrough)

دليل تعليمي مفصل يشرح لغة الكود وطريقة عمل كل تقنية تم استخدامها في مشروع الويب (HTML, CSS, JavaScript, PHP, MySQL)، لضمان الإلمام التام بكل سطر أثناء المناقشة العملية.

---

## 1. عناصر الـ HTML5 المتقدمة (مطابقة Lab 2 و Lab 3)

### أ. جدول المقارنة الفنية باستخدام `colspan` و `rowspan` (شيت Lab 2):
```html
<table class="specs-table">
    <thead>
        <tr>
            <th rowspan="2">Specification Category</th>
            <th colspan="2">Official Laptop Configurations</th>
            <th rowspan="2">Developer Essentials Kit</th>
        </tr>
        <tr>
            <th>TechZone Pro 16</th>
            <th>TechZone Air 14</th>
        </tr>
    </thead>
```
- **`rowspan="2"`:** تجعل الخلية تدمج صفين رأسيين معاً (تغطي ارتفاع صفين).
- **`colspan="2"`:** تجعل الخلية تدمج عمودين أفقيين معاً (عنوان رئيسي يغطي اللاب توب الأول والتاني تحته).
- هذا هو التطبيق الحرفي لما تم تدريسه في شيت المعمل (Lab 2 - Exercise 2).

### ب. عناصر النماذج (Forms) في `contact.html` (شيت Lab 3):
- **حقول الاختيار الفردي (Radio Buttons):**
  ```html
  <input type="radio" name="inquiry_type" value="New Purchase" checked>
  <input type="radio" name="inquiry_type" value="Warranty Service">
  ```
  نفس الـ `name="inquiry_type"` في كل الأزرار هو السر الذي يجعل المتصفح يسمح باختيار زر واحد فقط في المرة الواحدة كما ورد في شيت Lab 3 و Lab 6.
- **القوائم المنسدلة (Dropdown Select):**
  ```html
  <select id="hardware_interest" name="hardware_interest">
      <option value="TechZone Pro 16">TechZone Pro 16 Laptop</option>
  ```
- **حقل النصوص متعدد الأسطر (Textarea):**
  ```html
  <textarea id="message" name="message" rows="4"></textarea>
  ```

---

## 2. أكواد الـ CSS3 والأنيميشن المخصص (Requirement 8 & 9)

### أ. كيفية عمل الأنيميشن بـ `@keyframes`:
```css
@keyframes heroFadeIn {
    0% {
        opacity: 0;
        transform: translateY(-20px);
    }
    100% {
        opacity: 1;
        transform: translateY(0);
    }
}
```
- نبدأ من الشفافية الكاملة `opacity: 0` والإزاحة لأعلى `translateY(-20px)`.
- عند 100% يظهر العنصر بالكامل في موضعه الأصلي بسلاسة.
- يتم تطبيقها على العنصر عبر: `animation: heroFadeIn 1.2s ease-out forwards;`.

### ب. شارة التاريخ النابضة (`@keyframes pulseBadge`):
تستخدم خاصية `box-shadow` مع تدرج شفافية اللون الأزرق لتعطي تأثير النبض الخفيف الحي.

---

## 3. أكواد الـ JavaScript والتعامل مع الـ DOM (مطابقة Lab 6)

### أ. التاريخ الحي على الصفحة الرئيسية (`home.js` - Requirement 6):
```javascript
var today = new Date();
var options = { weekday: 'long', year: 'numeric', month: 'long', day: 'numeric' };
var formattedDate = today.toLocaleDateString("en-US", options);
document.getElementById("current-date").textContent = "[Date] Today's Date: " + formattedDate;
```
- كائن `new Date()` يقرأ توقيت وتاريخ جهاز المستخدم لحظياً.
- دالة `toLocaleDateString` تحوله لنص منسق يحتوي اليوم والشهر والسنة.
- خاصية `textContent` تغير النص الداخلي للشارة بدون إعادة تحميل الصفحة.

### ب. خوارزمية حساب الخصم المتدرج في `calculator.js` (تطبيق Lab 6 Exercise 22):
```javascript
var discountRate = 0.0;
if (unitPrice <= 6500) {
    discountRate = 0.10; // 10% للأجهزة الأقل من 6500 جنيه
} else if (unitPrice <= 12500) {
    discountRate = 0.15; // 15% للفئة المتوسطة
} else {
    discountRate = 0.20; // 20% للفئة العليا
}
var discountAmount = subtotal * discountRate;
var finalTotal = (subtotal - discountAmount) + (warrantyFee * quantity);
```
- هذا المنطق مطابق تماماً للمسألة رقم 22 في شيت Lab 6 الخاصة بحساب خصومات الهارد ديسك بناءً على السعة والسعر.

### ج. التحقق من صحة الفورم في `contact.js`:
- التأكد من أن الاسم أكبر من 3 أحرف.
- فحص الإيميل بنمط `Regex` للتأكد من وجود `@` والدومين.
- التأكد من أن رقم الهاتف أرقام فقط بواسطة `isNaN(phone)`.
- إذا وجد خطأ يتم استدعاء `e.preventDefault()` لمنع الإرسال وإظهار رسائل التنبيه.

---

## 4. سكربتات الـ PHP والربط بقاعدة البيانات MySQL (Requirement 10)

### أ. ملف الاتصال `db_connect.php`:
```php
$conn = mysqli_connect("localhost", "root", "", "techzone_db");
if (!$conn) {
    die("Database Connection Failed: " . mysqli_connect_error());
}
mysqli_set_charset($conn, "utf8mb4");
```
- اتصال إجرائي قياسي بـ `mysqli_connect`.
- `mysqli_set_charset` لضمان قراءة وكتابة الحروف العربية والإنجليزية بشكل سليم.

### ب. حفظ البيانات وحمايتها في `submit_contact.php`:
```php
$full_name = mysqli_real_escape_string($conn, trim($_POST['full_name']));
$sql = "INSERT INTO contact_messages (full_name, email, phone, message) 
        VALUES ('$full_name', '$email', '$phone', '$message')";
mysqli_query($conn, $sql);
```
- دالة `mysqli_real_escape_string` تحمي الاستعلام من الرموز الخاصة وتمنع الـ SQL Injection.
- دالة `mysqli_query` تنفذ أمر الإضافة في جدول MySQL.

### ج. قراءة وعرض البيانات في `view_messages.php`:
```php
$result = mysqli_query($conn, "SELECT * FROM contact_messages ORDER BY id DESC");
while ($row = mysqli_fetch_assoc($result)) {
    echo "<tr><td>" . htmlspecialchars($row['full_name']) . "</td></tr>";
}
```
- حلقة `while` مع `mysqli_fetch_assoc` تقرأ السجلات صفاً وراء صف من قاعدة البيانات وتعرضها في جدول HTML حي.
