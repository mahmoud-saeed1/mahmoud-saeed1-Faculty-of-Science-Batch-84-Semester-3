# التعامل مع البيانات والقوائم (Data and Collections Snippets)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة للتعامل مع حفظ البيانات وتمرير القوائم في تطبيقات JavaFX.

---

### [DATA-OBS-01] القوائم الديناميكية وحفظ السجلات
**Classification:** `COMPONENT (SUPPLEMENTARY - NOT EXPLICITLY COVERED IN THE COURSE)`

**Purpose:**
إنشاء قائمة ديناميكية من نوع `ObservableList` أو `ArrayList` لتخزين نصوص، أسماء طلاب، أو نتائج عمليات حسابية سابقة وعرضها.

**When to use:**
إذا طلب السؤال حفظ قائمة بالعمليات الحسابية السابقة أو تخزين عدة عناصر في الذاكرة.

**Required Imports:**
```java
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.ArrayList;
```

**Code:**
```java
// 1. إنشاء قائمة ديناميكية للأرقام أو النصوص
ObservableList<String> recordsList = FXCollections.observableArrayList();

// إضافة عناصر للقائمة
recordsList.add("User: Ahmed | Logged in");
recordsList.add("Calculation: 5 * 10 = 50");

// مسح القائمة
// recordsList.clear();
```

**Related Snippets:**
- `[CTRL-COMBO-01]`: `02-CONTROLS/SelectionControlsSnippets.md`
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/05-DATA-AND-COLLECTIONS">05-DATA-AND-COLLECTIONS</a> ⬅️ <b>البيانات والقوائم (DataBindingSnippets)</b>
</div>

# التعامل مع البيانات والقوائم (Data and Collections Snippets)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة للتعامل مع حفظ البيانات وتمرير القوائم في تطبيقات JavaFX.

---

### [DATA-OBS-01] القوائم الديناميكية وحفظ السجلات
<span style="background: #d97706; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">SUPPLEMENTARY</span>

**الغرض منه:** إنشاء قائمة ديناميكية من نوع `ObservableList` أو `ArrayList` لتخزين نصوص، أسماء طلاب، أو نتائج عمليات سابقة.

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #fbbf24; font-weight: bold;">[DATA-OBS-01] ObservableList Data Binding</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #d97706; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.ArrayList;

// 1. إنشاء قائمة ديناميكية للأرقام أو النصوص
ObservableList<String> recordsList = FXCollections.observableArrayList();

// إضافة عناصر للقائمة
recordsList.add("User: Ahmed | Logged in");
recordsList.add("Calculation: 5 * 10 = 50");
```
</div>

---

## روابط المجلدات ذات الصلة:
- 📁 [**05-DATA-AND-COLLECTIONS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/05-DATA-AND-COLLECTIONS)
- 📁 [**عناصر الاختيار في 02-CONTROLS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS)

</div>

