# أكواد الشاشة والنافذة (Stage and Scene Snippets)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لإنشاء وتشغيل نافذة تطبيق JavaFX، وضبط الأبعاد والعناوين وإظهار الواجهة على الشاشة.

---

### [UI-APP-01] الهيكل الأساسي الكامل لكلاس التطبيق
**Classification:** `STANDALONE`

**Purpose:**
إنشاء الهيكل الأساسي لأي تطبيق JavaFX من البداية، بما يشمل وراثة كلاس `Application`، وتعريف دالة `start`، ودالة `main` مع استدعاء `launch`.

**When to use:**
في بداية أي سؤال بالامتحان إذا طلب منك إنشاء مشروع جديد أو كتابة الكود كاملاً في ملف واحد.

**Required Imports:**
```java
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
```

**Prerequisites:**
إنشاء ملف كلاس في مشروع NetBeans بنفس اسم الكلاس.

**Code:**
```java
package myexam; // غير اسم الباكدج حسب مشروعك في الامتحان

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;

public class MyExamApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. أول حاجة: هنا بتعرف الـ Layout الرئيسي (مثلاً GridPane)
        GridPane root = new GridPane();

        // 2. بعدها: هنا بتعرف عناصر الشاشة وتضيفها للـ root

        // 3. وبعدين: هنا بتجهز المشهد وتحدد أبعاد النافذة
        Scene scene = new Scene(root, 700, 500); // العرض والارتفاع

        // 4. وآخر حاجة: بتضبط عنوان النافذة وتعرضها
        primaryStage.setTitle("Exam Window"); // غير العنوان المطلوب
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args); // تشغيل التطبيق
    }
}
```

**What to Customize:**
- `package myexam;`: غيرها لاسم حزمة مشروعك الفعلي أو احذفها لو في الـ default package.
- `MyExamApp`: غير اسم الكلاس ليطابق اسم الملف في NetBeans.
- `700, 500`: غير العرض والارتفاع حسب المطلوب بالسؤال.
- `"Exam Window"`: غير عنوان النافذة.

**Where to Place It:**
في ملف `.java` مستقل.

**How to Integrate It:**
أضف عناصر التحكم من `02-CONTROLS` وربط الأحداث من `03-EVENTS-AND-ACTIONS` داخل دالة `start`.

**Common Mistakes:**
- نسيان عمل `extends Application` مما يمنع الدالة من العمل.
- عدم كتابة دالة `main` واستدعاء `launch(args)`.
- تسمية الكلاس باسم مختلف عن اسم ملف الجافا.

**Related Snippets:**
- `[UI-STAGE-01]`: `01-UI-AND-STAGE/StageAndSceneSnippets.md`
- `[LAY-GRID-01]`: `04-LAYOUTS/GridPaneSnippets.md`

---

### [UI-STAGE-01] ضبط خصائص المسرح والمشهد والعرض
**Classification:** `CONFIGURATION`

**Purpose:**
ربط الحاوية (Root Layout) بالمشهد (Scene) وضبط أبعاد النافذة وعنوانها وعرضها.

**When to use:**
في نهاية دالة `start(Stage primaryStage)` بعد الانتهاء من رص العناصر.

**Required Imports:**
```java
import javafx.stage.Stage;
import javafx.scene.Scene;
```

**Prerequisites:**
وجود حاوية رئيسية جاهزة (مثل `gridpane` أو `flow` أو `vbox`).

**Code:**
```java
// تجهيز المشهد بحجم محدد وربطه بالحاوية
Scene scene = new Scene(rootLayout, 800, 600); // ضع الحاوية الخاصة بك هنا مكان rootLayout

// ضبط عنوان النافذة والمشهد
primaryStage.setTitle("Application Title"); // اكتب عنوان النافذة المطلوب في السؤال
primaryStage.setScene(scene);

// إظهار النافذة على الشاشة
primaryStage.show(); // سطر إجباري عشان الشاشة تظهر
```

**What to Customize:**
- `rootLayout`: استبدله باسم الحاوية التي وضعت فيها عناصرك (مثلاً `gridpane` أو `flow`).
- `800, 600`: العرض والارتفاع بالبكسل.
- `"Application Title"`: النص الظاهر في شريط النافذة بالأعلى.

**Where to Place It:**
في نهاية دالة `start(Stage primaryStage)`.

**How to Integrate It:**
توضع بعد الانتهاء من تجهيز الحاوية وإضافة العناصر والأحداث إليها.

**Common Mistakes:**
- نسيان استدعاء `primaryStage.show()` (البرنامج سيرن ولكن الشاشة لن تظهر إطلاقاً!).
- كتابة `primaryStage.setScene(scene)` قبل إنشاء كائن `scene`.

**Related Snippets:**
- `[UI-APP-01]`: `01-UI-AND-STAGE/StageAndSceneSnippets.md`
- `[LAY-GRID-01]`: `04-LAYOUTS/GridPaneSnippets.md`
<div dir="rtl" style="direction: rtl; text-align: right; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;">

<div style="background: #e2e8f0; padding: 10px 15px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border: 1px solid #cbd5e1;">
📍 <b>أنت هنا:</b> 🏠 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/00-START-HERE/README.md">الرئيسية</a> ⬅️ 📁 <a href="file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/01-UI-AND-STAGE">01-UI-AND-STAGE</a> ⬅️ <b>أكواد الشاشة والنافذة (StageAndSceneSnippets)</b>
</div>

# أكواد الشاشة والنافذة (Stage and Scene Snippets)

يحتوي هذا الملف على الأكواد المرجعية الجاهزة لإنشاء وتشغيل نافذة تطبيق JavaFX، وضبط الأبعاد والعناوين وإظهار الواجهة على الشاشة.

---

### [UI-APP-01] الهيكل الأساسي الكامل لكلاس التطبيق
<span style="background: #2563eb; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">STANDALONE</span>

**الغرض منه (Purpose):**
إنشاء الهيكل الأساسي لأي تطبيق JavaFX من البداية، بما يشمل وراثة كلاس `Application`، وتعريف دالة `start`، ودالة `main` مع استدعاء `launch`.

**متى تستخدمه (When to use):**
في بداية أي سؤال بالامتحان إذا طلب منك إنشاء مشروع جديد أو كتابة الكود كاملاً في ملف واحد.

**الاستيرادات المطلوبة (Required Imports):**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 10px 0;">
<div style="background: #2d3748; color: #e2e8f0; padding: 5px 10px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 12px; display: flex; justify-content: space-between; align-items: center;">
<span>Imports for [UI-APP-01]</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #4a5568; color: white; border: none; padding: 2px 8px; border-radius: 4px; cursor: pointer; font-size: 11px;">📋 Copy</button>
</div>

```java
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
```
</div>

**الكود الجاهز (Code):**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #38bdf8; font-weight: bold;">[UI-APP-01] JavaFX Application Class Template</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #0284c7; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
package myexam; // غير اسم الباكدج حسب مشروعك في الامتحان

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;

public class MyExamApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. أول حاجة: هنا بتعرف الـ Layout الرئيسي (مثلاً GridPane)
        GridPane root = new GridPane();

        // 2. بعدها: هنا بتعرف عناصر الشاشة وتضيفها للـ root

        // 3. وبعدين: هنا بتجهز المشهد وتحدد أبعاد النافذة
        Scene scene = new Scene(root, 700, 500); // العرض والارتفاع

        // 4. وآخر حاجة: بتضبط عنوان النافذة وتعرضها
        primaryStage.setTitle("Exam Window"); // غير العنوان المطلوب
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args); // تشغيل التطبيق
    }
}
```
</div>

**ماذا تعدل في الكود (What to Customize):**
- `package myexam;`: غيرها لاسم حزمة مشروعك الفعلي أو احذفها لو في الـ default package.
- `MyExamApp`: غير اسم الكلاس ليطابق اسم الملف في NetBeans.
- `700, 500`: غير العرض والارتفاع حسب المطلوب بالسؤال.
- `"Exam Window"`: غير عنوان النافذة.

**المجلدات ذات الصلة:** 📁 [**`04-LAYOUTS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/04-LAYOUTS) | 📁 [**`02-CONTROLS`**](file:///E:/GoGo/FX_Exam/JavaFX-Exam-Toolkit/02-CONTROLS)

---

### [UI-STAGE-01] ضبط خصائص المسرح والمشهد والعرض
<span style="background: #059669; color: white; padding: 3px 10px; border-radius: 5px; font-size: 12px; font-weight: bold;">CONFIGURATION</span>

**الغرض منه (Purpose):**
ربط الحاوية (Root Layout) بالمشهد (Scene) وضبط أبعاد النافذة وعنوانها وإظهارها للمستخدم.

**الكود الجاهز (Code):**
<div dir="ltr" style="direction: ltr; text-align: left; margin: 15px 0;">
<div style="background: #1e293b; color: #94a3b8; padding: 6px 12px; border-top-left-radius: 6px; border-top-right-radius: 6px; font-family: Consolas, monospace; font-size: 13px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #334155;">
<span style="color: #34d399; font-weight: bold;">[UI-STAGE-01] Scene & Stage Display</span>
<button onclick="navigator.clipboard.writeText(this.parentElement.nextElementSibling.innerText)" style="background: #059669; color: white; border: none; padding: 4px 12px; border-radius: 4px; cursor: pointer; font-size: 12px; font-weight: bold;">📋 Copy Code</button>
</div>

```java
// تجهيز المشهد بحجم محدد وربطه بالحاوية
Scene scene = new Scene(rootLayout, 800, 600); // ضع الحاوية الخاصة بك هنا مكان rootLayout

// ضبط عنوان النافذة والمشهد
primaryStage.setTitle("Application Title"); // اكتب عنوان النافذة المطلوب في السؤال
primaryStage.setScene(scene);

// إظهار النافذة على الشاشة (سطر إجباري لظهور النافذة)
primaryStage.show();
```
</div>

**تنبيه هام:** نسيان `primaryStage.show();` يؤدي لتشغيل البرنامج في الخلفية بدون ظهور أي نافذة!

</div>

