package com.google.appinventor.components.runtime;

import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UsesPermissions(permissionNames = "android.permission.ACCESS_NETWORK_STATE")
@DesignerComponent(category = ComponentCategory.CONNECTIVITY, description = "xxxxxxxxx Update odeMessage", iconName = "images/network.png", nonVisible = true, version = 2)
@SimpleObject
public class NetworkManager extends AndroidNonvisibleComponent implements Component {
    private static final String LOG_TAG = "NetworkManager";
    private final Context context;

    public NetworkManager(ComponentContainer container) {
        super(container.$form());
        this.context = container.$context();
    }

    private static boolean isConnectionFast(int type, int subType) {
        if (type == 1) {
            return true;
        }
        if (type != 0) {
            return false;
        }
        switch (subType) {
        }
        return true;
    }

    @SimpleFunction(description = "Returns true if connection is through WiFi")
    public boolean IsWiFiConnection() {
        NetworkInfo info = getNetwork();
        return info != null && info.isConnectedOrConnecting() && info.getType() == 1;
    }

    @SimpleFunction(description = "Returns true if connection is through Mobile")
    public boolean IsMobileConnection() {
        NetworkInfo info = getNetwork();
        return info != null && info.isConnectedOrConnecting() && info.getType() == 0;
    }

    @SimpleFunction(description = "Returns true if using a fast connection")
    public boolean IsFastConnection() {
        NetworkInfo info = getNetwork();
        return info != null && info.isConnectedOrConnecting() && isConnectionFast(info.getType(), info.getSubtype());
    }

    @SimpleFunction(description = "Returns true if using using roaming")
    public boolean IsRoaming() {
        NetworkInfo info = getNetwork();
        return info != null && info.isConnectedOrConnecting() && info.isRoaming();
    }

    @SimpleFunction(description = "Indicates whether network connectivity exists and it is possible to establish connections and pass data.")
    public boolean IsConnected() {
        NetworkInfo info = getNetwork();
        return info != null && info.isConnectedOrConnecting();
    }

    @SimpleFunction(description = " describe the type of the network, for example WIFI or MOBILE")
    public String GetConnectionType() {
        NetworkInfo info = getNetwork();
        return info == null ? "UNABLE TO GET CONNECTION TYPE" : info.getTypeName();
    }

    private NetworkInfo getNetwork() {
        ConnectivityManager cm = (ConnectivityManager) this.context.getSystemService("connectivity");
        return cm.getActiveNetworkInfo();
    }

    @SimpleProperty(description = "Checks to see if device is GPS enabled")
    public boolean IsGPSEnabledDevice() {
        List<String> providers;
        LocationManager mgr = (LocationManager) this.form.getSystemService("location");
        return (mgr == null || (providers = mgr.getAllProviders()) == null || !providers.contains("gps")) ? false : true;
    }

    @SimpleProperty(description = "Checks to see if device is GPS enabled and if so, checks to see if GPS is started or not")
    public boolean IsGPSEnabled() {
        if (!IsGPSEnabledDevice()) {
            return false;
        }
        LocationManager manager = (LocationManager) this.form.getSystemService("location");
        return manager.isProviderEnabled("gps");
    }

    @SimpleProperty(description = "Starts up the GPS configuration activity, giving user option to turn turn on the GPS")
    public boolean StartGPSOptions() {
        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        this.form.startActivity(intent);
        return true;
    }
}
