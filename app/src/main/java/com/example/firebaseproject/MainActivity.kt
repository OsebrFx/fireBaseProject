package com.example.firebaseproject

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.google.firebase.messaging.FirebaseMessaging

class MainActivity : AppCompatActivity() {

    // TextView لعرض الـ FCM Token
    private lateinit var tokenTextView: TextView

    // Request code للـ permission ديال الإشعارات
    private val NOTIFICATION_PERMISSION_CODE = 123

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // نجيبو TextView من الـ layout
        tokenTextView = findViewById(R.id.tvToken)

        // نطلبو permission للإشعارات إلا كنا على Android 13+ (Tiramisu)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestNotificationPermission()
        }

        // نجيبو FCM Token ديال هاد الجهاز
        getFCMToken()

        // نشتركو فـ topic "news" - كل جهاز مشترك فـ topic غادي يستقبل نفس الإشعارات
        subscribeToNewsTopic()
    }

    /**
     * هاد الـ function كتطلب permission ديال الإشعارات للـ Android 13+
     * بلا هاد الـ permission الإشعارات ما غاديش تبان
     */
    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // نشوفو واش الـ permission ممنوحة ولا لا
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                // إلا ماشي ممنوحة، نطلبوها
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    NOTIFICATION_PERMISSION_CODE
                )
            }
        }
    }

    /**
     * هاد الـ function كتعالج النتيجة ديال طلب الـ permission
     */
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        when (requestCode) {
            NOTIFICATION_PERMISSION_CODE -> {
                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    // الـ permission ممنوحة!
                    Toast.makeText(
                        this,
                        "تم قبول إذن الإشعارات ✅",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    // الـ permission مرفوضة
                    Toast.makeText(
                        this,
                        "إذن الإشعارات مرفوض. الإشعارات ما غاديش تظهر ❌",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }

    /**
     * هاد الـ function كتجيب FCM Token ديال الجهاز
     * هاد الـ Token هو رقم فريد لكل جهاز، كنستعملوه باش نرسلو إشعارات لجهاز معين
     */
    private fun getFCMToken() {
        FirebaseMessaging.getInstance().token
            .addOnCompleteListener { task ->
                if (!task.isSuccessful) {
                    // إلا فشل جلب الـ Token
                    Log.w(TAG, "فشل جلب الـ FCM Token", task.exception)
                    Toast.makeText(
                        this,
                        "فشل جلب Token ❌",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@addOnCompleteListener
                }

                // نجحنا فـ جلب الـ Token!
                val token = task.result
                Log.d(TAG, "FCM Token: $token")

                // نعرضو الـ Token فـ TextView
                tokenTextView.text = "FCM Token:\n$token"

                // نعرضو رسالة نجاح
                Toast.makeText(
                    this,
                    "تم جلب Token بنجاح ✅",
                    Toast.LENGTH_SHORT
                ).show()
            }
    }

    /**
     * هاد الـ function كتشترك فـ topic "news"
     * Topics كتخليك ترسل إشعار واحد لبزاف ديال الأجهزة فـ نفس الوقت
     * بلا ما تحتاج Token ديال كل جهاز
     */
    private fun subscribeToNewsTopic() {
        FirebaseMessaging.getInstance().subscribeToTopic("news")
            .addOnCompleteListener { task ->
                var msg = "تم الاشتراك في موضوع الأخبار ✅"
                if (!task.isSuccessful) {
                    msg = "فشل الاشتراك في موضوع الأخبار ❌"
                }
                Log.d(TAG, msg)
                Toast.makeText(baseContext, msg, Toast.LENGTH_SHORT).show()
            }
    }

    companion object {
        // Tag للـ Logging - باش نتبعو شنو كيوقع فـ Logcat
        private const val TAG = "MainActivity"
    }
}
