package com.google.appinventor.components.runtime;

import android.util.Log;
import com.amazon.device.ads.Ad;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.AdProperties;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.AdTargetingOptions;
import com.amazon.device.ads.DefaultAdListener;
import com.amazon.device.ads.InterstitialAd;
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

/* JADX INFO: loaded from: classes.dex */
@SimpleObject
@UsesPermissions(permissionNames = "android.permission.INTERNET,android.permission.ACCESS_COARSE_LOCATION,android.permission.ACCESS_FINE_LOCATION,android.permission.ACCESS_NETWORK_STATE,android.permission.ACCESS_WIFI_STATE")
@DesignerComponent(category = ComponentCategory.MONETIZE, description = "An interstitial ad is a full-page ad. AdAmazonInterstitial component allows you to monetize your app. You must have a valid Amazon Application Key. If your application key is invalid, the ad will not display on the emulator or the device. Warning: Make sure you're in test mode during development to avoid being disabled for clicking your own ads. ", iconName = "images/adamazoninterstitial.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "amazon-ads-5.8.1.1.jar")
public class AdAmazonInterstitial extends AndroidNonvisibleComponent implements Component {
    private static final String LOG_TAG = "AdAmazonInterstitial";
    private String appKey;
    private boolean enableDebug;
    private boolean enableTesting;
    private boolean geoLocationEnabled;
    private InterstitialAd interstitialAd;
    private boolean isAdLoaded;
    private int targetAge;

    public AdAmazonInterstitial(ComponentContainer container) {
        super(container.$form());
        this.appKey = "";
        this.enableDebug = true;
        this.enableTesting = true;
        this.isAdLoaded = false;
        this.interstitialAd = new InterstitialAd(container.$context());
        this.interstitialAd.setListener(new AmazonAdListener());
    }

    @SimpleEvent(description = "After a user clicks on the close ad button on an expanded ad, this callback is called immediately after collapsing the ad. This callback can be used to do things like resume your app or restart audio.")
    public void AdCollapsed() {
        EventDispatcher.dispatchEvent(this, "AdCollapsed", new Object[0]);
    }

    @SimpleEvent(description = "This callback is called each time an ad is successfully loaded. You can use this to log metrics on ad views and assist with initial integration. Detailed information about the ad that loaded can be obtained from the AdProperties object.")
    public void AdExpanded() {
        EventDispatcher.dispatchEvent(this, "AdExpanded", new Object[0]);
    }

    @SimpleEvent(description = "Whenever an ad fails to be retrieved, the event is called, returning the error message.")
    public void AdFailedToLoad(String error, String message) {
        EventDispatcher.dispatchEvent(this, "AdFailedToLoad", error, message);
    }

    @SimpleEvent(description = "Called when an an attempt was made to display the ad, but the ad was not ready to display")
    public void AdFailedToShow(String message) {
        EventDispatcher.dispatchEvent(this, "AdFailedToShow", message);
    }

    @SimpleEvent(description = "Triggered when the close button of the interstitial ad is clicked. It's important to remember only one interstitial ad can be shown at a time. The previous ad has to be dismissed before a new ad can be shown.")
    public void AdClosed() {
        EventDispatcher.dispatchEvent(this, "AdClosed", new Object[0]);
    }

    @SimpleEvent(description = "Triggered each time an ad is successfully loaded. But you don't have to display the ad right after it's loaded. For example, set a flag to true and then at a transition point, if flag=true, then display the ad.")
    public void AdLoaded() {
        EventDispatcher.dispatchEvent(this, "AdLoaded", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, userVisible = false)
    public String ApplicationKey() {
        return this.appKey;
    }

    @SimpleProperty(description = "Enter Application Key. Go to Amazon Developer Portal and sign-in for your ApplicationKey", userVisible = false)
    @DesignerProperty(defaultValue = "ApplicationKey", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void ApplicationKey(String appKey) {
        this.appKey = appKey;
    }

    @SimpleProperty(userVisible = true)
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void EnableDebug(boolean enabled) {
        this.enableDebug = enabled;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean EnableDebug() {
        return this.enableDebug;
    }

    @SimpleProperty(description = "For debugging / development purposes flag all ad requests as tests, but set to false for production builds", userVisible = true)
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void EnableTesting(boolean enabled) {
        this.enableTesting = enabled;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean EnableTesting() {
        return this.enableTesting;
    }

    @SimpleProperty(description = "If set to true, uses latitude and longitude coordinates as part of an ad request", userVisible = true)
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void EnableGeoLocationTargeting(boolean enabled) {
        this.geoLocationEnabled = enabled;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean EnableGeoLocationTargeting() {
        return this.geoLocationEnabled;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public int TargetAge() {
        return this.targetAge;
    }

    @SimpleProperty(description = "You can pass age information to the Amazon Mobile Ad Network to target specific age groups. If set as 0, Age Targetting will not be used")
    @DesignerProperty(defaultValue = "0", editorType = PropertyTypeConstants.PROPERTY_TYPE_INTEGER)
    public void TargetAge(int paramInt) {
        this.targetAge = paramInt;
    }

    @SimpleFunction(description = "Loads a new ad")
    public void LoadAd() {
        if (!this.isAdLoaded) {
            AdRegistration.enableTesting(this.enableTesting);
            try {
                AdRegistration.setAppKey(this.appKey);
                if (this.geoLocationEnabled || this.targetAge > 0) {
                    AdTargetingOptions localAdTargetingOptions = new AdTargetingOptions();
                    if (this.geoLocationEnabled) {
                        localAdTargetingOptions.enableGeoLocation(this.geoLocationEnabled);
                    }
                    if (this.targetAge > 0) {
                        localAdTargetingOptions.setAge(this.targetAge);
                    }
                    this.interstitialAd.loadAd(localAdTargetingOptions);
                    return;
                }
                this.interstitialAd.loadAd();
            } catch (Exception localException) {
                Log.e(LOG_TAG, "Exception thrown: " + localException.toString());
            }
        }
    }

    @SimpleFunction(description = "It will show the Interstitial Ad")
    public void ShowInterstitialAd() {
        if (this.isAdLoaded) {
            this.isAdLoaded = false;
            this.interstitialAd.showAd();
        } else {
            Log.d(LOG_TAG, "Interstitial ad was not ready to be shown. Make sure you have set ad AppKey and you invoke this after LoadAd");
            AdFailedToShow("Interstitial ad was not ready to be shown. Make sure you have set ad AppKey and you invoke this after LoadAd");
        }
    }

    class AmazonAdListener extends DefaultAdListener {
        AmazonAdListener() {
        }

        public void onAdCollapsed(Ad paramAd) {
            Log.i(AdAmazonInterstitial.LOG_TAG, "Ad collapsed.");
            AdAmazonInterstitial.this.AdCollapsed();
        }

        public void onAdExpanded(Ad paramAd) {
            Log.i(AdAmazonInterstitial.LOG_TAG, "Ad expanded.");
            AdAmazonInterstitial.this.AdExpanded();
        }

        public void onAdFailedToLoad(Ad view, AdError error) {
            Log.w(AdAmazonInterstitial.LOG_TAG, "Ad failed to load. Code: " + error.getCode() + ", Message: " + error.getMessage());
            AdAmazonInterstitial.this.isAdLoaded = false;
            String message = error.getMessage();
            AdAmazonInterstitial.this.AdFailedToLoad(error.getCode().toString(), message);
        }

        public void onAdLoaded(Ad paramAd, AdProperties adProperties) {
            Log.i(AdAmazonInterstitial.LOG_TAG, adProperties.getAdType().toString() + " ad loaded successfully.");
            AdAmazonInterstitial.this.isAdLoaded = true;
            AdAmazonInterstitial.this.AdLoaded();
        }

        public void onAdDismissed(Ad ad) {
            Log.i(AdAmazonInterstitial.LOG_TAG, "Ad onAdDismissed finished");
            AdAmazonInterstitial.this.AdClosed();
        }
    }
}
