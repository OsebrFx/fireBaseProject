# 📘 دليل الإعداد الشامل - Firebase Cloud Messaging

دليل مفصل خطوة بخطوة باش تعرف كيفاش تشغل التطبيق و تستعمل Firebase Cloud Messaging.

---

## 📑 جدول المحتويات

1. [المتطلبات الأولية](#-المتطلبات-الأولية)
2. [إعداد Firebase](#-إعداد-firebase)
3. [إعداد المشروع المحلي](#-إعداد-المشروع-المحلي)
4. [فهم الكود](#-فهم-الكود)
5. [اختبار الإشعارات](#-اختبار-الإشعارات)
6. [دمج مع Backend](#-دمج-مع-backend)
7. [نصائح التطوير](#-نصائح-التطوير)

---

## 🔧 المتطلبات الأولية

قبل ما تبدا، تأكد أن عندك:

### البرامج المطلوبة:
- ✅ **Android Studio** (Arctic Fox أو أحدث)
  - تحميل: https://developer.android.com/studio

- ✅ **Java Development Kit (JDK)** 11 أو أحدث
  - Android Studio كيجي معاه JDK

- ✅ **Git** (اختياري)
  - تحميل: https://git-scm.com/

### حسابات مطلوبة:
- ✅ **حساب Google** (باش تستعمل Firebase Console)
  - مجاني 100%!

### جهاز اختبار:
- ✅ **جهاز Android** (API 24 / Android 7.0 أو أحدث)
  - أو محاكي (Emulator) من Android Studio

---

## 🔥 إعداد Firebase

### الخطوة 1: إنشاء مشروع Firebase جديد

1. **مشي لـ Firebase Console:**
   - افتح: https://console.firebase.google.com/
   - سجل الدخول بحساب Google ديالك

2. **أنشئ مشروع جديد:**
   ```
   كليكي على "Add project" أو "إضافة مشروع"
   ↓
   سمي المشروع ديالك (مثال: "MyFCMApp")
   ↓
   اختار إلا بغيتي Google Analytics (اختياري - يمكن تختار "لا")
   ↓
   كليكي "Create project"
   ↓
   استنا شوية حتى يتم إنشاء المشروع...
   ↓
   كليكي "Continue"
   ```

### الخطوة 2: إضافة تطبيق Android

1. **من Dashboard ديال المشروع:**
   ```
   كليكي على أيقونة Android (رمز Android الأخضر)
   ```

2. **عبي المعلومات المطلوبة:**

   **Android package name:** (مهم جدا!)
   ```
   com.example.firebaseproject
   ```
   ⚠️ خاص يكون نفس الشي لي فـ `build.gradle.kts` ديال app!

   **App nickname:** (اختياري)
   ```
   Firebase Project
   ```

   **Debug signing certificate SHA-1:** (اختياري للتجربة)
   ```
   يمكن تخطى هاد الخطوة دابا
   (لازم فقط لـ Google Sign-In و بعض Features)
   ```

3. **كليكي "Register app"**

### الخطوة 3: تحميل google-services.json

1. **نزل الملف:**
   ```
   Firebase Console غادي يعطيك Button "Download google-services.json"
   ↓
   كليكي عليه و نزل الملف
   ```

2. **حط الملف فـ المكان الصحيح:**
   ```
   خود الملف google-services.json
   ↓
   حطو فـ: fireBaseProject/app/google-services.json
   ```

   **البنية المطلوبة:**
   ```
   fireBaseProject/
   ├── app/
   │   ├── google-services.json  ← هنا!
   │   ├── build.gradle.kts
   │   └── src/
   └── build.gradle.kts
   ```

3. **التحقق:**
   ```bash
   # تأكد أن الملف موجود:
   ls app/google-services.json
   ```

### الخطوة 4: تفعيل Firebase Cloud Messaging

1. **من Firebase Console:**
   ```
   من القائمة الجانبية، كليكي "Build"
   ↓
   اختار "Cloud Messaging"
   ↓
   تأكد أن "Cloud Messaging API" مفعلة (Enabled)
   ```

2. **إلا كانت معطلة (Disabled):**
   ```
   كليكي على "Enable" أو "تفعيل"
   ↓
   استنا شوية حتى يتم التفعيل
   ```

### الخطوة 5: جلب Server Key (للاختبار)

1. **من Firebase Console:**
   ```
   كليكي على أيقونة الإعدادات ⚙️ جانب Project Overview
   ↓
   اختار "Project settings"
   ↓
   اختار Tab "Cloud Messaging"
   ↓
   لقى "Server Key" أو "Legacy Server Key"
   ↓
   انسخه (غادي تحتاجو لإرسال الإشعارات)
   ```

⚠️ **مهم:** Server Key سري! ما تحطوش فـ GitHub أو أي مكان عمومي!

---

## 💻 إعداد المشروع المحلي

### الخطوة 1: فتح المشروع فـ Android Studio

1. **افتح Android Studio**

2. **افتح المشروع:**
   ```
   File > Open...
   ↓
   اختار مجلد "fireBaseProject"
   ↓
   كليكي OK
   ```

3. **Gradle Sync:**
   ```
   Android Studio غادي يبدا Gradle Sync تلقائيا
   ↓
   استنا حتى يكمل (يمكن ياخذ بضع دقائق أول مرة)
   ```

   **إلا Sync ما بداش تلقائيا:**
   ```
   كليكي على "Sync Now" من الشريط الأصفر فوق
   أو
   File > Sync Project with Gradle Files
   ```

### الخطوة 2: التحقق من google-services.json

1. **تأكد أن الملف موجود:**
   ```
   من Android Studio:
   app/google-services.json (خاصو يكون ظاهر فـ Project Explorer)
   ```

2. **افتح الملف و تأكد:**
   ```json
   {
     "project_info": {
       "project_id": "اسم-المشروع-ديالك",
       ...
     },
     "client": [
       {
         "client_info": {
           "android_client_info": {
             "package_name": "com.example.firebaseproject"  ← تأكد!
           }
         }
       }
     ]
   }
   ```

### الخطوة 3: Build المشروع

1. **من Android Studio:**
   ```
   Build > Make Project
   أو اضغط: Ctrl+F9 (Windows/Linux) أو Cmd+F9 (Mac)
   ```

2. **تأكد ما كاينش أخطاء:**
   ```
   شوف Tab "Build" من تحت
   خاص تشوف "BUILD SUCCESSFUL"
   ```

3. **إلا كانت عندك أخطاء:**
   ```
   شوف Troubleshooting فـ README.md
   ```

### الخطوة 4: تشغيل التطبيق

#### الخيار A: على جهاز حقيقي (مستحسن)

1. **فعل Developer Options فـ الجهاز:**
   ```
   Settings > About phone
   ↓
   انقر على "Build number" 7 مرات
   ↓
   رجع لـ Settings > System > Developer options
   ↓
   فعل "USB debugging"
   ```

2. **وصل الجهاز بـ USB:**
   ```
   وصل جهازك بالكمبيوتر
   ↓
   إلا ظهرت رسالة على الجهاز: اقبل "Allow USB debugging"
   ```

3. **شغل التطبيق:**
   ```
   من Android Studio:
   كليكي على زر Run ▶️ (أخضر)
   أو اضغط: Shift+F10
   ↓
   اختار جهازك من القائمة
   ↓
   استنا حتى يتم التثبيت و التشغيل
   ```

#### الخيار B: على المحاكي (Emulator)

1. **أنشئ محاكي:**
   ```
   من Android Studio:
   Tools > Device Manager
   ↓
   كليكي على "Create Device"
   ↓
   اختار جهاز (مثال: Pixel 5)
   ↓
   اختار System Image (مثال: API 33 - Android 13)
   ↓
   إلا ما كانش منزل، نزلو
   ↓
   كليكي Next > Finish
   ```

2. **شغل المحاكي:**
   ```
   من Device Manager، كليكي على زر Play ▶️
   ↓
   استنا حتى يبدا المحاكي (يمكن ياخذ دقيقة)
   ```

3. **شغل التطبيق:**
   ```
   كليكي على زر Run ▶️ من Android Studio
   ↓
   اختار المحاكي من القائمة
   ```

### الخطوة 5: نسخ FCM Token

1. **فاش يبدا التطبيق:**
   ```
   غادي تشوف "مرحبا بيك! 👋"
   ↓
   من تحت غادي يظهر FCM Token (نص طويل)
   ```

2. **نسخ Token:**
   ```
   على جهاز حقيقي: نقر طويل على Token و انسخو
   على المحاكي: Select the text و انسخو
   ```

3. **خزن Token:**
   ```
   حطو فـ ملف نصي أو Notes
   غادي تحتاجو باش ترسل إشعارات تجريبية
   ```

---

## 🧩 فهم الكود

### MainActivity.kt - الوظائف الأساسية

#### 1. طلب Permission للإشعارات (Android 13+)

```kotlin
private fun requestNotificationPermission() {
    // خاص للـ Android 13+ (API 33)
    // بلا هاد الـ permission، الإشعارات ما غاديش تبان
}
```

**شنو كيدير:**
- كيتحقق إلا كانت الإصدار Android 13 أو أحدث
- كيطلب permission POST_NOTIFICATIONS
- كيعرض Dialog للمستخدم باش يقبل أو يرفض

#### 2. جلب FCM Token

```kotlin
private fun getFCMToken() {
    // كيجيب Token فريد لهاد الجهاز
    // Token كيستعمل باش نرسلو إشعارات لجهاز معين
}
```

**شنو كيدير:**
- كيطلب Token من Firebase
- كيعرض Token فـ TextView
- كيكتب Token فـ Logcat

**فاش نستعمل Token:**
- باش نرسل إشعار لجهاز معين (targeted notification)
- خاص نرسلوه للـ backend باش يخزنو

#### 3. الاشتراك فـ Topic

```kotlin
private fun subscribeToNewsTopic() {
    // كيشترك فـ topic "news"
    // كل جهاز مشترك فـ نفس الـ topic غادي يستقبل نفس الإشعار
}
```

**شنو هو Topic:**
- Topic = موضوع أو قناة
- مثال: "news", "sports", "offers"
- أي جهاز يقدر يشترك فـ topic
- باش ترسل إشعار واحد لبزاف ديال الأجهزة

### MyFirebaseMessagingService.kt - معالجة الإشعارات

#### 1. استقبال الإشعار

```kotlin
override fun onMessageReceived(remoteMessage: RemoteMessage) {
    // كتتنادى فاش يوصل إشعار جديد
    // هنا كنعالجو الإشعار و كنعرضوه
}
```

**نوعين ديال الإشعارات:**

**Notification Payload:**
```json
{
  "notification": {
    "title": "العنوان",
    "body": "النص"
  }
}
```
- Firebase كيعرضو تلقائيا إلا التطبيق فـ الخلفية
- خاصنا نعرضوه يدويا إلا التطبيق مفتوح

**Data Payload:**
```json
{
  "data": {
    "key1": "value1",
    "key2": "value2"
  }
}
```
- كيوصل دائما لـ `onMessageReceived()`
- خاصنا نعالجوه و نعرضوه يدويا

#### 2. تجديد Token

```kotlin
override fun onNewToken(token: String) {
    // كتتنادى فاش Token يتبدل
    // خاصنا نرسلو للـ backend
}
```

**فاش Token كيتبدل:**
- التطبيق يتمسح و يترجع يتنصب
- المستخدم يمسح app data
- Restore للتطبيق فـ جهاز جديد

#### 3. عرض الإشعار

```kotlin
private fun sendNotification(title: String?, messageBody: String?) {
    // كيخلق و كيعرض notification للمستخدم
}
```

**المكونات:**
- **NotificationCompat.Builder**: باش نبنيو notification
- **NotificationChannel**: لازم للـ Android O+ (API 26)
- **PendingIntent**: باش نفتحو التطبيق فاش المستخدم ينقر
- **NotificationManager**: باش نعرضو notification

---

## 🧪 اختبار الإشعارات

### الطريقة 1: Firebase Console (الأسهل للمبتدئين)

#### إرسال لجهاز معين:

1. **مشي لـ Firebase Console:**
   ```
   https://console.firebase.google.com/
   ↓
   اختار مشروعك
   ↓
   Engage > Cloud Messaging
   ↓
   كليكي "Send your first message"
   ```

2. **عبي البيانات:**
   ```
   Notification title: مرحبا! 👋
   Notification text: هذا أول إشعار لي
   ```

3. **إرسال تجريبي:**
   ```
   كليكي "Send test message"
   ↓
   حط FCM Token ديال جهازك
   ↓
   كليكي "Test"
   ```

4. **شوف النتيجة:**
   ```
   خاص يوصل الإشعار للجهاز ديالك
   ```

#### إرسال لـ Topic:

1. **من نفس الصفحة:**
   ```
   عبي Notification title و text
   ↓
   كليكي "Next"
   ```

2. **اختار Target:**
   ```
   اختار "Topic"
   ↓
   كتب: news
   ↓
   كليكي "Review"
   ↓
   كليكي "Publish"
   ```

3. **شوف النتيجة:**
   ```
   كل الأجهزة المشتركة فـ topic "news" غادي يستقبلو الإشعار
   ```

### الطريقة 2: Postman (للمطورين)

#### Setup:

1. **فتح Postman** (أو حمل من: https://www.postman.com/)

2. **أنشئ Request جديد:**
   ```
   Method: POST
   URL: https://fcm.googleapis.com/fcm/send
   ```

3. **Headers:**
   ```
   Content-Type: application/json
   Authorization: key=YOUR_SERVER_KEY
   ```
   ⚠️ بدل `YOUR_SERVER_KEY` بـ Server Key ديالك من Firebase!

#### إرسال لجهاز معين:

**Body (JSON):**
```json
{
  "to": "ضع_FCM_TOKEN_هنا",
  "notification": {
    "title": "مرحبا من Postman! 👋",
    "body": "هذا إشعار تجريبي",
    "sound": "default",
    "android_channel_id": "fcm_default_channel"
  },
  "data": {
    "custom_key": "custom_value",
    "page": "home"
  },
  "priority": "high"
}
```

**كليكي "Send"**

#### إرسال لـ Topic:

**Body (JSON):**
```json
{
  "to": "/topics/news",
  "notification": {
    "title": "خبر جديد! 📰",
    "body": "شوف أحدث الأخبار",
    "sound": "default"
  },
  "priority": "high"
}
```

#### إرسال لـ Multiple Topics:

**Body (JSON):**
```json
{
  "condition": "'news' in topics || 'sports' in topics",
  "notification": {
    "title": "إشعار لعدة مواضيع",
    "body": "هذا يوصل لكل من مشترك فـ news أو sports"
  }
}
```

### الطريقة 3: cURL (من Terminal)

#### إرسال لجهاز:

```bash
curl -X POST https://fcm.googleapis.com/fcm/send \
  -H "Content-Type: application/json" \
  -H "Authorization: key=YOUR_SERVER_KEY" \
  -d '{
    "to": "FCM_TOKEN_ديالك",
    "notification": {
      "title": "مرحبا من Terminal! 💻",
      "body": "إشعار باستعمال cURL",
      "sound": "default"
    },
    "priority": "high"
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
      "body": "لا تفوت هذا الخبر",
      "sound": "default"
    }
  }'
```

#### إرسال Data-only (بدون notification):

```bash
curl -X POST https://fcm.googleapis.com/fcm/send \
  -H "Content-Type: application/json" \
  -H "Authorization: key=YOUR_SERVER_KEY" \
  -d '{
    "to": "FCM_TOKEN_ديالك",
    "data": {
      "action": "open_page",
      "page": "profile",
      "user_id": "12345"
    },
    "priority": "high"
  }'
```

---

## 🔗 دمج مع Backend

### إرسال Token للـ Backend

فـ `MainActivity.kt`، بدل هاد السطر:

```kotlin
private fun getFCMToken() {
    FirebaseMessaging.getInstance().token
        .addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val token = task.result

                // 👇 زيد هاد الكود باش ترسل Token للـ server ديالك
                sendTokenToBackend(token)
            }
        }
}

// Function جديدة
private fun sendTokenToBackend(token: String) {
    // استعمل Retrofit أو Volley أو أي library للـ networking

    // مثال مع Retrofit:
    val call = apiService.registerToken(token)
    call.enqueue(object : Callback<Response> {
        override fun onResponse(call: Call<Response>, response: retrofit2.Response<Response>) {
            if (response.isSuccessful) {
                Log.d("MainActivity", "Token registered successfully")
            }
        }

        override fun onFailure(call: Call<Response>, t: Throwable) {
            Log.e("MainActivity", "Failed to register token", t)
        }
    })
}
```

### مثال API Endpoint (Backend - Node.js):

```javascript
// Express.js example
app.post('/api/register-token', async (req, res) => {
  const { token, userId } = req.body;

  try {
    // خزن Token فـ Database
    await db.collection('tokens').insertOne({
      userId: userId,
      token: token,
      createdAt: new Date()
    });

    res.json({ success: true });
  } catch (error) {
    res.status(500).json({ error: error.message });
  }
});
```

### إرسال إشعار من Backend (Node.js):

```javascript
const admin = require('firebase-admin');

// Initialize Firebase Admin SDK
admin.initializeApp({
  credential: admin.credential.cert(serviceAccount)
});

// إرسال لجهاز معين
async function sendNotificationToDevice(token, title, body) {
  const message = {
    notification: {
      title: title,
      body: body
    },
    token: token
  };

  try {
    const response = await admin.messaging().send(message);
    console.log('Successfully sent:', response);
  } catch (error) {
    console.error('Error sending:', error);
  }
}

// إرسال لـ topic
async function sendNotificationToTopic(topic, title, body) {
  const message = {
    notification: {
      title: title,
      body: body
    },
    topic: topic
  };

  try {
    const response = await admin.messaging().send(message);
    console.log('Successfully sent:', response);
  } catch (error) {
    console.error('Error sending:', error);
  }
}
```

---

## 💡 نصائح التطوير

### 1. Debugging

**شوف Logcat باش تتبع الإشعارات:**

```bash
# من Android Studio Terminal:

# شوف logs ديال MainActivity
adb logcat | grep MainActivity

# شوف logs ديال FCM Service
adb logcat | grep FCMService

# شوف جميع logs ديال Firebase
adb logcat | grep -E "Firebase|FCM"
```

### 2. اختبار على أجهزة مختلفة

- جرب على Android 7.0 (API 24)
- جرب على Android 13+ (API 33) - باش تختبر notification permission
- جرب على أجهزة مختلفة (Samsung, Xiaomi, etc.) - كل واحد عندو notification system خاص به

### 3. Notification Channels

للـ Android O+ (API 26), خاص تدير notification channels:

```kotlin
// مثال: notification channel للعروض
private fun createOffersChannel() {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val channel = NotificationChannel(
            "offers_channel",
            "عروض خاصة",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "إشعارات العروض والخصومات"
            enableLights(true)
            lightColor = Color.RED
            enableVibration(true)
        }

        val notificationManager = getSystemService(NotificationManager::class.java)
        notificationManager.createNotificationChannel(channel)
    }
}
```

### 4. Topic Management

**Subscribe لـ topic:**
```kotlin
FirebaseMessaging.getInstance().subscribeToTopic("sports")
    .addOnCompleteListener { task ->
        if (task.isSuccessful) {
            Log.d(TAG, "Subscribed to sports topic")
        }
    }
```

**Unsubscribe من topic:**
```kotlin
FirebaseMessaging.getInstance().unsubscribeFromTopic("sports")
    .addOnCompleteListener { task ->
        if (task.isSuccessful) {
            Log.d(TAG, "Unsubscribed from sports topic")
        }
    }
```

### 5. Custom Notifications

**إشعار مع صورة:**
```kotlin
val notificationBuilder = NotificationCompat.Builder(this, channelId)
    .setContentTitle(title)
    .setContentText(body)
    .setSmallIcon(R.drawable.ic_notification)
    .setLargeIcon(bitmap) // صورة كبيرة
    .setStyle(NotificationCompat.BigPictureStyle()
        .bigPicture(bitmap)
        .bigLargeIcon(null))
```

**إشعار مع نص طويل:**
```kotlin
val notificationBuilder = NotificationCompat.Builder(this, channelId)
    .setContentTitle(title)
    .setContentText(body)
    .setSmallIcon(R.drawable.ic_notification)
    .setStyle(NotificationCompat.BigTextStyle()
        .bigText("نص طويل جدا..."))
```

**إشعار مع أزرار (Actions):**
```kotlin
val actionIntent = Intent(this, MyActionReceiver::class.java)
val actionPendingIntent = PendingIntent.getBroadcast(
    this, 0, actionIntent, PendingIntent.FLAG_IMMUTABLE
)

val notificationBuilder = NotificationCompat.Builder(this, channelId)
    .setContentTitle(title)
    .setContentText(body)
    .setSmallIcon(R.drawable.ic_notification)
    .addAction(R.drawable.ic_check, "قبول", actionPendingIntent)
    .addAction(R.drawable.ic_close, "رفض", actionPendingIntent)
```

### 6. Background vs Foreground

**فاش التطبيق فـ الخلفية:**
- Notification payload: Firebase كيعرضو تلقائيا
- Data payload: كيوصل لـ `onMessageReceived()`

**فاش التطبيق مفتوح:**
- كلشي كيوصل لـ `onMessageReceived()`
- خاصنا نعرضو يدويا

### 7. Security Best Practices

✅ **ما تحطش Server Key فـ Android app**
- Server Key خاص يستعمل فقط من backend

✅ **استعمل HTTPS للـ API ديالك**
- Token حساس، خاصو يرسل بطريقة آمنة

✅ **Validate inputs**
- قبل ما تعرض notification، تحقق من البيانات

✅ **ما تحطش google-services.json فـ GitHub**
- زيدو لـ .gitignore

---

## 🎯 الخطوات التالية

بعد ما كملتي الإعداد:

1. ✅ جرب ترسل إشعارات لجهازك
2. ✅ خصص الإشعارات (custom icons, colors, sounds)
3. ✅ دير notification channels مختلفة
4. ✅ دمج مع backend ديالك
5. ✅ زيد analytics باش تتبع الإشعارات

---

## 📚 موارد إضافية

### Documentation:
- [Firebase Cloud Messaging](https://firebase.google.com/docs/cloud-messaging)
- [Android Notifications Guide](https://developer.android.com/develop/ui/views/notifications)
- [Firebase Admin SDK](https://firebase.google.com/docs/admin/setup)

### Tools:
- [Firebase Console](https://console.firebase.google.com/)
- [Postman](https://www.postman.com/)
- [Firebase CLI](https://firebase.google.com/docs/cli)

### Community:
- [Stack Overflow - firebase-cloud-messaging](https://stackoverflow.com/questions/tagged/firebase-cloud-messaging)
- [Firebase Community Slack](https://firebase.community/)

---

## ❓ أسئلة شائعة (FAQ)

**س: FCM مجاني؟**
ج: أيوا، Firebase Cloud Messaging مجاني 100% بلا حدود!

**س: شحال من إشعار يمكن نرسل؟**
ج: FCM ما عندو حد أقصى للإشعارات.

**س: كيفاش نعرف إلا الإشعار وصل؟**
ج: استعمل Firebase Analytics أو backend delivery reports.

**س: FCM كيخدم فـ الصين؟**
ج: لا، Google Services محجوبة فـ الصين. استعمل alternatives مثل Huawei Push Kit.

**س: يمكن نجدول إشعارات؟**
ج: من Firebase Console نعم، من API استعمل Cloud Functions أو backend scheduling.

---

مبروك! دابا واجد عرفتي كلشي على Firebase Cloud Messaging! 🎉

إلا عندك أي سؤال، شوف README.md أو Firebase Documentation.

**بالتوفيق! 🚀**
