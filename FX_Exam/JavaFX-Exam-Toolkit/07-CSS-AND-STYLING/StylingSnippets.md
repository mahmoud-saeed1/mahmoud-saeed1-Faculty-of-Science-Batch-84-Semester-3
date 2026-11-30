# التنسيق السريع والمباشر (Inline CSS & Styling Snippets)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لإضافة تنسيقات سريعة (ألوان، خطوط، إطارات) على عناصر الشاشة مباشرة باستخدام دالة `setStyle` دون الحاجة لملفات CSS خارجية.

`SUPPLEMENTARY - NOT EXPLICITLY COVERED IN THE COURSE`

---

### [STYLE-INLINE-01] التنسيق المباشر السريع (Inline Style)
**Classification:** `CONFIGURATION (SUPPLEMENTARY)`

**Purpose:**
تلوين الأزرار، تكبير حجم الخطوط، وتغيير ألوان النصوص والخلفيات بسهولة وبسطر واحد.

**When to use:**
إذا طلب السؤال تمييز زر النتيجة بلون أخضر، أو جعل الخط عريضاً وكبيراً، أو إعطاء خلفية للحاوية.

**Required Imports:**
لا تحتاج أي استيرادات خاصة؛ الدالة `.setStyle(...)` موجودة في جميع كائنات JavaFX Node.

**Code:**
```java
// 1. تلوين زرار بخلفية خضراء وكتابة بيضاء
SubmitButton.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-font-weight: bold;");

// 2. تلوين زرار المسح بلون أحمر
ClearButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");

// 3. تكبير وتلوين عنوان أو لابل النتيجة
resultLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #2980b9; -fx-font-weight: bold;");

// 4. تغيير لون خلفية الـ GridPane كاملة
gridpane.setStyle("-fx-background-color: #f5f6fa; -fx-padding: 20px;");
```

**What to Customize:**
- ألوان الـ Hex (مثل `#2ecc71` للأخضر، `#e74c3c` للأحمر، `#3498db` للأزرق).
- أحجام الخطوط `14px`, `16px`.

**Where to Place It:**
في دالة `start` بعد إنشاء العناصر.

**Common Mistakes:**
- نسيان كتابة `-fx-` قبل اسم الخاصية (في JavaFX كل خواص CSS تبدأ بـ `-fx-`).

**Related Snippets:**
- `[CTRL-BTN-01]`: `02-CONTROLS/BasicControlsSnippets.md`
- `[CTRL-LABEL-01]`: `02-CONTROLS/BasicControlsSnippets.md`
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/07-CSS-AND-STYLING">07-CSS-AND-STYLING</a> ⬅️ <b>التنسيق السريع المباشر (StylingSnippets)</b>
</div>

# التنسيق السريع والمباشر (Inline CSS & Styling Snippets)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لإضافة تنسيقات سريعة (ألوان، خطوط، إطارات) على عناصر الشاشة مباشرة باستخدام دالة `setStyle` دون الحاجة لملفات CSS خارجية.

`SUPPLEMENTARY - NOT EXPLICITLY COVERED IN THE COURSE`

---

### [STYLE-INLINE-01] التنسيق المباشر السريع (Inline Style)
<span style="background: #d97706; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">SUPPLEMENTARY</span>

**الغرض منه:** تلوين الأزرار، تكبير حجم الخطوط، وتغيير ألوان النصوص والخلفيات بسهولة وبسطر واحد.

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #fbbf24; font-weight: bold;">[STYLE-INLINE-01] Quick Inline Styling</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #d97706; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
// 1. تلوين زرار بخلفية خضراء وكتابة بيضاء
SubmitButton.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-font-weight: bold;");

// 2. تلوين زرار المسح بلون أحمر
ClearButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");

// 3. تكبير وتلوين عنوان أو لابل النتيجة
resultLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #2980b9; -fx-font-weight: bold;");

// 4. تغيير لون خلفية الـ GridPane كاملة
gridpane.setStyle("-fx-background-color: #f5f6fa; -fx-padding: 20px;");
```
</div>

---

## روابط المجلدات ذات الصلة:
- 📁 [**07-CSS-AND-STYLING**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/07-CSS-AND-STYLING)
- 📁 [**الأزرار في 02-CONTROLS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS)

</div>

