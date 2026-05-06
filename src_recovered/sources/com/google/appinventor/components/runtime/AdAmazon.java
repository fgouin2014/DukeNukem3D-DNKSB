package com.google.appinventor.components.runtime;

import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import com.amazon.device.ads.Ad;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.AdLayout;
import com.amazon.device.ads.AdListener;
import com.amazon.device.ads.AdProperties;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.AdSize;
import com.amazon.device.ads.AdTargetingOptions;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;

/* JADX INFO: loaded from: classes.dex */
@SimpleObject
@UsesPermissions(permissionNames = "android.permission.INTERNET, android.permission.ACCESS_NETWORK_STATE,android.permission.ACCESS_FINE_LOCATION,android.permission.ACCESS_COARSE_LOCATION,android.permission.ACCESS_WIFI_STATE")
@DesignerComponent(category = ComponentCategory.MONETIZE, description = "AdAmazon component allows you to monetize your app. You must have a valid publisher id that can be obtained from https://developer.amazon.com. If your publisher id is invalid, the AdAmazon banner will not display on the emulator or the device.", version = 1)
@UsesLibraries(libraries = "amazon-ads-5.8.1.1.jar")
public class AdAmazon extends AndroidViewComponent implements OnDestroyListener, AdListener {
    private String TAG;
    private AdLayout adView;
    private boolean debugEnabled;
    private String publisherId;

    public AdAmazon(ComponentContainer container) {
        super(container);
        this.debugEnabled = true;
        this.TAG = "AdAmazon";
        this.publisherId = "AmazonPublisherId";
        this.adView = new AdLayout(container.$context(), AdSize.SIZE_320x50);
        this.adView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        container.$add(this);
        this.adView.setListener(this);
        AdRegistration.setAppKey(this.publisherId);
        TestMode(true);
        RefreshAd(true);
    }

    @SimpleProperty(description = "Sets the Amazon Ad Publisher Id and refreshes the ad")
    @DesignerProperty(defaultValue = "AmazonPublisherId", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void PublisherId(String publisherId) {
        String publisherId2 = publisherId.trim();
        this.publisherId = publisherId2;
        AdRegistration.setAppKey(publisherId2);
        RefreshAd(true);
    }

    @SimpleProperty(description = "Refreshes the ad")
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void RefreshAd(boolean enabled) {
        if (enabled) {
            AdTargetingOptions adOptions = new AdTargetingOptions();
            this.adView.loadAd(adOptions);
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String PublisherId() {
        return this.publisherId;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void TestMode(boolean enabled) {
        this.debugEnabled = enabled;
        AdRegistration.enableLogging(enabled);
        AdRegistration.enableTesting(enabled);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean TestMode() {
        return this.debugEnabled;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.adView;
    }

    @Override // com.google.appinventor.components.runtime.OnDestroyListener
    public void onDestroy() {
        if (this.adView != null) {
            this.adView.destroy();
        }
    }

    public void onAdCollapsed(Ad paramAd) {
        Log.i(this.TAG, "Ad collapsed.");
        AdDismissed();
    }

    public void onAdDismissed(Ad ad) {
        Log.i(this.TAG, "Ad Dismissed.");
        AdDismissed();
    }

    public void onAdExpanded(Ad paramAd) {
        Log.i(this.TAG, "Ad expanded.");
        AdExpanded();
    }

    public void onAdFailedToLoad(Ad paramAd, AdError paramAdError) {
        Log.w("AmazonInterstitialAds", "Ad failed to load. Code: " + paramAdError.getCode() + ", Message: " + paramAdError.getMessage());
        AdFailedToLoad(paramAdError.getCode().toString(), paramAdError.getMessage());
    }

    public void onAdLoaded(Ad paramAd, AdProperties paramAdProperties) {
        Log.i(this.TAG, paramAdProperties.getAdType().toString() + " ad loaded successfully.");
        AdLoaded();
    }

    @SimpleEvent
    public void AdDismissed() {
        EventDispatcher.dispatchEvent(this, "AdDismissed", new Object[0]);
    }

    @SimpleEvent
    public void AdExpanded() {
        EventDispatcher.dispatchEvent(this, "AdExpanded", new Object[0]);
    }

    @SimpleEvent
    public void AdFailedToLoad(String errCode, String errMsg) {
        EventDispatcher.dispatchEvent(this, "AdFailedToLoad", errCode, errMsg);
    }

    @SimpleEvent
    public void AdLoaded() {
        EventDispatcher.dispatchEvent(this, "AdLoaded", new Object[0]);
    }
}
