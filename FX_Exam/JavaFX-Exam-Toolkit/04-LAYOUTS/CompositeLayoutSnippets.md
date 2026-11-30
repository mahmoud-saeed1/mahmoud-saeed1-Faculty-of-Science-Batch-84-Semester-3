# التخطيطات المدمجة والمركبة (Composite Layouts: VBox & FlowPane)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لدمج وتجميع عدة حاويات معاً (Nested Layouts) كما ورد في سكشن 3 لحاسبة الأشكال الهندسية.

---

### [LAY-VBOX-01] التخطيط العمودي (VBox)
**Classification:** `CONFIGURATION`

**Purpose:**
رص الحاويات أو العناصر رأسياً تحت بعضها البعض تلقائياً.

**When to use:**
عندما ترغب في وضع جدولين تحت بعض (مثل جدول الدائرة وجدول المربع في سكشن 3).

**Required Imports:**
```java
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
```

**Prerequisites:**
وجود حاويات سابقة جاهزة لتجميعها (مثل `gridpane1` و `gridpane2`).

**Code:**
```java
// إنشاء حاوية VBox ووضع الحاويات الفرعية بداخلها رأسياً
VBox vbox = new VBox(c, sq); // c هو شبكة الدائرة، و sq هو شبكة المربع

// إمكانية تصفير أو تحديد الهوامش
vbox.setPadding(Insets.EMPTY);

// لو عايز مسافة رأسية بين العناصر داخل الـ VBox (اختياري):
// vbox.setSpacing(15);
```

**What to Customize:**
- أسماء الحاويات أو العناصر الموضوعة داخل القوسين `(c, sq)`.

**Where to Place It:**
في دالة `start` بعد الانتهاء من تجهيز الحاويات الفرعية.

**Related Snippets:**
- `[LAY-FLOW-01]`: `04-LAYOUTS/CompositeLayoutSnippets.md`
- `[LAY-GRID-01]`: `04-LAYOUTS/GridPaneSnippets.md`

---

### [LAY-FLOW-01] التخطيط المتدفق (FlowPane)
**Classification:** `CONFIGURATION`

**Purpose:**
رص الحاويات والعناصر جنباً إلى جنب بشكل انسيابي، وإذا انتهى عرض الشاشة ينزل السطر التالي تلقائياً.

**When to use:**
في سكشن 3 لتجميع شبكة المستطيل (gridpane) بجوار العمود الرأسي (vbox) لتكوين الشاشة الكلية.

**Required Imports:**
```java
import javafx.scene.layout.FlowPane;
```

**Prerequisites:**
الحاويات التي سيتم جمعها (مثل `gridpane` و `vbox`).

**Code:**
```java
// تجميع شبكة المستطيل وشبكة الـ VBox معاً في FlowPane
FlowPane flow = new FlowPane(gridpane, vbox);

// وضع الحاوية النهائية FlowPane كحاوية رئيسية للمشهد:
Scene scene = new Scene(flow, 900, 600);
primaryStage.setScene(scene);
```

**What to Customize:**
- الحاويات الممررة لـ `FlowPane`.
- أبعاد المشهد `(900, 600)`.

**Where to Place It:**
كآخر حاوية جامعة قبل إنشاء الـ `Scene`.

**Related Snippets:**
- `[LAY-VBOX-01]`: `04-LAYOUTS/CompositeLayoutSnippets.md`
- `[UI-STAGE-01]`: `01-UI-AND-STAGE/StageAndSceneSnippets.md`

---

### [LAY-HBOX-01] التخطيط الأفقي (HBox)
**Classification:** `CONFIGURATION (SUPPLEMENTARY - NOT EXPLICITLY COVERED IN THE COURSE)`

**Purpose:**
رص مجموعة أزرار أو عناصر أفقياً بجوار بعضها بمسافة محددة.

**When to use:**
إذا طُلب وضع زري Submit و Clear بجوار بعض في صف واحد مفصول بمسافات.

**Required Imports:**
```java
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;
```

**Code:**
```java
HBox buttonBox = new HBox(10); // مسافة 10 بكسل أفقية بين الأزرار
buttonBox.setAlignment(Pos.CENTER);
buttonBox.getChildren().addAll(SubmitButton, ClearButton);
```
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS">04-LAYOUTS</a> ⬅️ <b>التخطيطات المدمجة VBox & FlowPane</b>
</div>

# التخطيطات المدمجة والمركبة (Composite Layouts: VBox & FlowPane)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لدمج وتجميع عدة حاويات معاً (Nested Layouts) كما ورد في سكشن 3 لحاسبة الأشكال الهندسية.

---

### [LAY-VBOX-01] التخطيط العمودي (VBox)
<span style="background: #059669; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">CONFIGURATION</span>

**الغرض منه:** رص الحاويات أو العناصر رأسياً تحت بعضها البعض تلقائياً.

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #34d399; font-weight: bold;">[LAY-VBOX-01] VBox Vertical Layout</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #059669; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;

// إنشاء حاوية VBox ووضع الحاويات الفرعية بداخلها رأسياً
VBox vbox = new VBox(c, sq); // c هو شبكة الدائرة، و sq هو شبكة المربع

// إمكانية تصفير أو تحديد الهوامش
vbox.setPadding(Insets.EMPTY);

// لو عايز مسافة رأسية بين العناصر داخل الـ VBox (اختياري):
// vbox.setSpacing(15);
```
</div>

---

### [LAY-FLOW-01] التخطيط المتدفق (FlowPane)
<span style="background: #059669; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">CONFIGURATION</span>

**الغرض منه:** رص الحاويات والعناصر جنباً إلى جنب بشكل انسيابي، وإذا انتهى عرض الشاشة ينزل السطر التالي تلقائياً.

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #34d399; font-weight: bold;">[LAY-FLOW-01] FlowPane Root Layout</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #059669; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
import javafx.scene.layout.FlowPane;

// تجميع شبكة المستطيل وشبكة الـ VBox معاً في FlowPane
FlowPane flow = new FlowPane(gridpane, vbox);

// وضع الحاوية النهائية FlowPane كحاوية رئيسية للمشهد:
Scene scene = new Scene(flow, 900, 600);
primaryStage.setScene(scene);
```
</div>

---

### [LAY-HBOX-01] التخطيط الأفقي (HBox)
<span style="background: #d97706; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">SUPPLEMENTARY</span>

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #fbbf24; font-weight: bold;">[LAY-HBOX-01] HBox Horizontal Layout</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #d97706; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;

HBox buttonBox = new HBox(10); // مسافة 10 بكسل أفقية بين الأزرار
buttonBox.setAlignment(Pos.CENTER);
buttonBox.getChildren().addAll(SubmitButton, ClearButton);
```
</div>

---

## روابط المجلدات ذات الصلة:
- 📁 [**04-LAYOUTS الأساسي**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS)
- 📁 [**شبكة الـ GridPane في GridPaneSnippets.md**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS/GridPaneSnippets.md)
- 📁 [**أمثلة التطبيقات في 09-COMPLETE-EXAMPLES**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/09-COMPLETE-EXAMPLES)

</div>

