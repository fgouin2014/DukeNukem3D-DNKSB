package com.google.appinventor.components.runtime;

import android.util.Log;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.reward.RewardItem;
import com.google.android.gms.ads.reward.RewardedVideoAd;
import com.google.android.gms.ads.reward.RewardedVideoAdListener;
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
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.AdMobUtil;

/* JADX INFO: loaded from: classes.dex */
@SimpleObject
@UsesPermissions(permissionNames = "android.permission.INTERNET,android.permission.ACCESS_NETWORK_STATE")
@DesignerComponent(category = ComponentCategory.MONETIZE, description = "add description in OdeMessage ", iconName = "images/rewardedvideo.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "google-play-services.jar")
public class RewardedVideo extends AndroidNonvisibleComponent implements Component, RewardedVideoAdListener {
    private static final String LOG_TAG = "RewardedVideo";
    protected String DEFAULT_ID;
    private boolean adEnabled;
    public String adUnitId;
    protected final ComponentContainer container;
    private boolean enableTesting;
    private RewardedVideoAd mAd;

    public RewardedVideo(ComponentContainer container) {
        super(container.$form());
        this.DEFAULT_ID = "ca-app-pub-7889867620272870/9270397357";
        this.enableTesting = false;
        this.adEnabled = true;
        this.container = container;
        this.mAd = MobileAds.getRewardedVideoAdInstance(container.$context());
        this.mAd.setRewardedVideoAdListener(this);
        this.adEnabled = true;
    }

    @SimpleEvent(description = "Triggered when AD fails to load")
    public void AdFailedToLoad(int errCode, String errMessage) {
        EventDispatcher.dispatchEvent(this, "AdFailedToLoad", Integer.valueOf(errCode), errMessage);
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

    @SimpleFunction(description = "Loads a new ad.")
    public void LoadAd() {
        if (this.adEnabled) {
            Log.d(LOG_TAG, "The test mode status is: " + this.enableTesting);
            if (this.enableTesting) {
                Log.d(LOG_TAG, "Test mode");
                String device = AdMobUtil.guessSelfDeviceId(this.container.$context());
                this.mAd.loadAd(this.adUnitId, new AdRequest.Builder().addTestDevice(device).build());
            } else {
                if ((!this.enableTesting) & this.container.$form().shouldUseAppyBuilderId(this.adUnitId)) {
                    this.mAd.loadAd(this.DEFAULT_ID, new AdRequest.Builder().build());
                } else {
                    this.mAd.loadAd(this.adUnitId, new AdRequest.Builder().build());
                }
            }
        }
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

    @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
    public void onRewarded(RewardItem reward) {
        Rewarded(reward.getType(), reward.getAmount());
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
    public void onRewardedVideoAdLeftApplication() {
        AdLeftApplication();
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
    public void onRewardedVideoAdClosed() {
        AdClosed();
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
    public void onRewardedVideoAdFailedToLoad(int errorCode) {
        String errMessage;
        switch (errorCode) {
            case 0:
                errMessage = "Internal Error";
                break;
            case 1:
                errMessage = "Invalid Request";
                break;
            case 2:
                errMessage = "Network Error";
                break;
            case 3:
                errMessage = "Ad was not Filled";
                break;
            default:
                errMessage = "Unknown error. Ad Failed To Load";
                break;
        }
        AdFailedToLoad(errorCode, errMessage);
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
    public void onRewardedVideoAdLoaded() {
        AdLoaded();
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
    public void onRewardedVideoAdOpened() {
        AdOpened();
    }

    @SimpleEvent(description = "Ad was opened by user")
    public void AdOpened() {
        EventDispatcher.dispatchEvent(this, "AdOpened", new Object[0]);
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
    public void onRewardedVideoStarted() {
        AdOpened();
    }

    @SimpleFunction(description = "It will show the Video")
    public void ShowAd() {
        if (this.mAd.isLoaded()) {
            this.mAd.show();
        } else {
            AdFailedToShow("Video Ad is not ready to show. Make sure AD is loaded");
        }
    }

    @SimpleEvent(description = "Called when an an attempt was made to display the ad, but the ad was not ready to display")
    public void AdFailedToShow(String message) {
        EventDispatcher.dispatchEvent(this, "AdFailedToShow", message);
    }

    @SimpleEvent(description = "User watched video and should be rewarded")
    public void Rewarded(String type, int amount) {
        EventDispatcher.dispatchEvent(this, "Rewarded", type, Integer.valueOf(amount));
    }
}
