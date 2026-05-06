package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.util.Log;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.AsynchUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UsesPermissions(permissionNames = "android.permission.ACCESS_WIFI_STATE,android.permission.CHANGE_WIFI_STATE")
@DesignerComponent(category = ComponentCategory.CONNECTIVITY, description = "Component that provides the primary API for managing aspects of Wi-Fi connectivity. NOTE: This is partial implementation. Have suggestions? Contact us.", iconName = "images/phoneip.png", nonVisible = true, version = 1)
@SimpleObject
public class WiFiManager extends AndroidNonvisibleComponent implements Component, OnDestroyListener {
    private static final String LOG_TAG = "WiFiManager";
    private static Activity activity;
    private boolean enabled;
    private final Form form;
    private WifiReceiver receiverWifi;
    private WifiManager wifiManager;

    public WiFiManager(ComponentContainer container) {
        super(container.$form());
        this.enabled = false;
        this.wifiManager = null;
        this.form = container.$form();
        activity = container.$context();
        this.form.registerForOnDestroy(this);
    }

    @SimpleFunction(description = "Returns the IP address of the device in the form of a String")
    public String GetWifiIpAddress() {
        DhcpInfo ip = getWiFiManager().getDhcpInfo();
        int s_ipAddress = ip.ipAddress;
        if (IsConnected()) {
            String ipAddress = intToIp(s_ipAddress);
            this.enabled = true;
            return ipAddress;
        }
        this.enabled = false;
        return "Error: No Wifi Connection";
    }

    @SimpleFunction(description = "Returns the MAC address of the device")
    public String GetMacAddress() {
        getWiFiManager();
        WifiInfo wInfo = this.wifiManager.getConnectionInfo();
        return wInfo.getMacAddress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WifiManager getWiFiManager() {
        if (this.wifiManager == null) {
            this.wifiManager = (WifiManager) activity.getSystemService("wifi");
        }
        return this.wifiManager;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Returns true if connected to WiFi else false")
    public boolean Enabled() {
        return this.enabled;
    }

    public void ConnectToSSID(String networkSSID, String networkPass) {
        WifiConfiguration conf = new WifiConfiguration();
        conf.SSID = "\"" + networkSSID + "\"";
        conf.wepKeys[0] = "\"" + networkPass + "\"";
        conf.wepTxKeyIndex = 0;
        conf.allowedKeyManagement.set(0);
        conf.allowedGroupCiphers.set(0);
    }

    @SimpleProperty(description = "Enable or disable Wi-Fi")
    public void Enabled(boolean enabled) {
        this.enabled = enabled;
        getWiFiManager();
        this.wifiManager.setWifiEnabled(enabled);
    }

    @SimpleFunction(description = "Returns TRUE if the phone is on Wifi, FALSE otherwise")
    public boolean IsConnected() {
        ConnectivityManager connectivityManager = (ConnectivityManager) activity.getSystemService("connectivity");
        NetworkInfo networkInfo = null;
        if (connectivityManager != null) {
            networkInfo = connectivityManager.getNetworkInfo(1);
        }
        return networkInfo != null && networkInfo.isConnected();
    }

    @SimpleFunction(description = "Obtain the Android Application Version")
    public String GetVersionName() {
        try {
            PackageInfo pInfo = this.form.getPackageManager().getPackageInfo(this.form.getPackageName(), 0);
            return pInfo.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(LOG_TAG, "Exception fetching package name.", e);
            return "";
        }
    }

    @SimpleFunction(description = "Retrieves list of Available WiFi. For each WiFi it will be in format of: SSID=value,LEVEL=value,MAC=value,FREQ=value")
    public void WiFiList() {
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.WiFiManager.1
            @Override // java.lang.Runnable
            public void run() {
                WiFiManager.this.asyncWiFiList();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void asyncWiFiList() {
        this.receiverWifi = new WifiReceiver();
        activity.registerReceiver(this.receiverWifi, new IntentFilter("android.net.wifi.SCAN_RESULTS"));
        if (!getWiFiManager().isWifiEnabled()) {
            getWiFiManager().setWifiEnabled(true);
        }
        getWiFiManager().startScan();
    }

    public static String intToIp(int i) {
        return (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
    }

    private void unregister() {
        if (this.receiverWifi != null && activity != null) {
            activity.unregisterReceiver(this.receiverWifi);
        }
    }

    @Override // com.google.appinventor.components.runtime.OnDestroyListener
    public void onDestroy() {
        unregister();
    }

    class WifiReceiver extends BroadcastReceiver {
        WifiReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context c, Intent intent) {
            List<String> connections = new ArrayList<>();
            List<ScanResult> wifiList = WiFiManager.this.getWiFiManager().getScanResults();
            for (ScanResult aWifiList : wifiList) {
                int level = aWifiList.level;
                String macAddr = aWifiList.BSSID;
                connections.add("SSID=" + aWifiList.SSID + ",LEVEL=" + level + ",MAC=" + macAddr + ",FREQ=" + aWifiList.frequency);
            }
            Collections.sort(connections);
            WiFiManager.this.GotWiFiList(connections);
        }
    }

    @SimpleEvent(description = "Triggered when WiFiList has been retrieved")
    public void GotWiFiList(List<String> wifiList) {
        EventDispatcher.dispatchEvent(this, "GotWiFiList", wifiList);
        unregister();
    }
}
