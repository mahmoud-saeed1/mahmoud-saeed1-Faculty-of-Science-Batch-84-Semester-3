# 🌐 مشروع تطوير الويب المتكامل - متجر الأجهزة (TechZone Store)

> **المادة:** تطوير تطبيقات الويب (Web Development)  
> **التقنيات الأساسية:** HTML5, CSS3, JavaScript, PHP, MySQL  
> **المطابقة:** 100% متطابق مع المتطلبات الـ 11 الرسمية وشيتات المعمل (Lab 1 إلى Lab 6)  

---

## 🗂️ هيكلية المجلد (Directory Structure)

```text
Web/
│
├── 📁 TechZone_Store/                  <-- المجلد الرئيسي لكود الموقع بالكامل
│   ├── 📄 index.html                   <-- الصفحة الرئيسية (Home Page)
│   ├── 📁 pages/                       <-- الصفحات الأربع الفرعية
│   │   ├── about.html                  (صفحة من نحن وفريق العمل والجداول المتقدمة)
│   │   ├── products.html               (صفحة المنتجات وأسعارها)
│   │   ├── calculator.html             (صفحة حاسبة الأسعار والخصومات التفاعلية)
│   │   └── contact.html                (صفحة تواصل معنا ونموذج إرسال الرسائل)
│   ├── 📁 css/                         <-- ملفات التنسيق المنفصلة (CSS3 + Animations)
│   ├── 📁 js/                          <-- ملفات الجافاسكريبت التفاعلية (Pure Vanilla JS)
│   ├── 📁 images/                      <-- الصور وأيقونات الـ SVG المخصصة
│   │   └── 📁 icons/                   (12 أيقونة SVG متجهة بديلة للإيموجيز)
│   ├── 📁 php/                         <-- كود الربط بالباك إند وقاعدة البيانات
│   │   ├── db_connect.php              (الاتصال الآمن بقاعدة البيانات)
│   │   ├── submit_contact.php          (معالجة وإدخال الرسائل)
│   │   └── view_messages.php           (لوحة استعراض الرسائل المستلمة)
│   └── 📄 database.sql                 <-- سكريبت إنشاء جدول قاعدة بيانات MySQL
│
├── 📁 docs/                            <-- ملفات التوثيق الأكاديمي بصيغة Markdown
│   ├── 01-PROJECT-OVERVIEW-AND-SITEMAP.md
│   ├── 02-SYNTAX-AND-CODE-WALKTHROUGH.md
│   ├── 03-DATABASE-AND-BACKEND-EXPLANATION.md
│   ├── 04-VIVA-DEFENSE-PREPARATION.md
│   ├── 05-FREE-HOSTING-DEPLOYMENT-GUIDE.md
│   └── 06-AUDIT-AND-VERIFICATION-REPORT.md
│
├── 📁 pdf/                             <-- ملفات التوثيق بصيغة PDF عالية الدقة
│   ├── 00-WEB-COMPLETE-GUIDE.pdf       <-- الكتاب الشامل الموحد المدمج (17 صفحة)
│   ├── 01-PROJECT-OVERVIEW-AND-SITEMAP.pdf
│   ├── 02-SYNTAX-AND-CODE-WALKTHROUGH.pdf
│   ├── 03-DATABASE-AND-BACKEND-EXPLANATION.pdf
│   ├── 04-VIVA-DEFENSE-PREPARATION.pdf
│   ├── 05-FREE-HOSTING-DEPLOYMENT-GUIDE.pdf
│   ├── 06-AUDIT-AND-VERIFICATION-REPORT.pdf
│   └── README.pdf
│
├── 📁 Project_Details/                 <-- متطلبات مشروع الويب الرسمية وشيتات المعمل
└── 📄 README.md                        <-- هذا الدليل
```

---

## 📌 نبذة سريعة عن مميزات المشروع
موقع ويب تفاعلي متكامل لمتجر حواسيب وعتاد تكنولوجي لطلبة الجامعة، مبني بـ Pure Vanilla Web Technologies وخالٍ تماماً من أي مكتبات خارجية معقدة:
- **5 صفحات متصلة:** (`index.html`, `about.html`, `products.html`, `calculator.html`, `contact.html`) مع أزرار وروابط عودة للرئيسية.
- **عناصر HTML المتقدمة:** جداول مقارنة بـ `colspan` و `rowspan` (شيت Lab 2)، ونماذج تفاعلية بـ Radio Buttons و Dropdowns (شيت Lab 3)، وروابط داخلية Anchors.
- **ملفات CSS و JS مخصصة لكل صفحة:** 5 ملفات CSS و 5 ملفات JS نشطة وتؤدي وظائف حقيقية (شيت Lab 6).
- **التاريخ الحي:** تحديث تاريخ اليوم تلقائياً عبر كائن JavaScript Date.
- **آلة حساب الأسعار والخصومات:** تطبيق مباشر لخصومات الأجهزة المتدرجة (10%, 15%, 20%) حسب Lab 6 مسألة 22.
- **الربط بقاعدة بيانات MySQL:** إرسال واستقبال بيانات الاستفسارات وحفظها في جدول `contact_messages` عبر PHP إجرائي آمن.
- **أيقونات SVG أصلية:** تم استبدال جميع الإيموجيز بأيقونات متجهة عالية الدقة وجميع مسارات الصور سليمة 100%.

---

## 💻 كيفية التشغيل والمعاينة
### الطريقة الأولى: التشغيل السريع المباشر (Frontend)
1. ادخل إلى مجلد `TechZone_Store`.
2. انقر نقراً مزدوجاً على ملف `index.html` ليفتح في أي متصفح (Chrome, Edge, Firefox).
3. يمكنك التنقل بين كل الصفحات وتجربة الحاسبة والأنيميشن والتفاعل بالكامل.

### الطريقة الثانية: تشغيل الباك إند وقاعدة البيانات (Full Stack عبر XAMPP)
1. افتح برنامج **XAMPP Control Panel** وشغل خدمة **Apache** وخدمة **MySQL**.
2. انسخ مجلد `TechZone_Store` وضعه داخل مسار `htdocs` في XAMPP (عادة `C:\xampp\htdocs\TechZone_Store`).
3. افتح المتصفح وتوجه إلى `http://localhost/phpmyadmin`.
4. أنشئ قاعدة بيانات جديدة باسم `techzone_db` واستورد بداخلها ملف `database.sql`.
5. افتح الموقع عبر الرابط:
   ```text
   http://localhost/TechZone_Store/index.html
   ```
6. عند ملء نموذج صفحة "تواصل معنا"، سيتم حفظ البيانات بنجاح في قاعدة البيانات ويمكنك استعراض الرسائل عبر:
   ```text
   http://localhost/TechZone_Store/php/view_messages.php
   ```

---

## 📑 ملفات التوثيق المرفقة (Markdown و PDF)

| الموضوع | ملف الـ Markdown | ملف الـ PDF |
| :--- | :--- | :--- |
| **الكتاب الموحد الشامل (All-in-One)** | — | [00-WEB-COMPLETE-GUIDE.pdf](pdf/00-WEB-COMPLETE-GUIDE.pdf) |
| **جدول المتطلبات الـ 11 وخريطة التدفق** | [01-PROJECT-OVERVIEW-AND-SITEMAP.md](docs/01-PROJECT-OVERVIEW-AND-SITEMAP.md) | [01-PROJECT-OVERVIEW-AND-SITEMAP.pdf](pdf/01-PROJECT-OVERVIEW-AND-SITEMAP.pdf) |
| **شرح كود HTML/CSS/JS/PHP سطر بسطر** | [02-SYNTAX-AND-CODE-WALKTHROUGH.md](docs/02-SYNTAX-AND-CODE-WALKTHROUGH.md) | [02-SYNTAX-AND-CODE-WALKTHROUGH.pdf](pdf/02-SYNTAX-AND-CODE-WALKTHROUGH.pdf) |
| **تصميم جدول MySQL ودورة حياة البيانات** | [03-DATABASE-AND-BACKEND-EXPLANATION.md](docs/03-DATABASE-AND-BACKEND-EXPLANATION.md) | [03-DATABASE-AND-BACKEND-EXPLANATION.pdf](pdf/03-DATABASE-AND-BACKEND-EXPLANATION.pdf) |
| **أهم 7 أسئلة متوقعة في المناقشة** | [04-VIVA-DEFENSE-PREPARATION.md](docs/04-VIVA-DEFENSE-PREPARATION.md) | [04-VIVA-DEFENSE-PREPARATION.pdf](pdf/04-VIVA-DEFENSE-PREPARATION.pdf) |
| **دليل الرفع على استضافة InfinityFree المجانية** | [05-FREE-HOSTING-DEPLOYMENT-GUIDE.md](docs/05-FREE-HOSTING-DEPLOYMENT-GUIDE.md) | [05-FREE-HOSTING-DEPLOYMENT-GUIDE.pdf](pdf/05-FREE-HOSTING-DEPLOYMENT-GUIDE.pdf) |
| **تقرير الفحص والاختبارات الآلية** | [06-AUDIT-AND-VERIFICATION-REPORT.md](docs/06-AUDIT-AND-VERIFICATION-REPORT.md) | [06-AUDIT-AND-VERIFICATION-REPORT.pdf](pdf/06-AUDIT-AND-VERIFICATION-REPORT.pdf) |
| **ملخص المشروع** | [README.md](README.md) | [README.pdf](pdf/README.pdf) |
