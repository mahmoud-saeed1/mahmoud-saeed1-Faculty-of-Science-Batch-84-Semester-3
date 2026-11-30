# تخطيط شبكة الـ GridPane (GridPane Snippets)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لإنشاء وضبط الحاوية الأساسية والأهم في جميع السكاشن: شبكة الـ GridPane، وضبط المسافات والمحاذاة وامتداد العناصر عبر الأعمدة والصفوف.

---

### [LAY-GRID-01] إعداد وتجهيز شبكة GridPane
**Classification:** `CONFIGURATION`

**Purpose:**
إنشاء شبكة مرتبة هندسياً وضبط المسافات الرأسية والأفقية بين الحقول وتوسيطها في منتصف الشاشة.

**When to use:**
في بداية دالة `start` لأي شاشة فورمة (Login، Registration، أو Calculator).

**Required Imports:**
```java
import javafx.scene.layout.GridPane;
import javafx.geometry.Pos;
import javafx.geometry.Insets; // لو هتحتاج تصفير الحواف
```

**Prerequisites:**
داخل دالة `start`.

**Code:**
```java
// 1. إنشاء الحاوية الشبكية
GridPane gridpane = new GridPane();

// 2. ضبط المسافات الأفقية بين الأعمدة (Hgap)
gridpane.setHgap(15); // المسافة بالبكسل

// 3. ضبط المسافات الرأسية بين الصفوف (Vgap)
gridpane.setVgap(15); // المسافة بالبكسل

// 4. ضبط المحاذاة في منتصف النافذة تماماً
gridpane.setAlignment(Pos.CENTER);

// 5. تصفير الحواف الخارجية (اختياري حسب كود سكشن 3)
gridpane.setPadding(Insets.EMPTY);

// --- طريقة إضافة العناصر العادية للشبكة ---
// gridpane.add(العنصر, رقم_العمود, رقم_الصف);
// مثال:
// gridpane.add(NameLabel, 0, 0);     // عمود 0، صف 0
// gridpane.add(NameTextField, 1, 0); // عمود 1، صف 0
// gridpane.add(PassLabel, 0, 1);     // عمود 0، صف 1
// gridpane.add(PasswordField, 1, 1); // عمود 1، صف 1
```

**What to Customize:**
- قيم الـ `setHgap` والـ `setVgap` (غالباً 10 أو 15).
- إحداثيات الأعمدة والصفوف لكل عنصر.

**Where to Place It:**
في دالة `start`، قبل إضافة العناصر إليها وقبل إعطائها لكائن `Scene`.

**Common Mistakes:**
- عكس ترتيب الإحداثيات! في JavaFX الإحداثيات هي: `(node, columnIndex, rowIndex)` وليس العكس (العمود الأول ثم الصف الثاني).

**Related Snippets:**
- `[LAY-SPAN-01]`: `04-LAYOUTS/GridPaneSnippets.md`
- `[UI-STAGE-01]`: `01-UI-AND-STAGE/StageAndSceneSnippets.md`

---

### [LAY-SPAN-01] امتداد العناصر لعدة أعمدة أو صفوف (Colspan & Rowspan)
**Classification:** `CONFIGURATION`

**Purpose:**
جعل عنصر معين (مثل عنوان رئيسي لشكل هندسي، أو زر عريض) يمتد ليغطي عمودين أو أكثر بدلاً من عمود واحد.

**When to use:**
استخدمه المعيد في سكشن 3 لعناوين الأشكال: `Rectangle calculation` و `circle calculation` ليأخذ العنوان عرض الجدول كاملاً.

**Required Imports:**
```java
import javafx.scene.layout.GridPane;
```

**Prerequisites:**
وجود كائن `GridPane` معرف مسبقاً وعنصر جاهز للإضافة.

**Code:**
```java
// إضافة عنصر يمتد على عمودين وصف واحد:
// الصيغة: gridpane.add(العنصر, رقم_العمود, رقم_الصف, عدد_الأعمدة_الممتدة, عدد_الصفوف);
gridpane.add(rectTitleLabel, 0, 0, 2, 1); // عمود 0، صف 0، يمتد على 2 أعمدة و 1 صف
```

**What to Customize:**
- `rectTitleLabel`: اسم العنصر (Label أو Button).
- `2`: عدد الأعمدة التي سيمتد عبرها.

**Where to Place It:**
أثناء رص العناصر داخل الـ GridPane.

**Related Snippets:**
- `[LAY-GRID-01]`: `04-LAYOUTS/GridPaneSnippets.md`
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS">04-LAYOUTS</a> ⬅️ <b>شبكة GridPane والدمج (GridPaneSnippets)</b>
</div>

# تخطيط شبكة الـ GridPane (GridPane Snippets)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لإنشاء وضبط الحاوية الأساسية والأهم في جميع السكاشن: شبكة الـ GridPane، وضبط المسافات والمحاذاة وامتداد العناصر عبر الأعمدة والصفوف.

---

### [LAY-GRID-01] إعداد وتجهيز شبكة GridPane
<span style="background: #059669; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">CONFIGURATION</span>

**الغرض منه:** إنشاء شبكة مرتبة هندسياً وضبط المسافات الرأسية والأفقية بين الحقول وتوسيطها في منتصف الشاشة.

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #34d399; font-weight: bold;">[LAY-GRID-01] GridPane Setup & Alignment</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #059669; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
import javafx.scene.layout.GridPane;
import javafx.geometry.Pos;
import javafx.geometry.Insets;

// 1. إنشاء الحاوية الشبكية
GridPane gridpane = new GridPane();

// 2. ضبط المسافات الأفقية بين الأعمدة (Hgap)
gridpane.setHgap(15); // المسافة بالبكسل

// 3. ضبط المسافات الرأسية بين الصفوف (Vgap)
gridpane.setVgap(15); // المسافة بالبكسل

// 4. ضبط المحاذاة في منتصف النافذة تماماً
gridpane.setAlignment(Pos.CENTER);

// 5. تصفير الحواف الخارجية (اختياري)
gridpane.setPadding(Insets.EMPTY);

// --- طريقة إضافة العناصر العادية للشبكة ---
// gridpane.add(العنصر, رقم_العمود, رقم_الصف);
// مثال:
// gridpane.add(NameLabel, 0, 0);     // عمود 0، صف 0
// gridpane.add(NameTextField, 1, 0); // عمود 1، صف 0
// gridpane.add(PassLabel, 0, 1);     // عمود 0، صف 1
// gridpane.add(PasswordField, 1, 1); // عمود 1، صف 1
```
</div>

---

### [LAY-SPAN-01] امتداد العناصر لعدة أعمدة أو صفوف (Colspan & Rowspan)
<span style="background: #059669; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">CONFIGURATION</span>

**الغرض منه:** جعل عنصر معين (مثل عنوان رئيسي لشكل هندسي، أو زر عريض) يمتد ليغطي عمودين أو أكثر بدلاً من عمود واحد.

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #34d399; font-weight: bold;">[LAY-SPAN-01] GridPane Colspan Spanning</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #059669; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
// إضافة عنصر يمتد على عمودين وصف واحد:
// الصيغة: gridpane.add(العنصر, رقم_العمود, رقم_الصف, عدد_الأعمدة_الممتدة, عدد_الصفوف);
gridpane.add(rectTitleLabel, 0, 0, 2, 1); // عمود 0، صف 0، يمتد على 2 أعمدة و 1 صف
```
</div>

---

## روابط المجلدات ذات الصلة:
- 📁 [**04-LAYOUTS الأساسي**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS)
- 📁 [**التخطيطات المدمجة VBox و FlowPane في CompositeLayoutSnippets.md**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS/CompositeLayoutSnippets.md)
- 📁 [**كلاس الشاشة والـ Scene في 01-UI-AND-STAGE**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/01-UI-AND-STAGE)

</div>

