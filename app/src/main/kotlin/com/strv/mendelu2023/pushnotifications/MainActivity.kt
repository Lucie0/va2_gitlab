package com.strv.mendelu2023.pushnotifications

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.core.app.NotificationManagerCompat
import com.google.firebase.messaging.FirebaseMessaging
import com.strv.mendelu2023.pushnotifications.ui.theme.PushNotificationsTheme

class MainActivity : ComponentActivity() {

    companion object {
        fun newIntent(context: Context) = Intent(context, MainActivity::class.java)
    }

    @SuppressLint("InlinedApi")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // TODO(4): retrieve token
        FirebaseMessaging.getInstance().token.addOnCompleteListener {
            val token = it.result
            Log.d("MENDELU", "Token: $token")

            // f2Yv0_LjSPey8iaiAVO4i3:APA91bH4uW-U32NXqP07W8KNFaJ_Oo4fn4qms0Cri8ObcF5SevajyNNSkxYdVNJ_sTr-c8uZ-WHW9F7JD6qBJyyDxhUUJHO4gv8K8oQrGlkfpePd6pa5DM6VZ1zAg5i640f6qMDoKeBj
        }

        // TODO(1): check if notifications are enabled
        val initialNotificationEnabled = NotificationManagerCompat.from(this).areNotificationsEnabled()

        setContent {
            PushNotificationsTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // TODO(2): remember notification state
                    var notificationsEnabled by remember {
                        mutableStateOf(initialNotificationEnabled)
                    }

                    //TODO(3): ask for permissions
                    val permissionRequest = rememberLauncherForActivityResult(
                        contract = ActivityResultContracts.RequestPermission(),
                        onResult = {
                            notificationsEnabled = it
                        }
                    )

                    MainScreen(
                        notificationEnabled = notificationsEnabled,
                        onAllowNotification = {
                            permissionRequest.launch(Manifest.permission.POST_NOTIFICATIONS)
                        }
                    )
                }
            }
        }
    }
}
