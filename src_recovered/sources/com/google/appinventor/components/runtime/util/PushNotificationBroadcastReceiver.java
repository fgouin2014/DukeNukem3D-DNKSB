package com.google.appinventor.components.runtime.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.appinventor.components.runtime.PushNotification;

/* JADX INFO: loaded from: classes.dex */
public class PushNotificationBroadcastReceiver extends BroadcastReceiver {
    public static final int NOTIFICATION_ID = 8001;
    public static final String TAG = "PushNotificationBroadcastReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Log.i(TAG, "onReceive");
        Intent serviceIntent = new Intent(context, (Class<?>) PushNotification.PushNotificationService.class);
        context.startService(serviceIntent);
    }
}
