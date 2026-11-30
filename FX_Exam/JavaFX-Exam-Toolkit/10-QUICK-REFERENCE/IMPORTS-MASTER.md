# الدليل الشامل للاستيرادات (Imports Master Guide)

جميع حزم الـ `import` التي يمكن أن تحتاجها في أي سؤال لـ JavaFX، مرتبة حسب الاستخدام لمنع أي خطأ تجميع (Red Lines) في الكود.

---

## 1. باقة الاستيرادات الجاهزة (All-in-One Master Imports)
انسخ هذا البلوك وضعه في أعلى ملفك لتغطية 99% من عناصر الكورس بضربة واحدة:

```java
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.event.ActionEvent;
```

---

## 2. جدول الاستيرادات التفصيلي لكل كلاس

| الكلاس المستخدم | حزمة الاستيراد الكاملة (Full Import) |
|---|---|
| `Application` | `import javafx.application.Application;` |
| `Stage` | `import javafx.stage.Stage;` |
| `Scene` | `import javafx.scene.Scene;` |
| `Label` | `import javafx.scene.control.Label;` |
| `TextField` | `import javafx.scene.control.TextField;` |
| `PasswordField` | `import javafx.scene.control.PasswordField;` |
| `Button` | `import javafx.scene.control.Button;` |
| `RadioButton` | `import javafx.scene.control.RadioButton;` |
| `ToggleGroup` | `import javafx.scene.control.ToggleGroup;` |
| `CheckBox` | `import javafx.scene.control.CheckBox;` |
| `DatePicker` | `import javafx.scene.control.DatePicker;` |
| `Alert` | `import javafx.scene.control.Alert;` |
| `AlertType` | `import javafx.scene.control.Alert.AlertType;` |
| `GridPane` | `import javafx.scene.layout.GridPane;` |
| `VBox` | `import javafx.scene.layout.VBox;` |
| `FlowPane` | `import javafx.scene.layout.FlowPane;` |
| `HBox` *(SUPPLEMENTARY)* | `import javafx.scene.layout.HBox;` |
| `Pos` (Center, etc.) | `import javafx.geometry.Pos;` |
| `Insets` (Padding) | `import javafx.geometry.Insets;` |
| `ActionEvent` | `import javafx.event.ActionEvent;` |
| `EventHandler` | `import javafx.event.EventHandler;` |
| `ComboBox` *(SUPPLEMENTARY)* | `import javafx.scene.control.ComboBox;` |
| `TextArea` *(SUPPLEMENTARY)* | `import javafx.scene.control.TextArea;` |

---

## 3. اختصارات NetBeans السحرية
- **Fix Imports:** اضغط `Ctrl + Shift + I` في NetBeans وسيقوم تلقائياً بجلب جميع الـ Imports المتبقية وإصلاحها.
- **تنبيه هام:** لو ظهرت لك خيارات في `Ctrl + Shift + I` لاختيار `Button` أو `Label`، اختر دائماً الحزمة التي تبدأ بـ **`javafx.scene.control`** ولا تختر `java.awt` إطلاقاً!
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/10-QUICK-REFERENCE">10-QUICK-REFERENCE</a> ⬅️ <b>دليل الاستيرادات الشامل (IMPORTS-MASTER)</b>
</div>

# الدليل الشامل للاستيرادات (Imports Master Guide)

جميع حزم الـ `import` التي يمكن أن تحتاجها في أي سؤال لـ JavaFX، مرتبة حسب الاستخدام لمنع أي خطأ تجميع (Red Lines) في الكود.

---

## 1. باقة الاستيرادات الجاهزة (All-in-One Master Imports)
انسخ هذا البلوك وضعه في أعلى ملفك لتغطية 99% من عناصر الكورس بضربة واحدة:

<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #38bdf8; font-weight: bold;">All-in-One Master Imports Bundle</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #0284c7; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy All Imports</button>
</div>

```java
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.event.ActionEvent;
```
</div>

---

## 2. جدول الاستيرادات التفصيلي لكل كلاس

| الكلاس المستخدم | حزمة الاستيراد الكاملة (Full Import) | المجلد التابع له |
|---|---|---|
| `Application` | `import javafx.application.Application;` | 📁 [**`01-UI-AND-STAGE`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/01-UI-AND-STAGE) |
| `Stage` | `import javafx.stage.Stage;` | 📁 [**`01-UI-AND-STAGE`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/01-UI-AND-STAGE) |
| `Scene` | `import javafx.scene.Scene;` | 📁 [**`01-UI-AND-STAGE`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/01-UI-AND-STAGE) |
| `Label` | `import javafx.scene.control.Label;` | 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS) |
| `TextField` | `import javafx.scene.control.TextField;` | 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS) |
| `PasswordField` | `import javafx.scene.control.PasswordField;` | 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS) |
| `Button` | `import javafx.scene.control.Button;` | 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS) |
| `RadioButton` | `import javafx.scene.control.RadioButton;` | 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS) |
| `ToggleGroup` | `import javafx.scene.control.ToggleGroup;` | 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS) |
| `CheckBox` | `import javafx.scene.control.CheckBox;` | 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS) |
| `DatePicker` | `import javafx.scene.control.DatePicker;` | 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS) |
| `Alert` | `import javafx.scene.control.Alert;` | 📁 [**`06-DIALOGS-AND-ALERTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/06-DIALOGS-AND-ALERTS) |
| `AlertType` | `import javafx.scene.control.Alert.AlertType;` | 📁 [**`06-DIALOGS-AND-ALERTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/06-DIALOGS-AND-ALERTS) |
| `GridPane` | `import javafx.scene.layout.GridPane;` | 📁 [**`04-LAYOUTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS) |
| `VBox` | `import javafx.scene.layout.VBox;` | 📁 [**`04-LAYOUTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS) |
| `FlowPane` | `import javafx.scene.layout.FlowPane;` | 📁 [**`04-LAYOUTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS) |
| `HBox` *(SUPPLEMENTARY)* | `import javafx.scene.layout.HBox;` | 📁 [**`04-LAYOUTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS) |
| `Pos` (Center, etc.) | `import javafx.geometry.Pos;` | 📁 [**`04-LAYOUTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS) |
| `Insets` (Padding) | `import javafx.geometry.Insets;` | 📁 [**`04-LAYOUTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS) |
| `ActionEvent` | `import javafx.event.ActionEvent;` | 📁 [**`03-EVENTS-AND-ACTIONS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/03-EVENTS-AND-ACTIONS) |

---

## 3. اختصارات NetBeans السحرية
- **Fix Imports:** اضغط `Ctrl + Shift + I` في NetBeans وسيقوم تلقائياً بجلب جميع الـ Imports المتبقية وإصلاحها.
- **تنبيه هام:** لو ظهرت لك خيارات في `Ctrl + Shift + I` لاختيار `Button` أو `Label`، اختر دائماً الحزمة التي تبدأ بـ **`javafx.scene.control`** ولا تختر `java.awt` إطلاقاً!

</div>

