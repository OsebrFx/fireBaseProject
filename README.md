# 🔥 Firebase Cloud Messaging - تطبيق Android بـ Kotlin

تطبيق Android كامل بـ Kotlin كيستعمل Firebase Cloud Messaging (FCM) باش يستقبل الإشعارات Push Notifications.

## 📱 شنو فيه التطبيق؟

التطبيق فيه:
- ✅ استقبال الإشعارات من Firebase
- ✅ جلب FCM Token ديال الجهاز
- ✅ الاشتراك فـ Topics (مواضيع)
- ✅ عرض الإشعارات مع الصوت و الأيقونة
- ✅ دعم Android 7.0+ (API 24)
- ✅ دعم كامل للـ Android 13+ Notification Permissions

## 🏗️ بنية المشروع (Structure)

```
fireBaseProject/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/firebaseproject/
│   │       │   ├── MainActivity.kt                    // الصفحة الرئيسية
│   │       │   └── MyFirebaseMessagingService.kt      // Service للإشعارات
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   └── activity_main.xml              // Layout الرئيسي
│   │       │   ├── values/
│   │       │   │   ├── strings.xml                    // النصوص
│   │       │   │   ├── colors.xml                     // الألوان
│   │       │   │   └── themes.xml                     // الثيم
│   │       │   ├── drawable/
│   │       │   │   ├── ic_notification.xml            // أيقونة الإشعار
│   │       │   │   └── ic_launcher_foreground.xml     // أيقونة التطبيق
│   │       │   └── mipmap-anydpi-v26/
│   │       │       ├── ic_launcher.xml
│   │       │       └── ic_launcher_round.xml
│   │       └── AndroidManifest.xml                    // Manifest مع Permissions
│   ├── build.gradle.kts                               // Dependencies ديال App
│   ├── google-services.json                           // ⚠️ خاصك تحملو من Firebase!
│   └── google-services.json.template                  // Template للإرشاد
├── build.gradle.kts                                   // Root build config
├── settings.gradle.kts                                // Settings
├── gradle.properties                                  // Properties
├── README.md                                          // هاد الملف
└── SETUP_GUIDE.md                                     // دليل الإعداد المفصل
```

## 🚀 كيفاش تبدا (Quick Start)

### 1️⃣ إنشاء مشروع Firebase

1. مشي لـ [Firebase Console](https://console.firebase.google.com/)
2. كليكي على "Add project" أو "إضافة مشروع"
3. سمي المشروع ديالك (مثلا: "My FCM App")
4. كمل الخطوات حتى يتم إنشاء المشروع

### 2️⃣ إضافة تطبيق Android للمشروع

1. من Firebase Console، كليكي على أيقونة Android
2. Package name: `com.example.firebaseproject`
3. App nickname (اختياري): "Firebase Project"
4. SHA-1 (اختياري للتجربة، ولكن لازم للـ Google Sign-In)
5. كليكي "Register app"

### 3️⃣ تحميل google-services.json

1. من Firebase Console، نزل الملف `google-services.json`
2. حط الملف فـ: `app/google-services.json`

⚠️ **مهم جدا**: بلا هاد الملف التطبيق ما غاديش يخدم!

### 4️⃣ تفعيل Firebase Cloud Messaging

1. من Firebase Console، مشي لـ "Build" > "Cloud Messaging"
2. الـ FCM API خاصها تكون مفعلة (enabled)
3. إلا كانت معطلة، فعلها

### 5️⃣ بناء المشروع

```bash
# إلا عندك Android Studio
# فتح المشروع فـ Android Studio
# كليكي Build > Make Project

# أو من command line:
./gradlew build
```

### 6️⃣ تشغيل التطبيق

1. وصل جهاز Android أو شغل المحاكي (Emulator)
2. شغل التطبيق من Android Studio
3. التطبيق غادي يعرض FCM Token ديالك
4. نسخ الـ Token باش تستعملو لإرسال الإشعارات

## 📲 كيفاش ترسل إشعارات (Testing)

### الطريقة 1️⃣: من Firebase Console (الأسهل)

1. مشي لـ Firebase Console > "Engage" > "Cloud Messaging"
2. كليكي "New notification" أو "إشعار جديد"
3. عبي:
   - Notification title: "مرحبا!"
   - Notification text: "هذا أول إشعار 🎉"
4. كليكي "Send test message"
5. حط FCM Token ديال جهازك
6. كليكي "Test"

### الطريقة 2️⃣: باستعمال Postman

#### إرسال لجهاز معين (Device Token):

```http
POST https://fcm.googleapis.com/fcm/send
Content-Type: application/json
Authorization: key=YOUR_SERVER_KEY

{
  "to": "FCM_TOKEN_DYALEK",
  "notification": {
    "title": "مرحبا! 👋",
    "body": "هذا إشعار من Postman",
    "sound": "default"
  },
  "data": {
    "key1": "value1",
    "key2": "value2"
  }
}
```

#### إرسال لـ Topic (جميع المشتركين):

```http
POST https://fcm.googleapis.com/fcm/send
Content-Type: application/json
Authorization: key=YOUR_SERVER_KEY

{
  "to": "/topics/news",
  "notification": {
    "title": "خبر جديد! 📰",
    "body": "هذا إشعار لجميع المشتركين في topic news",
    "sound": "default"
  }
}
```

**فين تلقى Server Key?**
- Firebase Console > Project Settings (⚙️) > Cloud Messaging
- Server Key أو Legacy Server Key

### الطريقة 3️⃣: باستعمال cURL

#### إرسال لجهاز:

```bash
curl -X POST https://fcm.googleapis.com/fcm/send \
  -H "Content-Type: application/json" \
  -H "Authorization: key=YOUR_SERVER_KEY" \
  -d '{
    "to": "FCM_TOKEN_DYALEK",
    "notification": {
      "title": "مرحبا من cURL! 👋",
      "body": "هذا إشعار من Terminal",
      "sound": "default"
    }
  }'
```

#### إرسال لـ Topic:

```bash
curl -X POST https://fcm.googleapis.com/fcm/send \
  -H "Content-Type: application/json" \
  -H "Authorization: key=YOUR_SERVER_KEY" \
  -d '{
    "to": "/topics/news",
    "notification": {
      "title": "خبر مهم! 📢",
      "body": "كل المشتركين غادي يشوفو هاد الإشعار",
      "sound": "default"
    }
  }'
```

## 🔑 الملفات المهمة وشنو كيديرو

### MainActivity.kt
- كيجيب FCM Token ديال الجهاز
- كيشترك فـ topic "news"
- كيطلب permission للإشعارات (Android 13+)
- كيعرض Token فـ TextView

### MyFirebaseMessagingService.kt
- كيستقبل الإشعارات من Firebase
- كيعالج notification payload و data payload
- كيعرض الإشعارات للمستخدم
- كيتعامل مع token refresh

### AndroidManifest.xml
- Permissions: INTERNET, ACCESS_NETWORK_STATE, POST_NOTIFICATIONS
- تسجيل MyFirebaseMessagingService
- Configuration للإشعارات (channel, icon, color)

### build.gradle.kts (app)
- Firebase BOM version 32.7.0
- Firebase Messaging dependency
- Google Services plugin

## ⚙️ المتطلبات (Requirements)

- Android Studio Arctic Fox أو أحدث
- Minimum SDK: API 24 (Android 7.0)
- Target SDK: 34 (Android 14)
- Kotlin 1.9.20
- Gradle 8.2.0
- حساب Firebase (مجاني)

## 🐛 Troubleshooting (حل المشاكل)

### المشكلة: التطبيق ما كيبنيش (Build fails)

**الحل:**
1. تأكد أن `google-services.json` موجود فـ `app/` directory
2. تأكد أن package name فـ `google-services.json` هو `com.example.firebaseproject`
3. Sync project: File > Sync Project with Gradle Files
4. Clean و rebuild: Build > Clean Project ثم Build > Rebuild Project

### المشكلة: الإشعارات ما كتوصلش

**الحل:**
1. تأكد أن عندك إنترنت على الجهاز
2. تأكد أن permission POST_NOTIFICATIONS ممنوحة (Android 13+)
3. شوف Logcat باش تشوف الأخطاء
4. تأكد أن Firebase Cloud Messaging API مفعلة
5. تأكد أن Server Key صحيح

### المشكلة: FCM Token ما كيظهرش

**الحل:**
1. شوف Logcat للأخطاء: `adb logcat | grep MainActivity`
2. تأكد أن `google-services.json` صحيح
3. جرب restart للتطبيق
4. تأكد أن عندك إنترنت

### المشكلة: الإشعار واصل ولكن ما كيظهرش

**الحل:**
1. تأكد أن Notification permission ممنوحة
2. شوف إعدادات الإشعارات للتطبيق من Settings
3. شوف Logcat للأخطاء: `adb logcat | grep FCMService`
4. تأكد أن notification channel مخلوقة

## 📚 موارد مفيدة (Resources)

- [Firebase Cloud Messaging Documentation](https://firebase.google.com/docs/cloud-messaging)
- [Android Notifications Guide](https://developer.android.com/develop/ui/views/notifications)
- [Firebase Console](https://console.firebase.google.com/)
- [Kotlin Documentation](https://kotlinlang.org/docs/home.html)

## 📝 ملاحظات مهمة

1. **google-services.json**: هاد الملف سري! ما تحطوش فـ GitHub أو أي مكان عمومي
2. **Server Key**: خاص يكون سري! استعملو فقط من backend ديالك
3. **Topics**: أي حد يقدر يشترك فـ topic، ما تحطش معلومات حساسة فيهم
4. **Token Refresh**: FCM Token يمكن يتبدل، خاصك تتبع `onNewToken()` و ترسل Token الجديد للـ server ديالك

## 🤝 المساهمة (Contributing)

إلا لقيتي مشكل أو عندك اقتراح:
1. افتح Issue
2. أو دير Pull Request

## 📄 الترخيص (License)

هاد المشروع مفتوح المصدر و مجاني للاستعمال للتعلم و التطوير.

## 👨‍💻 الدعم

إلا عندك أي سؤال أو محتاج مساعدة:
- شوف SETUP_GUIDE.md للتفاصيل المفصلة
- شوف Troubleshooting section فوق
- ابحث فـ Firebase Documentation

---

صنع بـ ❤️ باستعمال Kotlin و Firebase

مبروك! التطبيق ديالك جاهز باش يستقبل الإشعارات 🎉
