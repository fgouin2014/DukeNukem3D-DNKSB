package com.google.appinventor.components.runtime;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.InterstitialAd;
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
@DesignerComponent(category = ComponentCategory.MONETIZE, description = "An interstitial ad is a full-page ad. AdMobInterstitial component allows you to monetize your app. You must have a valid AdMob account and AdUnitId that can be obtained from http://www.google.com/admob . If your id is invalid, the AdMobInterstitial will not display on the emulator or the device. Warning: Make sure you're in test mode during development to avoid being disabled for clicking your own ads. ", iconName = "images/admobInterstitial.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "google-play-services.jar")
public class AdMobInterstitial extends AndroidNonvisibleComponent implements Component {
    private static final String LOG_TAG = "AdMobInterstitial";
    protected String DEFAULT_ID;
    private boolean adEnabled;
    public String adFailedToLoadMessage;
    public String adUnitId;
    protected final ComponentContainer container;
    private boolean enableTesting;
    private InterstitialAd interstitialAd;
    public Context onAdLoadedMsg;
    public int targetAge;
    private boolean targetForChildren;
    private String targetGender;

    public AdMobInterstitial(ComponentContainer container) {
        super(container.$form());
        this.DEFAULT_ID = "ca-app-pub-7889867620272870/5014623421";
        this.enableTesting = false;
        this.targetAge = 0;
        this.targetGender = ComponentConstants.GENDER_ALL;
        this.adEnabled = true;
        this.targetForChildren = false;
        this.container = container;
        this.interstitialAd = new InterstitialAd(container.$context());
        this.interstitialAd.setAdListener(new AdListenerPage(container.$context()));
        this.adEnabled = true;
    }

    @SimpleEvent(description = "Called when an ad request failed. message will display the reason for why the ad failed")
    public void AdFailedToLoad(String error, String message) {
        EventDispatcher.dispatchEvent(this, "AdFailedToLoad", error, message);
    }

    @SimpleEvent(description = "Called when an an attempt was made to display the ad, but the ad was not ready to display")
    public void AdFailedToShow(String message) {
        EventDispatcher.dispatchEvent(this, "AdFailedToShow", message);
    }

    @SimpleEvent(description = "Called when the user is about to return to the application after clicking on an ad")
    public void AdClosed() {
        EventDispatcher.dispatchEvent(this, "AdClosed", new Object[0]);
    }

    @SimpleEvent(description = "Called when an ad leaves the application (e.g., to go to the browser). ")
    public void AdLeftApplication() {
        EventDispatcher.dispatchEvent(this, "AdLeftApplication", new Object[0]);
    }

    @SimpleEvent(description = "Called when an ad is received")
    public void AdLoaded() {
        EventDispatcher.dispatchEvent(this, "AdLoaded", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, userVisible = false)
    public String AdUnitID() {
        return this.adUnitId;
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "AD-UNIT-ID", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void AdUnitID(String adUnitId) {
        this.adUnitId = adUnitId;
        if (this.container.$form().shouldUseAppyBuilderId(adUnitId) && !this.enableTesting) {
            this.interstitialAd.setAdUnitId(this.DEFAULT_ID);
        } else {
            this.interstitialAd.setAdUnitId(adUnitId);
        }
        LoadAd();
    }

    @SimpleProperty(description = "For debugging / development purposes flag all ad requests as tests, but set to false for production builds. Will take effect when you use LoadAd block.", userVisible = true)
    public void TestMode(boolean enabled) {
        this.enableTesting = enabled;
        Log.d(LOG_TAG, "flipping the test mode to: " + this.enableTesting);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean TestMode() {
        return this.enableTesting;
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

    @SimpleProperty
    @DesignerProperty(defaultValue = ComponentConstants.GENDER_ALL, editorType = PropertyTypeConstants.PROPERTY_TYPE_GENDER_OPTIONS)
    public void TargetGender(String gender) {
        this.targetGender = gender;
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

    @SimpleFunction(description = "Loads a new ad.")
    public void LoadAd() {
        if (this.adEnabled) {
            Log.d(LOG_TAG, "The test mode status is: " + this.enableTesting);
            if (this.enableTesting) {
                Log.d(LOG_TAG, "Test mode");
                String device = AdMobUtil.guessSelfDeviceId(this.container.$context());
                this.interstitialAd.loadAd(new AdRequest.Builder().addTestDevice(device).build());
                return;
            }
            Log.d(LOG_TAG, "Serving real ads; production non-Test mode");
            AdRequest.Builder builder = new AdRequest.Builder();
            if (this.targetForChildren) {
                builder = builder.tagForChildDirectedTreatment(true);
            }
            if (this.targetGender.equalsIgnoreCase("female")) {
                builder.setGender(2);
                Log.d(LOG_TAG, "Targeting females");
            } else if ("gender".equalsIgnoreCase("male")) {
                Log.d(LOG_TAG, "Targeting males");
                builder.setGender(1);
            }
            if (this.targetAge > 0) {
                Log.d(LOG_TAG, "Targeting calendar age of: " + getDateBasedOnAge(this.targetAge));
                builder.setBirthday(getDateBasedOnAge(this.targetAge));
            }
            if (!this.interstitialAd.isLoaded()) {
                this.interstitialAd.loadAd(builder.build());
            }
        }
    }

    private Date getDateBasedOnAge(int age) {
        Calendar cal = Calendar.getInstance();
        cal.add(1, age * (-1));
        Date date = new Date(cal.getTimeInMillis());
        Log.d(LOG_TAG, "The calculated date based on age of " + age + " is " + date);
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
        Log.d(LOG_TAG, "Got add error reason of: " + errorReason);
        return errorReason;
    }

    @SimpleProperty(description = "If true, device that will receive test ads. You should utilize this property during development to avoid generating false impressions")
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void AdEnabled(boolean enabled) {
        this.adEnabled = enabled;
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
            AdMobInterstitial.this.AdClosed();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(int error) {
            Log.d("AdMobListener", "onAdFailedToLoad: " + AdMobInterstitial.this.getErrorReason(error));
            AdMobInterstitial.this.adFailedToLoadMessage = AdMobInterstitial.this.getErrorReason(error);
            AdMobInterstitial.this.AdFailedToLoad(error + "", AdMobInterstitial.this.getErrorReason(error));
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLeftApplication() {
            AdMobInterstitial.this.AdLeftApplication();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
            Log.d("AdMobListener", "onAdLoaded");
            AdMobInterstitial.this.onAdLoadedMsg = this.mContext;
            AdMobInterstitial.this.AdLoaded();
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdOpened() {
            Log.d("AdMobListener", "onAdOpened");
        }
    }

    @SimpleFunction(description = "It will show the Interstitial Ad")
    public void ShowInterstitialAd() {
        if (this.interstitialAd.isLoaded()) {
            this.interstitialAd.show();
            return;
        }
        this.adFailedToLoadMessage = "Interstitial ad was not ready to be shown. Make sure you have set AdUnitId and you invoke this after LoadAd";
        Log.d(LOG_TAG, this.adFailedToLoadMessage);
        AdFailedToShow(this.adFailedToLoadMessage);
    }
}
