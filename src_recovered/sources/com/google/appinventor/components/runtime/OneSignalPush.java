package com.google.appinventor.components.runtime;

import android.util.Log;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.onesignal.OSNotification;
import com.onesignal.OneSignal;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@SimpleObject
@UsesPermissions(permissionNames = "com.google.android.c2dm.permission.RECEIVE, android.permission.WAKE_LOCK, android.permission.VIBRATE, android.permission.ACCESS_NETWORK_STATE, android.permission.RECEIVE_BOOT_COMPLETED, com.sec.android.provider.badge.permission.READ, com.sec.android.provider.badge.permission.WRITE, com.htc.launcher.permission.READ_SETTINGS, com.htc.launcher.permission.UPDATE_SHORTCUT, com.sonyericsson.home.permission.BROADCAST_BADGE, com.sonymobile.home.permission.PROVIDER_INSERT_BADGE, com.anddoes.launcher.permission.UPDATE_COUNT, com.majeur.launcher.permission.UPDATE_BADGE, com.huawei.android.launcher.permission.CHANGE_BADGE, com.huawei.android.launcher.permission.READ_SETTINGS, com.huawei.android.launcher.permission.WRITE_SETTINGS")
@DesignerComponent(category = ComponentCategory.ADVANCED, description = "change this xxxxxxxxxxxxxxxxxxxxxxxx Non-visible component that provides push notification using the OneSignal service. Please refer to the <a href=\"http://onesignal.com/\">OneSignal</a> for more information.", iconName = "images/onesignal.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "google-play-services.jar,onesignal.jar")
public class OneSignalPush extends AndroidNonvisibleComponent implements Component {
    private final ComponentContainer container;
    private boolean soundEnabled;
    private boolean subscriptionEnabled;
    private boolean vibrateEnabled;

    public OneSignalPush(ComponentContainer container) {
        super(container.$form());
        this.subscriptionEnabled = true;
        this.vibrateEnabled = true;
        this.soundEnabled = true;
        this.container = container;
        OneSignal.setLogLevel(OneSignal.LOG_LEVEL.DEBUG, OneSignal.LOG_LEVEL.NONE);
        OneSignal.startInit(container.$context()).autoPromptLocation(false).setNotificationReceivedHandler(new ExampleNotificationReceivedHandler()).inFocusDisplaying(OneSignal.OSInFocusDisplayOption.Notification).init();
        SubscriptionEnabled(this.subscriptionEnabled);
        VibrateEnabled(this.vibrateEnabled);
        SoundEnabled(this.soundEnabled);
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "OneSignal App ID", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void AppId(String appId) {
    }

    private class ExampleNotificationReceivedHandler implements OneSignal.NotificationReceivedHandler {
        private ExampleNotificationReceivedHandler() {
        }

        public void notificationReceived(OSNotification notification) {
            String customKey;
            JSONObject data = notification.payload.additionalData;
            String notificationID = notification.payload.notificationID;
            String str = notification.payload.title;
            String str2 = notification.payload.body;
            String str3 = notification.payload.smallIcon;
            String str4 = notification.payload.largeIcon;
            String str5 = notification.payload.bigPicture;
            String str6 = notification.payload.smallIconAccentColor;
            String str7 = notification.payload.sound;
            String str8 = notification.payload.ledColor;
            int i = notification.payload.lockScreenVisibility;
            String str9 = notification.payload.groupKey;
            String str10 = notification.payload.groupMessage;
            String str11 = notification.payload.fromProjectNumber;
            String str12 = notification.payload.rawPayload;
            Log.d("OneSignalPush", "NotificationID received: " + notificationID);
            if (data != null && (customKey = data.optString("customkey", null)) != null) {
                Log.d("OneSignalPush", "customkey set with value: " + customKey);
            }
        }
    }

    @SimpleProperty(description = "Opt users in or out of receiving notifications. Default is true")
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void SubscriptionEnabled(boolean enabled) {
        if (this.subscriptionEnabled != enabled) {
            this.subscriptionEnabled = enabled;
            OneSignal.setSubscription(enabled);
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Reports if notification is enabled or not")
    public boolean SubscriptionEnabled() {
        return this.subscriptionEnabled;
    }

    @SimpleProperty(description = "Enables / disables push notification vibration. Default is true")
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void VibrateEnabled(boolean enabled) {
        if (this.vibrateEnabled != enabled) {
            this.vibrateEnabled = enabled;
            OneSignal.enableVibrate(enabled);
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Reports if notification vibration is enabled or not")
    public boolean VibrateEnabled() {
        return this.vibrateEnabled;
    }

    @SimpleProperty(description = "Enables / disables push notification sound. Default is true")
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void SoundEnabled(boolean enabled) {
        if (this.soundEnabled != enabled) {
            this.soundEnabled = enabled;
            OneSignal.enableSound(enabled);
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Reports if notification sound is enabled or not")
    public boolean SoundEnabled() {
        return this.soundEnabled;
    }
}
