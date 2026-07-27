# Digital Clock - Multi Time Zone App

تطبيق ساعة رقمية حديثة تعرض الوقت الحالي في مناطق زمنية مختلفة حول العالم.

## الميزات ✨

- ⏰ عرض الوقت الحالي في 6 مناطق زمنية مختلفة
- 🎨 واجهة مستخدم حديثة وجميلة باستخدام Jetpack Compose
- 🌍 دعم المناطق الزمنية العالمية (نيويورك، لندن، دبي، طوكيو، سيدني، ساو باولو)
- ⚡ تحديث فوري كل ثانية
- 🌙 تصميم Dark Mode

## المناطق الزمنية المدعومة

1. **New York** (America/New_York) - أحمر
2. **London** (Europe/London) - أزرق فيروزي
3. **Dubai** (Asia/Dubai) - أصفر
4. **Tokyo** (Asia/Tokyo) - أخضر فاتح
5. **Sydney** (Australia/Sydney) - وردي
6. **São Paulo** (America/Sao_Paulo) - بنفسجي

## المتطلبات

- Android SDK 24 أو أعلى
- Kotlin 1.9+
- Android Studio Giraffe أو أعلى

## الاعتماديات الرئيسية

```kotlin
- Jetpack Compose UI
- Material Design 3
- Android Lifecycle
- Kotlin Coroutines
```

## البنية المعمارية

```
app/src/main/
├── kotlin/com/example/uiapp/
│   ├── MainActivity.kt
│   └── ui/
│       ├── screens/
│       │   └── DigitalClockScreen.kt
│       └── theme/
│           ├── Theme.kt
│           └── Type.kt
└── res/
    └── values/
        └── strings.xml
```

## كيفية التشغيل

1. استنسخ المستودع
2. افتحه في Android Studio
3. انقر على "Run 'app'"
4. اختر جهاز محاكاة أو جهاز حقيقي

## الكود الرئيسي

الساعة الرقمية تستخدم:
- `LaunchedEffect` لتحديث الوقت كل ثانية
- `ZoneId` للتعامل مع المناطق الزمنية المختلفة
- `DateTimeFormatter` لتنسيق الوقت والتاريخ
- `Composable` functions لبناء الواجهة

## التطوير المستقبلي

- [ ] إضافة خيار تخصيص المناطق الزمنية
- [ ] إضافة نبضات صوتية في ساعات معينة
- [ ] دعم الساعة التناظرية
- [ ] حفظ التفاصيلات

## الترخيص

هذا المشروع مفتوح المصدر ومتاح بموجب ترخيص MIT.