# 02 - شرح الـ 6 tasks واحدة واحدة

كل واحد فينا لازم يقدر يشرح أي task في 30 ثانية. الشرح هنا بالعربي، والمصطلحات بالإنجليزي زي ما هي.

---

## 1) User Persona

**هو إيه؟** شخصية متخيلة بتمثل مجموعة حقيقية من المستخدمين. بنكتب فيها: Goals (عايز إيه)، Needs (محتاج إيه عشان يوصل)، Behaviors (بيعمل إيه فعلاً)، Pain points (إيه اللي بيضايقه).

**عملنا إيه؟** شخصيتين:
- **Rawan Saad El-Din** (21، طالبة صيدلة): Primary persona. بتدوّر على أرخص تذكرة وعايزة السعر الحقيقي من الأول وبالعربي.
- **Mostafa Kandil** (38، محاسب): Secondary persona. بيحجز لـ 4 ركاب وزهقان من إعادة كتابة البيانات.

**الدليل:** تحت كل persona جدول فيه: الـ pain point، وفين لقيناه في الـ Top 10، وأنهي سؤال في الـ Survey، والنسبة. مثلاً: "رسوم في آخر خطوة" = Wizz Air وRyanair = Q5 = 52.6% من مجموعة Rawan.

**جملة الشرح:** "الـ personas مش اختراع. كل pain point ليه موقع اتشاف فيه في الـ Top 10 ونسبة في الـ Survey."

---

## 2) Card Sorting

**هو إيه؟** طريقة بنعرف بيها المستخدم متوقع يلاقي كل حاجة تحت أي عنوان. بنديله كروت (كل كارت = feature أو صفحة) ويجمعها في مجموعات.

**عملنا إيه؟** 28 كارت في 7 مجموعات: Book a Flight (8) وManage My Trip (5) وFlight Info and Alerts (4) وExplore and Offers (3) وMy Account (4) وHelp and Policies (3) وAlways visible (1).

**نوعه:** Open card sort (المشارك بيسمّي المجموعات بنفسه). جربناه مع 5 مشاركين، وفي الـ FigJam جدول Agreement: كام واحد حط الكروت في نفس المجموعة.

**القرارات اللي طلعت منه:**
- Seat وBaggage وMeals جوه Book a Flight كخطوات اختيارية.
- Price alerts مع Flight Info مش مع Book.
- الـ Language switch مش محتوى، هو في الـ top bar.

**جملة الشرح:** "الـ Card Sorting بيحدد الـ labels والمجموعات، وده الأساس اللي اتبنى عليه الـ IA."

---

## 3) Information Architecture (IA)

**هو إيه؟** تنظيم المحتوى: الأقسام الرئيسية، ترتيب أهميتها، وأسماءها، وإزاي المستخدم يتنقل.

**عملنا إيه؟**
- **4 أنواع navigation:** Global (الـ top bar)، Utility (اللغة والعملة والـ login)، Local (خطوات الحجز)، Footer.
- **جدول Content hierarchy:** كل section على أنهي سؤال بيجاوب المستخدم، وأولويته (Primary أو Secondary أو Utility).
- **IA principles:** تنظيم على أساس المهام (Book، Manage)، labels بسيطة، الوصول لأي صفحة في 3 clicks أو أقل.

**جملة الشرح:** "الـ IA بيقول إيه الأقسام وإيه أهم قسم. أما الـ Sitemap فبيرسم الصفحات نفسها."

---

## 4) Sitemap

**هو إيه؟** شجرة بكل صفحات الموقع والعلاقة بينها.

**عملنا إيه؟** Home (0.0) ← 6 Parent pages (1.0 لـ 6.0) ← 28 Child pages (1.1، 1.2 ...).
- **Parent page:** قسم رئيسي في الـ top bar، زي 1.0 Book a Flight.
- **Child page:** صفحة جواه، زي 1.3 Passenger details.
- صفحات الحجز من 1.1 لـ 1.7 مرتبة بنفس ترتيب خطوات المستخدم.

**جملة الشرح:** "الـ Parent هو القسم، والـ Child هو الصفحة اللي جواه. الترقيم بيوضح العلاقة."

---

## 5) User Journey Map

**هو إيه؟** رحلة المستخدم كاملة مع الموقع: بيعمل إيه، بيفكر في إيه، حاسس بإيه، وفين بيتضايق.

**عملنا إيه؟** رحلة Rawan وهي بتحجز Cairo لـ Jeddah في 6 stages: Plan and search، Compare dates، Passenger details، Extras and total price، Payment، After booking.
- لكل stage: User actions وThoughts وEmotion وPain points وOpportunities.
- **Emotion curve:** بتبدأ Hopeful وتنزل لأقل نقطة Frustrated في Stage 4 (الرسوم المخفية) وبعدين Worried في الدفع، وترجع Relieved بعد الحجز.

**جملة الشرح:** "أسوأ نقطة في الرحلة هي الرسوم المخفية. عشان كده في Tayyarti السعر الكلي ظاهر من أول صفحة."

---

## 6) User Flow

**هو إيه؟** الخطوات اللي بيعملها المستخدم عشان يخلّص مهمة، بما فيها القرارات والبدائل والنتايج المختلفة.

**عملنا إيه؟** Flow اتنين:
- **Flow A (Book a flight):** فيه قرارات (Decision diamonds): Flexible dates؟ وAny flights found؟ وLogged in؟ وPayment accepted؟ وRetry within the 15 minute hold؟ والنتايج: booking complete، أو hold expired.
- **Flow B (Manage booking):** Booking found؟ وبعدين Change أو Cancel أو Check-in، وكل واحد له نتيجته.

**جملة الشرح:** "الـ User Flow بيجاوب: لو حصل كذا يحصل إيه؟ فيه مسارات بديلة زي فشل الدفع وretry."
