package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v7.internal.widget.ActivityChooserView;
import android.util.Log;
import com.firebase.client.ChildEventListener;
import com.firebase.client.DataSnapshot;
import com.firebase.client.Firebase;
import com.firebase.client.FirebaseError;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.SimpleService;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.SdkLevel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SimpleObject
@UsesPermissions(permissionNames = "android.permission.INTERNET,android.permission.RECEIVE_BOOT_COMPLETED")
@DesignerComponent(category = ComponentCategory.ADVANCED, description = "This is a messaging solution that lets you reliably deliver messages to all client apps. Using this component, you can notify a client app that new email or other data is available to sync. You can send notification messages to drive user reengagement and retention.", iconName = "images/push.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "firebase.jar")
@SimpleService(actions = "android.intent.action.BOOT_COMPLETED,android.intent.action.QUICKBOOT_POWERON", className = "com.google.appinventor.components.runtime.util.PushNotificationBroadcastReceiver")
public class PushNotification extends AndroidNonvisibleComponent implements Component {
    public static final String DATABASE_URL = "DATABASE_URL";
    private static final String LOG_TAG = "PushNotification";
    public static final String TOPIC_PATH = "TOPIC_PATH";
    private String MY_FIREBASE_URL;
    private final Activity activity;
    private String listenToPushPath;
    private String listenToPushUrl;
    private String pushTitle;
    private int vCode;

    public PushNotification(ComponentContainer container) {
        super(container.$form());
        this.pushTitle = "Notification";
        this.MY_FIREBASE_URL = "https://appybuilder-5762b.firebaseio.com/";
        this.vCode = 1;
        this.activity = container.$context();
        this.listenToPushPath = "";
        this.listenToPushUrl = this.MY_FIREBASE_URL;
        FirebaseURL(this.listenToPushUrl);
    }

    @SimpleFunction(description = "Starts subscribing (listening) to the topic in the database")
    public boolean StartSubscription() {
        Intent intentService = new Intent(this.activity, (Class<?>) PushNotificationService.class);
        stopService();
        intentService.putExtra(DATABASE_URL, FirebaseURL());
        intentService.putExtra(TOPIC_PATH, TopicPath());
        ContextWrapper contextWrapper = new ContextWrapper(this.activity.getBaseContext());
        contextWrapper.startService(intentService);
        return isServiceRunning();
    }

    private boolean stopService() {
        boolean isStopped = false;
        if (isServiceRunning()) {
            Intent serviceIntent = new Intent(this.activity, (Class<?>) PushNotificationService.class);
            ContextWrapper contextWrapper = new ContextWrapper(this.activity.getBaseContext());
            isStopped = contextWrapper.stopService(serviceIntent);
        }
        Log.i(LOG_TAG, "Is service now stopped?" + isStopped);
        return isStopped;
    }

    @SimpleFunction(description = "Returns true if app is listening to topics, else false")
    public boolean IsListening() {
        return isServiceRunning();
    }

    private boolean isServiceRunning() {
        ActivityManager manager = (ActivityManager) this.activity.getSystemService("activity");
        for (ActivityManager.RunningServiceInfo service : manager.getRunningServices(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED)) {
            if (service.service.getClassName().toLowerCase().contains("pushnotificationservice")) {
                Log.d(LOG_TAG, "Running service name:" + service.service.getClassName());
                return true;
            }
        }
        return false;
    }

    @SimpleFunction(description = "Stops subscription (listening) to the topic")
    public boolean StopSubscription() {
        Intent intentService = new Intent(this.activity, (Class<?>) PushNotificationService.class);
        boolean isStopped = this.activity.stopService(intentService);
        Log.d(LOG_TAG, "Service stopped?" + isStopped);
        return isStopped;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Gets the TopicPath for this PushNotification.")
    public String TopicPath() {
        return this.listenToPushPath;
    }

    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_TEXTAREA)
    public void TopicPath(String topicPath) {
        if (!this.listenToPushPath.equals(topicPath)) {
            this.listenToPushPath = topicPath;
        }
        Log.i(LOG_TAG, "topicPath was set as: " + topicPath);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Gets the URL for this Push DB.")
    public String FirebaseURL() {
        return this.listenToPushUrl;
    }

    @SimpleProperty(description = "Returns the URL for this FirebaseDB.")
    @DesignerProperty(defaultValue = "https://appybuilder-5762b.firebaseio.com/", editorType = PropertyTypeConstants.PROPERTY_TYPE_TEXTAREA)
    public void FirebaseURL(String url) {
        String url2 = url.trim();
        if (!url2.endsWith("/")) {
            url2 = url2 + "/";
        }
        this.listenToPushUrl = url2;
        Log.i(LOG_TAG, "FirebaseURL was set as: " + this.listenToPushUrl);
    }

    public static class PushNotificationService extends Service {
        private static final String CURRENT_PUSHES = "CURRENT_PUSHES";
        private static final String LOG_TAG = "PushNotificationService";
        private ChildEventListener childListener;
        private Context context;
        private NotificationManager mNotificationManager;
        private Firebase myFirebase;
        private SharedPreferences sharedPreferences;
        private String LOCAL_DEVICE_DB_NAME = "";
        private String pushTitle = "";
        private String DEFAULT_TITLE = "Default title";
        private String TOPIC_PATH = PushNotification.TOPIC_PATH;
        private String LISTEN_AFTER_REBOOT = "LISTEN_AFTER_REBOOT";
        private String PUSH_TITLE = "PUSH_TITLE";
        private String ROOT_PATH = "";
        private String servicePushPath = "";
        private String servicePushUrl = "";

        @Override // android.app.Service
        public IBinder onBind(Intent arg0) {
            return null;
        }

        @Override // android.app.Service
        public void onCreate() {
            this.context = getApplicationContext();
        }

        @Override // android.app.Service
        public void onStart(Intent intent, int startId) {
            Log.d(LOG_TAG, "onStart Started");
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int flags, int startId) {
            Log.d(LOG_TAG, "onStartCommand Started");
            ApplicationInfo applicationInfo = getApplicationInfo();
            PackageManager manager = this.context.getPackageManager();
            try {
                manager.getPackageInfo(this.context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e) {
            }
            this.LOCAL_DEVICE_DB_NAME = applicationInfo.packageName;
            Log.d(LOG_TAG, "LOCAL_DEVICE_DB_NAME:" + this.LOCAL_DEVICE_DB_NAME);
            this.sharedPreferences = this.context.getSharedPreferences(this.LOCAL_DEVICE_DB_NAME, 0);
            if (intent != null) {
                Log.d(LOG_TAG, "intent was not null, onStartCommand: intent was not null. Setting up data");
                Bundle extras = intent.getExtras();
                if (extras != null && extras.containsKey(PushNotification.TOPIC_PATH)) {
                    this.servicePushPath = intent.getStringExtra(PushNotification.TOPIC_PATH);
                    this.servicePushUrl = intent.getStringExtra(PushNotification.DATABASE_URL);
                    storeValue(this.TOPIC_PATH, this.servicePushPath);
                    storeValue(PushNotification.DATABASE_URL, this.servicePushUrl);
                } else {
                    getDataFromDb();
                }
            } else {
                Log.d(LOG_TAG, "intent  WAS null");
                getDataFromDb();
            }
            setupFirebase();
            startListening();
            return 1;
        }

        private void setupFirebase() {
            String isInitialized = (String) getValue("isInitialized", "false");
            Log.d(LOG_TAG, "onCreate: is DB initialized: " + isInitialized);
            if (isInitialized.equals("false")) {
                Log.d(LOG_TAG, "Initializing local device db");
                storeValue("isInitialized", "true");
            }
            Firebase.setAndroidContext(this.context);
            this.childListener = new ChildEventListener() { // from class: com.google.appinventor.components.runtime.PushNotification.PushNotificationService.1
                public void onChildAdded(DataSnapshot snapshot, String previousChildKey) {
                    PushNotificationService.this.postNotif(snapshot.getValue().toString());
                }

                public void onCancelled(FirebaseError error) {
                }

                public void onChildChanged(DataSnapshot snapshot, String previousChildKey) {
                    PushNotificationService.this.postNotif(snapshot.getValue().toString());
                }

                public void onChildMoved(DataSnapshot snapshot, String previousChildKey) {
                }

                public void onChildRemoved(DataSnapshot snapshot) {
                }
            };
        }

        @Override // android.app.Service
        public void onDestroy() {
            super.onDestroy();
            Log.d(LOG_TAG, "Service Destroyed");
        }

        private void storeValue(String tag, String valueToStore) {
            SharedPreferences.Editor sharedPrefsEditor = this.sharedPreferences.edit();
            try {
                sharedPrefsEditor.putString(tag, valueToStore);
                sharedPrefsEditor.commit();
            } catch (Exception e) {
                Log.d(LOG_TAG, "error is:" + e.getMessage());
            }
        }

        private Object getValue(String tag, String valueIfTagNotThere) {
            try {
                String value = this.sharedPreferences.getString(tag, "");
                return value.length() == 0 ? valueIfTagNotThere : value;
            } catch (Exception e) {
                Log.d(LOG_TAG, "error is:" + e.getMessage());
                return valueIfTagNotThere;
            }
        }

        private void getDataFromDb() {
            Log.d(LOG_TAG, "setupDataAndConnect: intent WAS null. ");
            this.servicePushPath = (String) getValue(this.TOPIC_PATH, "");
            this.servicePushUrl = (String) getValue(PushNotification.DATABASE_URL, "");
        }

        private void startListening() {
            if (SdkLevel.getLevel() < 10) {
                Log.d(LOG_TAG, "The version of Android on this device is too old to use Firebase.");
                return;
            }
            Log.d(LOG_TAG, "Firebase: listening to: " + this.servicePushUrl + this.ROOT_PATH + this.servicePushPath);
            this.myFirebase = new Firebase(this.servicePushUrl + this.ROOT_PATH + this.servicePushPath);
            this.myFirebase.addChildEventListener(this.childListener);
        }

        public Object getTags() {
            List<String> keyList = new ArrayList<>();
            java.util.Map<String, ?> keyValues = this.sharedPreferences.getAll();
            keyList.addAll(keyValues.keySet());
            Collections.sort(keyList);
            return keyList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void postNotif(String notifMsg) {
            String[] msg = notifMsg.split("=");
            this.pushTitle = "Notification";
            if (msg.length > 1) {
                this.pushTitle = msg[0];
                notifMsg = msg[1];
            }
            Log.d(LOG_TAG, "postNotif: Received title,message of:[" + this.pushTitle + "]    [" + notifMsg + "]");
            String notifMsg2 = notifMsg.trim();
            String csvPushMsgs = (String) getValue(CURRENT_PUSHES, "_stub_");
            for (String aMessage : csvPushMsgs.split(",")) {
                if (aMessage.toLowerCase().equals(notifMsg2.toLowerCase())) {
                    Log.d(LOG_TAG, "message already displayed; won't display this:" + notifMsg2);
                    return;
                }
            }
            Log.d(LOG_TAG, "Notification should display this:" + notifMsg2);
            storeValue(CURRENT_PUSHES, notifMsg2 + "," + csvPushMsgs);
            this.mNotificationManager = (NotificationManager) getSystemService("notification");
            int icon = getApplicationInfo().icon;
            Notification notification = new Notification();
            notification.icon = icon;
            notification.defaults |= 4;
            notification.flags |= 16;
            notification.defaults |= 1;
            Intent notificationIntent = this.context.getPackageManager().getLaunchIntentForPackage(this.context.getPackageName());
            notificationIntent.addCategory("android.intent.category.LAUNCHER");
            notificationIntent.setFlags(270532608);
            PendingIntent contentIntent = PendingIntent.getActivity(this.context, 0, notificationIntent, 0);
            notification.setLatestEventInfo(this.context, this.pushTitle, notifMsg2, contentIntent);
            this.mNotificationManager.notify(1, notification);
        }
    }
}
