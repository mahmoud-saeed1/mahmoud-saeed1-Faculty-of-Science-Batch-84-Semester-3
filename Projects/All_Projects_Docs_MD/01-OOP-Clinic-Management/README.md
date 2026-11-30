# 🏥 مشروع البرمجة كائنية التوجه - نظام إدارة العيادات (Clinic Management System)

> **المادة:** برمجة كائنية التوجه (Object-Oriented Programming - CS206)  
> **البيئة المعتمدة:** NetBeans 8.2 / JDK 8  
> **الدرجة الكاملة المستهدفة:** 20/20 + 2 درجات بونص  

---

## 📌 نبذة سريعة عن المشروع
مشروع أكاديمي متكامل يطبق كافة المفاهيم المشروحة في شيتات المعمل (شيت 1 إلى شيت 10) والصوت التوجيهي الخاص بالمعيد:
- **الوراثة (Inheritance):** كلاس `Doctor` وكلاس `Patient` يرثان من `Person`.
- **الـ Overloading والـ Overriding:** مشيدات متعددة، ودوال `calculateFee` عادية وبخصم، وإعادة تعريف `displayInfo()` و `toString()`.
- **العلاقات الثلاث الكبرى:**
  - **Association:** كلاس `Appointment` يربط الطبيب والمريض.
  - **Aggregation:** كلاس `Clinic` يجمع أطباء مستقلين.
  - **Composition:** كلاس `Patient` يحتوي سجله الطبي `MedicalRecord`.
- **خوارزميات يدوية بدون دوال جاهزة:**
  - **Linear Search:** بحث خطي عن المريض بالـ ID (شيت 2).
  - **Selection Sort:** ترتيب المرضى تصاعدياً حسب السن (شيت 3).
  - **Selection Sort:** ترتيب الأطباء تصاعدياً حسب سعر الكشف.
- **البونص (+2 درجات):** `abstract class Person` و `interface Payable`.

---

## 📂 هيكلية المشروع وكيفية الفتح
المشروع مبني كـ **NetBeans Project** رسمي جاهز للفتح الفوري:
1. افتح NetBeans 8.2 واختر `File -> Open Project`.
2. حدد مجلد `ClinicManagementSystem` (عليه أيقونة فنجان القهوة ☕).
3. اضغط **F6** للتشغيل الفوري.

---

## 📑 ملفات التوثيق المرفقة في مجلد `docs/`
1. [01-SYSTEM-ARCHITECTURE.md](docs/01-SYSTEM-ARCHITECTURE.md): المخطط المعماري وجدول توزيع الدرجات.
2. [02-SYNTAX-AND-CODE-WALKTHROUGH.md](docs/02-SYNTAX-AND-CODE-WALKTHROUGH.md): شرح السنتكس والأكواد سطر بسطر.
3. [03-VIVA-DEFENSE-PREPARATION.md](docs/03-VIVA-DEFENSE-PREPARATION.md): دليل أسئلة المناقشة والردود النموذجية (7 درجات).
4. [04-HOW-TO-RUN.md](docs/04-HOW-TO-RUN.md): دليل التشغيل خطوة بخطوة في NetBeans و VS Code.
5. [05-AUDIT-AND-VERIFICATION-REPORT.md](docs/05-AUDIT-AND-VERIFICATION-REPORT.md): تقرير الفحص والـ 13 اختبار الآلي.
