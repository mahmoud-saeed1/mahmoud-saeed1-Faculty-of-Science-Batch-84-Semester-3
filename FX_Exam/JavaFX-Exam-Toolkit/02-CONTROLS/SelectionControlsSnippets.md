# عناصر الاختيار والتواريخ (Selection & Date Controls)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لأزرار الراديو (RadioButton ومجموعتها ToggleGroup)، ومربعات الاختيار (CheckBox)، ومنتقي التواريخ (DatePicker)، والقوائم المنسدلة (ComboBox).

---

### [CTRL-RADIO-01] أزرار الاختيار ومجموعتها (RadioButton & ToggleGroup)
**Classification:** `COMPONENT`

**Purpose:**
إتاحة خيار واحد فقط للمستخدم من بين خيارات محددة (مثل: ذكر / أنثى، بكالوريوس / ماجستير).

**When to use:**
عندما يطلب السؤال تحديد الجنس (Gender) أو نوع العملية وتحديد خيار واحد حصرياً.

**Required Imports:**
```java
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
```

**Prerequisites:**
داخل دالة `start`.

**Code:**
```java
// 1. إنشاء أزرار الاختيار
RadioButton maleRadio = new RadioButton("male");
RadioButton femaleRadio = new RadioButton("female");

// 2. إنشاء مجموعة واحدة وربط الأزرار بها لمنع اختيار الاثنين معاً
ToggleGroup genderGroup = new ToggleGroup();
maleRadio.setToggleGroup(genderGroup);
femaleRadio.setToggleGroup(genderGroup);

// اختيار افتراضي لو طلب السؤال:
// maleRadio.setSelected(true);
```

**What to Customize:**
- أسماء المتغيرات: `maleRadio`, `femaleRadio`.
- اسم المجموعة: `genderGroup`.
- النصوص: `"male"`, `"female"`.

**Where to Place It:**
في دالة `start`.

**How to Integrate It:**
- أضف الأزرار إلى الـ Layout (مثلاً بجوار بعض أو في شبكة):
```java
gridpane.add(maleRadio, 1, 2);
gridpane.add(femaleRadio, 2, 2);
```
- لفحص الزر المختار:
```java
if (maleRadio.isSelected()) {
    // المستخدم اختار ذكر
}
```

**Common Mistakes:**
- نسيان عمل `setToggleGroup` لكل زر، مما يجعل المستخدم قادرًا على اختيار الاثنين في نفس الوقت!

**Related Snippets:**
- `[CTRL-CHECK-01]`: `02-CONTROLS/SelectionControlsSnippets.md`

---

### [CTRL-CHECK-01] مربع الاختيار (CheckBox)
**Classification:** `COMPONENT`

**Purpose:**
إتاحة الموافقة على شرط، أو اختيار ميزة معينة تقبل الصح والخطأ (Checked / Unchecked).

**When to use:**
عند وجود شرط مثل "أوافق على الشروط" أو "حفظ كلمة المرور" أو اختيار هوايات متعددة.

**Required Imports:**
```java
import javafx.scene.control.CheckBox;
```

**Prerequisites:**
داخل دالة `start`.

**Code:**
```java
// إنشاء مربع الاختيار
CheckBox agreeCheckBox = new CheckBox("I Agree...");

// فحص هل المستخدم اختاره:
// if (agreeCheckBox.isSelected()) { ... }
```

**What to Customize:**
- اسم المتغير: `agreeCheckBox`.
- النص: `"I Agree..."`.

**Where to Place It:**
في دالة `start`.

**How to Integrate It:**
- يضاف إلى الـ Layout:
```java
gridpane.add(agreeCheckBox, 1, 3);
```

**Related Snippets:**
- `[CTRL-RADIO-01]`: `02-CONTROLS/SelectionControlsSnippets.md`

---

### [CTRL-DATE-01] منتقي التاريخ (DatePicker)
**Classification:** `COMPONENT`

**Purpose:**
تمكين المستخدم من اختيار تاريخ محدد من تقويم مدمج، مع إمكانية وضع نص توضيحي للتنسيق.

**When to use:**
في شاشات التسجيل لطلب تاريخ الميلاد (Birth date) أو تاريخ الحجز أو التعيين.

**Required Imports:**
```java
import javafx.scene.control.DatePicker;
```

**Prerequisites:**
داخل دالة `start`.

**Code:**
```java
// إنشاء منتقي التاريخ
DatePicker birthDatePicker = new DatePicker();

// ضبط النص التوضيحي لصيغة التاريخ
birthDatePicker.setPromptText("mm/dd/yy");

// لقراءة التاريخ المختار برمجياً (لو طُلب):
// if (birthDatePicker.getValue() != null) {
//     String dateStr = birthDatePicker.getValue().toString();
// }
```

**What to Customize:**
- اسم المتغير: `birthDatePicker` أو `datepicker`.
- صيغة النص التوضيحي: `"mm/dd/yy"`.

**Where to Place It:**
في دالة `start`.

**How to Integrate It:**
- يضاف إلى الـ Layout مع الـ Label الخاص به:
```java
Label dateLabel = new Label("birth date");
gridpane.add(dateLabel, 0, 3);
gridpane.add(birthDatePicker, 1, 3);
```

**Related Snippets:**
- `[CTRL-LABEL-01]`: `02-CONTROLS/BasicControlsSnippets.md`

---

### [CTRL-COMBO-01] القائمة المنسدلة (ComboBox)
**Classification:** `COMPONENT (SUPPLEMENTARY - NOT EXPLICITLY COVERED IN THE COURSE)`

**Purpose:**
اختيار عنصر واحد من قائمة منسدلة خياراتها جاهزة (مثل: اختيار المدينة، القسم، الكلية).

**When to use:**
إذا طُلب خيار قائمة منسدلة.

**Required Imports:**
```java
import javafx.scene.control.ComboBox;
```

**Code:**
```java
ComboBox<String> cityComboBox = new ComboBox<>();
cityComboBox.getItems().addAll("Cairo", "Alexandria", "Giza");
cityComboBox.setValue("Cairo"); // قيمة افتراضية

// لقراءة القيمة المختارة:
// String selectedCity = cityComboBox.getValue();
```
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS">02-CONTROLS</a> ⬅️ <b>عناصر الاختيار والتواريخ (SelectionControlsSnippets)</b>
</div>

# عناصر الاختيار والتواريخ (Selection & Date Controls)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لأزرار الراديو (RadioButton ومجموعتها ToggleGroup)، ومربعات الاختيار (CheckBox)، ومنتقي التواريخ (DatePicker)، والقوائم المنسدلة (ComboBox).

---

### [CTRL-RADIO-01] أزرار الاختيار ومجموعتها (RadioButton & ToggleGroup)
<span style="background: #0284c7; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">COMPONENT</span>

**الغرض منه:** إتاحة خيار واحد فقط للمستخدم من بين خيارات محددة (مثل: ذكر / أنثى) ومنع التحديد المتعدد.

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #38bdf8; font-weight: bold;">[CTRL-RADIO-01] RadioButton & ToggleGroup</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #0284c7; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;

// 1. إنشاء أزرار الاختيار
RadioButton maleRadio = new RadioButton("male");
RadioButton femaleRadio = new RadioButton("female");

// 2. إنشاء مجموعة واحدة وربط الأزرار بها لمنع اختيار الاثنين معاً
ToggleGroup genderGroup = new ToggleGroup();
maleRadio.setToggleGroup(genderGroup);
femaleRadio.setToggleGroup(genderGroup);

// اختيار افتراضي لو طلب السؤال:
// maleRadio.setSelected(true);
```
</div>

**تنبيه مهم:** لو نسيت `setToggleGroup` لكل زر، المستخدم هيقدر يختار الزرين مع بعض وتنقص درجات في الامتحان!

---

### [CTRL-CHECK-01] مربع الاختيار (CheckBox)
<span style="background: #0284c7; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">COMPONENT</span>

**الغرض منه:** إتاحة الموافقة على شرط (I Agree) أو اختيار ميزة تقبل التحديد أو الإلغاء.

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #38bdf8; font-weight: bold;">[CTRL-CHECK-01] CheckBox Snippet</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #0284c7; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
import javafx.scene.control.CheckBox;

// إنشاء مربع الاختيار
CheckBox agreeCheckBox = new CheckBox("I Agree...");

// فحص هل المستخدم اختاره:
// if (agreeCheckBox.isSelected()) { ... }
```
</div>

---

### [CTRL-DATE-01] منتقي التاريخ (DatePicker)
<span style="background: #0284c7; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">COMPONENT</span>

**الغرض منه:** تمكين المستخدم من اختيار تاريخ محدد من تقويم مدمج، مع إمكانية وضع نص توضيحي للصيغة.

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #38bdf8; font-weight: bold;">[CTRL-DATE-01] DatePicker Snippet</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #0284c7; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
import javafx.scene.control.DatePicker;

// إنشاء منتقي التاريخ
DatePicker birthDatePicker = new DatePicker();

// ضبط النص التوضيحي لصيغة التاريخ
birthDatePicker.setPromptText("mm/dd/yy");

// لقراءة التاريخ المختار برمجياً (لو طُلب):
// if (birthDatePicker.getValue() != null) {
//     String dateStr = birthDatePicker.getValue().toString();
// }
```
</div>

---

### [CTRL-COMBO-01] القائمة المنسدلة (ComboBox)
<span style="background: #d97706; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">SUPPLEMENTARY</span>

**الكود الجاهز:**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #fbbf24; font-weight: bold;">[CTRL-COMBO-01] ComboBox Snippet</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #d97706; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
import javafx.scene.control.ComboBox;

ComboBox<String> cityComboBox = new ComboBox<>();
cityComboBox.getItems().addAll("Cairo", "Alexandria", "Giza");
cityComboBox.setValue("Cairo"); // قيمة افتراضية
```
</div>

---

## روابط المجلدات ذات الصلة:
- 📁 [**02-CONTROLS الأساسي**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS)
- 📁 [**نوافذ التنبيهات 06-DIALOGS-AND-ALERTS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/06-DIALOGS-AND-ALERTS)
- 📁 [**التحقق الشرطي في 03-EVENTS-AND-ACTIONS**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS)

</div>

