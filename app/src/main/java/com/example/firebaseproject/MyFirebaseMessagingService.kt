package com.example.firebaseproject

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

/**
 * هاد الـ Service كيستقبل الإشعارات من Firebase
 * كل مرة تجي إشعار جديد، كتتنادى الـ function onMessageReceived
 */
class MyFirebaseMessagingService : FirebaseMessagingService() {

    /**
     * هاد الـ function كتتنادى فاش يجي إشعار جديد من Firebase
     * هنا كنعالجو الإشعار و كنعرضوه للمستخدم
     */
    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        // نكتبو فـ Log باش نتبعو الإشعارات اللي جاية
        Log.d(TAG, "إشعار جديد من: ${remoteMessage.from}")

        // نشوفو واش الإشعار فيه data payload
        // Data payload: معلومات إضافية كترسل مع الإشعار
        if (remoteMessage.data.isNotEmpty()) {
            Log.d(TAG, "البيانات المرسلة: ${remoteMessage.data}")

            // هنا يمكن تعالج البيانات اللي جاية مع الإشعار
            // مثلا: ترسل notification مخصصة حسب البيانات
            handleDataPayload(remoteMessage.data)
        }

        // نشوفو واش الإشعار فيه notification payload
        // Notification payload: العنوان والنص ديال الإشعار
        remoteMessage.notification?.let {
            Log.d(TAG, "عنوان الإشعار: ${it.title}")
            Log.d(TAG, "نص الإشعار: ${it.body}")

            // نعرضو الإشعار للمستخدم
            sendNotification(it.title, it.body)
        }
    }

    /**
     * هاد الـ function كتتنادى فاش يتبدل FCM Token
     * Token كيتبدل فاش:
     * - التطبيق كيتمسح و كيترجع يتنصب
     * - المستخدم كيمسح app data
     * - كيتم restore للتطبيق فـ جهاز جديد
     */
    override fun onNewToken(token: String) {
        Log.d(TAG, "Token جديد: $token")

        // هنا خاصك ترسل Token الجديد للـ server ديالك
        // باش تقدر ترسل إشعارات لهاد الجهاز
        sendTokenToServer(token)
    }

    /**
     * هاد الـ function كتعالج البيانات اللي جاية مع الإشعار
     */
    private fun handleDataPayload(data: Map<String, String>) {
        // مثال: إلا جات بيانات معينة، نديرو action معين
        val title = data["title"] ?: "إشعار جديد"
        val body = data["body"] ?: "لديك رسالة جديدة"

        // نعرضو notification مخصصة
        sendNotification(title, body)
    }

    /**
     * هاد الـ function كترسل Token الجديد للـ server ديالك
     * (هاد الـ function مثال فقط - خاصك تبدلها باش ترسل للـ API ديالك)
     */
    private fun sendTokenToServer(token: String) {
        // TODO: ترسل Token للـ server ديالك
        Log.d(TAG, "TODO: أرسل Token للـ server: $token")

        // مثال: استعمل Retrofit أو Volley باش ترسل Token
        // RetrofitClient.sendToken(token)
    }

    /**
     * هاد الـ function كتعرض الإشعار للمستخدم
     * كتستعمل NotificationCompat باش تكون compatible مع جميع الإصدارات
     */
    private fun sendNotification(title: String?, messageBody: String?) {
        // Intent باش نفتحو التطبيق فاش المستخدم ينقر على الإشعار
        val intent = Intent(this, MainActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)

        // PendingIntent باش النظام يقدر يفتح التطبيق من الإشعار
        val pendingIntent = PendingIntent.getActivity(
            this,
            0, // Request code
            intent,
            PendingIntent.FLAG_IMMUTABLE // Immutable باش نكونو آمنين
        )

        // Channel ID - لازم نديرو notification channel فـ Android O+
        val channelId = getString(R.string.default_notification_channel_id)

        // الصوت ديال الإشعار (الصوت الافتراضي)
        val defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)

        // نبنيو الإشعار باستعمال NotificationCompat
        val notificationBuilder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_notification) // الأيقونة الصغيرة
            .setContentTitle(title ?: "إشعار") // العنوان
            .setContentText(messageBody ?: "لديك رسالة جديدة") // النص
            .setAutoCancel(true) // يمحي الإشعار فاش المستخدم ينقر عليه
            .setSound(defaultSoundUri) // الصوت
            .setContentIntent(pendingIntent) // الـ action فاش المستخدم ينقر
            .setPriority(NotificationCompat.PRIORITY_HIGH) // أولوية عالية باش يبان

        // NotificationManager - هو لي كيعرض الإشعارات
        val notificationManager =
            getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // فـ Android O+، خاصنا نديرو Notification Channel
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "إشعارات عامة", // اسم الـ channel
                NotificationManager.IMPORTANCE_HIGH // أهمية عالية
            )
            channel.description = "قناة للإشعارات العامة للتطبيق"
            notificationManager.createNotificationChannel(channel)
        }

        // نعرضو الإشعار! (0 هو ID ديال الإشعار)
        notificationManager.notify(0, notificationBuilder.build())

        Log.d(TAG, "تم عرض الإشعار بنجاح ✅")
    }

    companion object {
        // Tag للـ Logging
        private const val TAG = "FCMService"
    }
}
