# [Web] معماريّة وهيكلية مشروع الويب (Web Project Specification & Sitemap)

> **المشروع:** تصميم وبرمجة موقع ويب متكامل (HTML, CSS, JavaScript, PHP & MySQL)  
> **الموضوع الموحد:** TechZone - متجر أجهزة الحواسيب والعتاد المعتمد للطلبة والجامعات  
> **البيئة المعتمدة:** XAMPP / Apache / MySQL / المتصفحات القياسية  
> **المطابقة:** 100% متطابق مع الـ 11 متطلب المنصوص عليها في وثيقة المتطلبات الرسمية  

---

## [Table] 1. جدول التحقق من المتطلبات الـ 11 (Compliance Matrix)

| # | المتطلب الرسمي (Requirement) | مكان وطريقة التطبيق في المشروع | الحالة |
|---|---|---|---|
| **1** | **Multi-Page Architecture** (5 صفحات على الأقل مربوطة بروابط + العودة للرئيسية) | تم بناء 5 صفحات كاملة: `index.html`, `about.html`, `products.html`, `calculator.html`, `contact.html` مع روابط تبادلية للرئيسية في الهيدر والفوتر. | [OK] مكتمل |
| **2** | **Cohesive Subject** (موضوع موحد ومحدد) | موضوع متجر تكنولوجي موحد لطلبة الجامعة (TechZone) بكل التفاصيل والمواصفات الواقعية. | [OK] مكتمل |
| **3** | **HTML Anchors** (روابط داخلية تقفز لأقسام داخل نفس الصفحة) | مطبقة في صفحة `about.html` (`#story`, `#vision`, `#team`, `#values`) مع بار علوي للتنقل السريع. | [OK] مكتمل |
| **4** | **Media** (صور مدمجة ومنسقة بشكل صحيح) | دمج صور SVG مصممة خصيصاً في مجلد `images/` بجودة فائقة وبدون أي روابط خارجية معرضة للتلف. | [OK] مكتمل |
| **5** | **Tables & Div Elements** (استخدام الجداول والـ Divs معاً) | - الـ `<div>` في كل الصفحات (Cards, Flexbox, Hero).<br>- الـ `<table>` بجدول مقارنة تفصيلي (`colspan`, `rowspan`, `thead`, `tbody`) في صفحة `products.html` مطابق لشيت Lab 2. | [OK] مكتمل |
| **6** | **Home Page Date** (عرض التاريخ الحالي ديناميكياً) | كود JavaScript حي في صفحة `index.html` يقرأ تاريخ اليوم ويحدثه تلقائياً في الشارة العلوية. | [OK] مكتمل |
| **7** | **Per-Page CSS & JS** (ملفات CSS و JS مخصصة لكل صفحة وتعمل فعلياً) | - 5 ملفات CSS مستقلة (`home.css`, `about.css`, `products.css`, `calculator.css`, `contact.css`).<br>- 5 ملفات JS مستقلة وتؤدي وظائف حقيقية (ممنوع الملفات الوهمية). | [OK] مكتمل |
| **8** | **CSS Animations** (أنيميشن مخصص باستخدام `@keyframes`) | أنيميشن `@keyframes heroFadeIn` و `@keyframes pulseBadge` في الـ Hero، وترانزيشن للأزرار والكروت. | [OK] مكتمل |
| **9** | **CSS Navigation Menus** (قوائم تنقل CSS منسقة) | منيو ملاحة أفقي أنيق في `navbar.css` مع تأثيرات Hover وإبراز الصفحة النشطة (Active State). | [OK] مكتمل |
| **10** | **PHP & Database Connectivity** (ربط PHP بقاعدة بيانات علائقية MySQL) | - سكربت `db_connect.php` للاتصال.<br>- سكربت `submit_contact.php` لتخزين الفورم في جدول MySQL.<br>- صفحة `view_messages.php` لعرض السجلات المسجلة ديناميكياً. | [OK] مكتمل |
| **11** | **Live Web Hosting Ready** (جاهزية الرفع المباشر أونلاين) | تجهيز ملف `database.sql` ودليل تفصيلي خطوة بخطوة للرفع على استضافة مجانية (InfinityFree) في `05-FREE-HOSTING-DEPLOYMENT-GUIDE.md`. | [OK] مكتمل |

---

## [Sitemap] 2. خريطة الموقع وتدفق الصفحات (Site Architecture & Navigation Flow)

```mermaid
flowchart TD
    Index["[Home] Home Page (index.html)\n- Hero Animation\n- Dynamic Live Date\n- Hardware Highlights"]
    
    About["[About] About Us (pages/about.html)\n- Internal Page Anchors\n- Team Credentials\n- Interactive Alert Dialogs"]
    
    Products["[Hardware] Products & Specs (pages/products.html)\n- Category Filter JS\n- Div Cards Layout\n- Lab 2 HTML Comparison Table"]
    
    Calc["[Calculator] Price Calculator (pages/calculator.html)\n- Lab 6 Tiered Discounts\n- Dynamic Cost Breakdown\n- DOM Calculation JS"]
    
    Contact["[Contact] Contact & Inquiries (pages/contact.html)\n- Lab 3 Form Elements\n- Client-Side Validation JS\n- Submits to PHP Backend"]
    
    DB_Submit["[Backend] submit_contact.php\n- Sanitizes Input\n- Inserts into MySQL Table"]
    
    DB_View["[Table] view_messages.php\n- Executes SQL Query\n- Displays Table of Inquiries"]
    
    Index <--> About
    Index <--> Products
    Index <--> Calc
    Index <--> Contact
    
    About <--> Products
    About <--> Calc
    About <--> Contact
    
    Products <--> Calc
    Products <--> Contact
    
    Contact --> DB_Submit
    DB_Submit --> DB_View
    DB_View <--> Index
```
