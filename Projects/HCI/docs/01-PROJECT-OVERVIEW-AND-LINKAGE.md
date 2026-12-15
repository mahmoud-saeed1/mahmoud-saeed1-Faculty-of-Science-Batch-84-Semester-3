# 01 - نظرة عامة على المشروع وإزاي كل حاجة مربوطة ببعض

## المشروع في سطرين
**Tayyarti** موقع حجز طيران بنعمله في مادة HCI. الفكرة إنه يحل المشاكل اللي لقيناها في أكبر 10 مواقع طيران في الـ Top 10 Review (ملف `hci.pptx`): رسوم مخفية، لغة عربي ناقصة، تحويل لمواقع تانية، وصعوبة في إيجاد أرخص يوم.

الفريق: Gehad Hussien Ezz، Habiba Mahmoud، Jana Tarek، Hager.

## السلسلة كاملة (ده أهم حاجة تفهموها)

```
Top 10 Review  ->  Survey  ->  Personas  ->  Card Sorting  ->  IA  ->  Sitemap  ->  Journey Map  ->  User Flow
(المشاكل)         (نتأكد منها)  (مين المستخدم)  (المحتوى)       (الهيكل)  (الصفحات)   (التجربة)         (الخطوات)
```

كل خطوة بتاخد من اللي قبلها. مفيش حاجة طالعة من الهوا.

## جدول الربط: مشكلة واحدة وراحت فين

| المشكلة (من Top 10) | سؤال الـ Survey | النتيجة (n = 43) | الـ Persona | الـ Journey Stage | الحل في Tayyarti |
|---|---|---|---|---|---|
| رسوم مخفية وextras جاهزة بالـ default (Wizz Air, Ryanair) | Q5 | 60.5% | Rawan و Mostafa | Stage 4: Extras and total price | السعر الكلي من أول صفحة، وفي extras مش متعلّم عليها حاجة |
| صعوبة إيجاد أرخص يوم (Southwest, easyJet, Aviasales) | Q5 و Q6 | 53.5% واجهوا المشكلة، و76.7% قيّموا الـ calendar بـ 4 أو 5 | Rawan | Stage 2: Compare dates | Flexible dates price calendar |
| Forms طويلة وإعادة كتابة البيانات (Aviasales) | Q5 و Q9 | 48.8% | Mostafa | Stage 3: Passenger details | Saved passengers وautofill |
| لغة عربي ناقصة أو مخفية (Southwest, American, Delta) | Q5 و Q8 | 41.9% واجهوا المشكلة، و76.7% بيفضلوا عربي أو switch | Rawan | Stage 1: Plan and search | AR / EN switch في الـ top bar |
| تحويل لموقع تاني (Aviasales, American) | Q5 | 32.6% | Rawan | Stage 3 | كل الحجز جوه Tayyarti |
| مفيش إشعارات بالتأخير (Wizz Air, Delta بيعملوها كويس) | Q5 و Q7 | 30.2% واجهوا المشكلة، و83.7% عايزين alerts | Mostafa | Stage 6: After booking | Alerts بالـ SMS والـ app |
| الدفع بيفشل ومحدش فاهم ليه | Q5 | 23.3% | Rawan | Stage 5: Payment | رسالة سبب واضحة، وretry، والمقعد محجوز 15 دقيقة |

## الأرقام الأساسية في الـ Survey
- عدد الردود: **43**، من 9 لـ 13 ديسمبر 2026.
- متوسط تقييم الـ price calendar: **4.12 من 5**.
- عايزين alerts (SMS أو app أو الاتنين): **83.7%**.
- بيفضلوا العربي أو موقع بـ switch سهل: **76.7%**.
- شايفين الحجز أونلاين مرهق (4 أو 5): **48.8%**، والمتوسط 3.37 من 5.
- المصدر: ملف `01_Survey/Survey_Responses.csv`، والتقرير `Survey_Summary_Report.html` و`.pdf`. الأرقام بتتحسب بالـ script `analyze_survey.py` من الـ CSV مباشرة.

## الـ Personas جاية منين
- **Rawan** (21، طالبة صيدلة): مبنية على مجموعة الـ Survey اللي سنها 18 لـ 22 وطلاب (n = 19).
- **Mostafa** (38، محاسب): مبني على مجموعة الناس اللي بتحجز لـ 3 ركاب أو أكتر (n = 15).
- الأرقام جنب كل persona في جدول الأدلة جوه الـ FigJam هي نفس أرقام الـ Survey.

## الملفات فين
- الـ FigJam: https://www.figma.com/board/OjDhLV05YxySWp0hZtSpC8
- الـ Survey: فولدر `01_Survey`.
- الـ User Flow كـ Mermaid: فولدر `06_User_Flow`.
- شرح كل task: `02-TASK-BY-TASK-EXPLANATION.md`.
- أسئلة الـ Viva: `03-VIVA-DEFENSE-PREPARATION.md`.
