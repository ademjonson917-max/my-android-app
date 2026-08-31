MyReminderApp - Android 11 offline Reminder

مواصفات:
- مكتوب بـ Kotlin
- targetSdk = 30 (Android 11)
- تخزين محلي عبر Room
- جدولة تذكيرات باستخدام AlarmManager + BroadcastReceiver
- يعمل بدون اتصال إنترنت

تشغيل محلي:
1) افتح المشروع في Android Studio (استورد المجلد root الذي يحتوي settings.gradle).
2) تأكد أن لديك SDK 30 مثبت.
3) Build -> Make Project.
4) لتشغيل على جهاز أو محاكي: Run.

بناء APK:
- Debug APK:
  ./gradlew assembleDebug
  الناتج: app/build/outputs/apk/debug/app-debug.apk

- Release APK (مطلوب keystore):
  ./gradlew assembleRelease
  ثم قم بتوقيع الـ APK باستخدام keystore (أو عدّل signingConfig في app/build.gradle).

ملاحظات:
- الإشعارات لا تتطلب إذن على Android 11. إذا استهدفت Android 13 أو أعلى فستحتاج لطلب POST_NOTIFICATIONS.
- هذا مشروع مبسط كنقطة بداية؛ يمكن إضافة تعديل التذكير، تكرار، تصدير/استيراد، واجهة أفضل، وإدارة البطارية (WorkManager) حسب الحاجة.
