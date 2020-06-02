package com.startdown.kouvee.utils;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.startdown.kouvee.R;
import com.startdown.kouvee.api.AuthService.AuthService;
import com.startdown.kouvee.api.AuthService.AuthServiceProvider;
import com.startdown.kouvee.views.MainActivity;

import java.util.Map;

public class MessagingSV  extends FirebaseMessagingService {
    AuthService authService = AuthServiceProvider.getService();

    @Override
    public void onNewToken(@NonNull String s) {
        authService.sendToken(s);
        super.onNewToken(s);
    }

    @Override
    public void onMessageReceived(@NonNull RemoteMessage remoteMessage) {
        Log.d("NOTIF","pesan");

        Map<String, String> data = remoteMessage.getData();
        PendingIntent contentIntent = PendingIntent.getActivity(this, 0,
                new Intent(this, MainActivity.class), PendingIntent.FLAG_UPDATE_CURRENT);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "stock")
                .setSmallIcon(R.drawable.ic_pets_black_24dp)
                .setContentTitle(data.get("title"))
                .setContentText(data.get("body"))
                .setPriority(NotificationCompat.PRIORITY_HIGH)

                .setContentIntent(contentIntent);

        NotificationManager notificationManager =
                (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
        {

            String channelId = "stock";
            if(notificationManager.getNotificationChannel(channelId) == null){
                NotificationChannel channel = new NotificationChannel(
                        channelId,
                        "Channel human readable title",
                        NotificationManager.IMPORTANCE_HIGH);
                notificationManager.createNotificationChannel(channel);
            }
        }

        Log.d("OID", data.get("id"));
        notificationManager.notify(Integer.parseInt(data.get("id")), builder.build());
        //super.onMessageReceived(remoteMessage);
    }
}

