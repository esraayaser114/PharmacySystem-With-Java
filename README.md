<div align="center">

<img src="https://readme-typing-svg.demolab.com?font=Cairo&weight=800&size=32&pause=900&color=2ECC71&center=true&vCenter=true&width=700&lines=%F0%9F%92%8A+%D9%86%D8%B8%D8%A7%D9%85+%D8%A5%D8%AF%D8%A7%D8%B1%D8%A9+%D8%A7%D9%84%D8%B5%D9%8A%D8%AF%D9%84%D9%8A%D8%A9;Pharmacy+Management+System;Java+%2B+Swing+%2B+JTable" alt="Pharmacy System" />

### نظام إدارة الصيدلية
برنامج بواجهة رسومية يساعد الصيدلي على تنظيم الأدوية ومتابعة المخزون والمبيعات، بدل التسجيل الورقي.

[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Swing](https://img.shields.io/badge/GUI-Java%20Swing-4B8BBE?style=for-the-badge&logo=java&logoColor=white)]()
[![OOP](https://img.shields.io/badge/OOP-Classes%20%26%20Objects-9B59B6?style=for-the-badge)]()
[![License](https://img.shields.io/badge/License-MIT-2ECC71?style=for-the-badge)]()

</div>

---

## 📸 شكل البرنامج

<div align="center">
  <img src="images/screenshot.png" alt="Pharmacy System Screenshot" width="820">
</div>

---

## ✨ المميزات

| الوظيفة | الوصف |
|:---:|:---|
| ➕ **إضافة دواء** | تسجيل الاسم والسعر والكمية وتاريخ الانتهاء |
| ✏️ **تعديل** | اختيار الدواء من الجدول وتعديل بياناته |
| 🗑️ **حذف** | حذف الدواء مع رسالة تأكيد قبل الحذف |
| 🔍 **بحث** | البحث بالاسم وتحديد الصف المطابق تلقائياً |
| 💰 **بيع** | خصم وحدة من المخزون، ومنع البيع لو الكمية صفر |
| 💾 **حفظ تلقائي** | كل تعديل بيتحفظ في ملف `medicines.txt` ويرجع تاني عند التشغيل |

---

## 🧠 كيف يعمل البرنامج

```text
المستخدم يضغط زر
        ↓
دالة (addMedicine / editMedicine / deleteMedicine / searchMedicine / sellMedicine)
        ↓
تعديل في الـ DefaultTableModel
        ↓
الجدول (JTable) بيتحدث تلقائياً
        ↓
saveToFile()  →  medicines.txt
```

الفكرة الأساسية: **الواجهة لا تخزّن البيانات بنفسها**، البيانات كلها في الـ `model`، والجدول مجرد عرض له.

---

## 🚀 التشغيل

```bash
# 1) تجميع الكود
javac -encoding UTF-8 PharmacySystem.java

# 2) تشغيل البرنامج
java PharmacySystem
```

> لو ظهرت رسالة إن الملف مش موجود، تأكد إنك واقف في نفس الفولدر اللي فيه `PharmacySystem.java`.

---

## 📁 ملفات المشروع

```text
PharmacySystem/
├── PharmacySystem.java     ← كل الكود في ملف واحد
├── medicines.txt           ← بيتعمل تلقائياً عند أول حفظ
├── README.md               ← الملف ده
└── images/
    ├── screenshot.png      ← صورة البرنامج
    └── demo.mp4            ← فيديو قصير للبرنامج
```

---

## 🎯 نقاط الشرح أمام الدكتور

1. البرنامج مبني على **OOP**: الكلاس `PharmacySystem` بيورث `JFrame`، وكل دالة مسؤولة عن وظيفة واحدة.
2. استخدام **JTable + DefaultTableModel** لعرض البيانات وتحديثها.
3. استخدام **Event Handling** عن طريق `ActionListener` لكل زر.
4. **التحقق من صحة البيانات** (Validation) قبل الإضافة والتعديل.
5. **حفظ دائم** للبيانات في ملف نصي بترميز UTF-8.

---

<div align="center">

**إعداد:** Esraa Yaser
**المادة:** Java Practical Project

⭐ لو المشروع عجبك، سيب نجمة على الريبو

</div>
