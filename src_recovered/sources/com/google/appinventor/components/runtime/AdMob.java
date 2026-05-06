package com.google.appinventor.components.runtime;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.AdMobUtil;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
@SimpleObject
@UsesPermissions(permissionNames = "android.permission.INTERNET,android.permission.ACCESS_NETWORK_STATE")
@DesignerComponent(category = ComponentCategory.MONETIZE, description = "AdMob component allows you to monetize your app. You must have a valid AdMob account and AdUnitId that can be obtained from http://www.google.com/admob . If your id is invalid, the AdMob banner will not display on the emulator or the device.Warning: Make sure you're in test mode during development to avoid being disabled for clicking your own ads.<p>NOTE: YOU MUST SET SCREEN1 SIZING PROPERTY TO RESPONSIVE ", version = 1)
@UsesLibraries(libraries = "google-play-services.jar")
public final class AdMob extends AndroidViewComponent implements OnDestroyListener, OnResumeListener, OnPauseListener {
    private static final String LOG_TAG = "AdMob";
    protected String DEFAULT_ID;
    private String TAG;
    private boolean adEnabled;
    public String adFailedToLoadCode;
    public String adFailedToLoadMessage;
    public String adUnitID;
    private AdView adView;
    protected final ComponentContainer container;
    private boolean isTestMode;
    public Context onAdLoadedMsg;
    public int targetAge;
    private boolean targetForChildren;
    private String targetGender;

    public AdMob(ComponentContainer container) {
        super(container);
        this.isTestMode = false;
        this.targetAge = 0;
        this.targetGender = ComponentConstants.GENDER_ALL;
        this.adEnabled = true;
        this.TAG = LOG_TAG;
        this.DEFAULT_ID = "ca-app-pub-7889867620272870/5127084314";
        this.targetForChildren = false;
        this.container = container;
        container.$form().registerForOnDestroy(this);
        container.$form().registerForOnResume(this);
        container.$form().registerForOnPause(this);
        this.adView = new AdView(container.$context());
        this.adView.setAdListener(new AdListenerPage(container.$context()));
        this.adView.setAdSize(AdSize.SMART_BANNER);
        this.adView.setBackgroundColor(-16777216);
        LinearLayout.LayoutParams localLayoutParams = new LinearLayout.LayoutParams(-1, -2);
        this.adView.setLayoutParams(localLayoutParams);
        container.$add(this);
        this.adEnabled = true;
    }

    @SimpleEvent
    public void AdCollapsed() {
        EventDispatcher.dispatchEvent(this, "AdCollapsed", new Object[0]);
    }

    @SimpleEvent
    public void AdExpanded() {
        EventDispatcher.dispatchEvent(this, "AdExpanded", new Object[0]);
    }

    @SimpleEvent
    public void AdFailedToLoad(String message) {
        EventDispatcher.dispatchEvent(this, "AdFailedToLoad", message);
    }

    @SimpleEvent(description = "Called when the user is about to return to the application after clicking on an ad")
    public void AdClosed() {
        EventDispatcher.dispatchEvent(this, "AdClosed", new Object[0]);
    }

    @SimpleEvent(description = "Called when an ad leaves the application (e.g., to go to the browser)")
    public void AdLeftApplication() {
        EventDispatcher.dispatchEvent(this, "AdLeftApplication", new Object[0]);
    }

    @SimpleEvent(description = "Called when an ad is received")
    public void AdLoaded() {
        EventDispatcher.dispatchEvent(this, "AdLoaded", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String AdUnitID() {
        return this.adUnitID;
    }

    @DesignerProperty(defaultValue = "AD-UNIT-ID", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void AdUnitID(String adUnitId) {
        this.adUnitID = adUnitId;
        if (!this.isTestMode && this.container.$form().shouldUseAppyBuilderId(this.adUnitID)) {
            this.adView.setAdUnitId(this.DEFAULT_ID);
        } else {
            this.adView.setAdUnitId(this.adUnitID);
        }
        LoadAd();
    }

    @SimpleFunction(description = "Destroys the ad")
    public void DestroyAd() {
        onDestroy();
    }

    @SimpleProperty(description = "Use this to enable test mode. Will take effect when you use LoadAd block", userVisible = true)
    public void TestMode(boolean enabled) {
        this.isTestMode = enabled;
        Log.d(this.TAG, "flipping the test mode to: " + this.isTestMode);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean TestMode() {
        return this.isTestMode;
    }

    @SimpleFunction(description = "Pauses delivery of ads")
    public void PauseAd() {
        onPause();
    }

    @SimpleFunction(description = "Resumes delivery of ads")
    public void ResumeAd() {
        onResume();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public int TargetAge() {
        return this.targetAge;
    }

    @SimpleProperty(description = "Leave 0 for targeting ALL ages")
    @DesignerProperty(defaultValue = "0", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void TargetAge(int targetAge) {
        this.targetAge = targetAge;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean TargetForChildren() {
        return this.targetForChildren;
    }

    @SimpleProperty(description = "Indicate whether you want Google to treat your content as child-directed when you make an ad request. Info here: https://developers.google.com/mobile-ads-sdk/docs/admob/android/targeting#child-directed_setting")
    @DesignerProperty(defaultValue = "False", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void TargetForChildren(boolean enabled) {
        this.targetForChildren = enabled;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = ComponentConstants.GENDER_ALL, editorType = PropertyTypeConstants.PROPERTY_TYPE_GENDER_OPTIONS)
    public void TargetGender(String gender) {
        this.targetGender = gender;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.adView;
    }

    @SimpleFunction(description = "Loads a new ad.")
    public void LoadAd() {
        if (this.adEnabled) {
            Log.d(this.TAG, "The test mode status is: " + this.isTestMode);
            if (this.isTestMode) {
                Log.d(this.TAG, "Test mode");
                String deviceId = AdMobUtil.guessSelfDeviceId(this.container.$context());
                AdRequest request = new AdRequest.Builder().addTestDevice(deviceId).build();
                this.adView.loadAd(request);
                return;
            }
            Log.d(this.TAG, "Serving real ads; production non-Test mode");
            AdRequest.Builder builder = new AdRequest.Builder();
            if (this.targetForChildren) {
                builder = builder.tagForChildDirectedTreatment(true);
            }
            if (this.targetGender.equalsIgnoreCase("female")) {
                builder.setGender(2);
                Log.d(this.TAG, "Targeting females");
            } else if ("gender".equalsIgnoreCase("male")) {
                Log.d(this.TAG, "Targeting males");
                builder.setGender(1);
            }
            if (this.targetAge > 0) {
                Log.d(this.TAG, "Targeting calendar age of: " + getDateBasedOnAge(this.targetAge));
                builder.setBirthday(getDateBasedOnAge(this.targetAge));
            }
            this.adView.loadAd(builder.build());
        }
    }

    @Override // com.google.appinventor.components.runtime.OnDestroyListener
    public void onDestroy() {
        Log.i("AdMobListener", "AdMob is onDestroy()");
        if (this.adView != null) {
            this.adView.destroy();
            this.adEnabled = false;
        }
    }

    @Override // com.google.appinventor.components.runtime.OnPauseListener
    public void onPause() {
        Log.i("AdMobListener", "AdMob is onPause()");
        if (this.adView != null) {
            this.adView.pause();
        }
    }

    @Override // com.google.appinventor.components.runtime.OnResumeListener
    public void onResume() {
        Log.i("AdMobListener", "onResume()");
        if (this.adView != null) {
            this.adView.resume();
        }
    }

    private Date getDateBasedOnAge(int age) {
        Calendar cal = Calendar.getInstance();
        cal.add(1, age * (-1));
        Date date = new Date(cal.getTimeInMillis());
        Log.d(this.TAG, "The calculated date based on age of " + age + " is " + date);
        return date;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getErrorReason(int errorCode) {
        String errorReason = "";
        switch (errorCode) {
            case 0:
                errorReason = "Something happened internally; for instance, an invalid response was received from the ad server.";
                break;
            case 1:
                errorReason = "The ad request was invalid; for instance, the ad unit ID was incorrect";
                break;
            case 2:
                errorReason = "The ad request was unsuccessful due to network connectivity";
                break;
            case 3:
                errorReason = "The ad request was successful, but no ad was returned due to lack of ad inventory";
                break;
        }
        Log.d(this.TAG, "Got add error reason of: " + errorReason);
        return errorReason;
    }

    @SimpleProperty(description = "Sets the AdMob Publisher Id", userVisible = false)
    @DesignerProperty(defaultValue = "AD_UNIT_ID", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void PublisherId(String publisherId) {
        AdUnitID(publisherId);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, userVisible = false)
    public String PublisherId() {
        return AdUnitID();
    }

    @SimpleProperty(description = "If true, device that will receive test ads. You should utilize this property during development to avoid generating false impressions")
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void AdEnabled(boolean enabled) {
        this.adEnabled = enabled;
        if (!enabled) {
            onPause();
        } else {
            onResume();
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean AdEnabled() {
        return this.adEnabled;
    }

    public class AdListenerPage extends AdListener {
        private Context mContext;

        public AdListenerPage(Context arg2) {
            this.mContext = arg2;
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClosed() {
            Log.d("AdMobListener", "onAdClosed");
            AdMob.this.AdClosed();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(int paramInt) {
            Log.d("AdMobListener", "onAdFailedToLoad: " + AdMob.this.getErrorReason(paramInt));
            AdMob.this.adFailedToLoadMessage = AdMob.this.getErrorReason(paramInt);
            AdMob.this.AdFailedToLoad(AdMob.this.adFailedToLoadMessage);
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLeftApplication() {
            AdMob.this.AdLeftApplication();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
            Log.d("AdMobListener", "onAdLoaded");
            AdMob.this.onAdLoadedMsg = this.mContext;
            AdMob.this.AdLoaded();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdOpened() {
            Log.d("AdMobListener", "onAdOpened");
            AdMob.this.AdExpanded();
        }
    }
}
