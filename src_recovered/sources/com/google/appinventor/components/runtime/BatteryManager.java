package com.google.appinventor.components.runtime;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.YailList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@DesignerComponent(category = ComponentCategory.SENSORS, description = "The component used to query and monitor the battery and its charging status", iconName = "images/batterymanager.png", nonVisible = true, version = 1)
@SimpleObject
public class BatteryManager extends AndroidNonvisibleComponent implements Component, OnResumeListener, OnStopListener, OnDestroyListener {
    String TAG;
    private BroadcastReceiver batteryInfoReceiver;
    private String chargeStatus;
    private final ComponentContainer container;
    private String health;
    private boolean isMonitoring;
    private int level;
    private String plugged;
    private boolean present;
    private int status;
    private String technology;
    private float temperature;
    private float voltage;

    public BatteryManager(ComponentContainer container) {
        super(container.$form());
        this.TAG = "BatteryState";
        this.health = "";
        this.level = 0;
        this.present = false;
        this.status = 0;
        this.technology = "";
        this.temperature = 0.0f;
        this.voltage = 0.0f;
        this.batteryInfoReceiver = new BroadcastReceiver() { // from class: com.google.appinventor.components.runtime.BatteryManager.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                BatteryManager.this.health = BatteryManager.this.convHealth(intent.getIntExtra("health", 0));
                int chargePlug = intent.getIntExtra("plugged", 0);
                if (chargePlug == 2) {
                    BatteryManager.this.plugged = "USB";
                } else if (chargePlug == 1) {
                    BatteryManager.this.plugged = "AC";
                } else {
                    BatteryManager.this.plugged = "UNKNOWN";
                }
                BatteryManager.this.present = intent.getExtras().getBoolean("present");
                int scale = intent.getIntExtra("scale", 0);
                BatteryManager batteryManager = BatteryManager.this;
                int intExtra = intent.getIntExtra("level", 0) * 100;
                if (scale == 0) {
                    scale = 1;
                }
                batteryManager.level = intExtra / scale;
                BatteryManager.this.status = intent.getIntExtra("status", 0);
                BatteryManager.this.chargeStatus = (BatteryManager.this.status == 2 || BatteryManager.this.status == 5) ? "IS_CHARGING" : "NOT_CHARGING";
                BatteryManager.this.technology = intent.getExtras().getString("technology");
                BatteryManager.this.temperature = intent.getIntExtra("temperature", 0) / 10.0f;
                BatteryManager.this.voltage = intent.getIntExtra("voltage", 0) / 1000.0f;
            }
        };
        this.form.registerForOnStop(this);
        this.form.registerForOnResume(this);
        this.form.registerForOnDestroy(this);
        this.container = container;
    }

    @SimpleFunction(description = "Returns a list showing battery info for the specified key. Key can be: HEALTH, LEVEL, PLUGGED, PRESENT, STATUS, CHARGE_STATUS, TECHNOLOGY, TEMPERATURE, VOLTAGE. If key is empty, then all better info is returned.")
    public YailList GetBatteryInfo(String key) {
        String key2 = key.toLowerCase().trim();
        if (key2.equals("")) {
            key2 = "all";
        }
        List<String> aList = new ArrayList<>();
        if (key2.equals("all") || key2.equals("health")) {
            aList.add("HEALTH=" + this.health);
        }
        if (key2.equals("all") || key2.equals("level")) {
            aList.add("LEVEL=" + this.level);
        }
        if (key2.equals("all") || key2.equals("plugged")) {
            aList.add("PLUGGED=" + this.plugged);
        }
        if (key2.equals("all") || key2.equals("present")) {
            aList.add("PRESENT=" + this.present);
        }
        if (key2.equals("all") || key2.equals("status")) {
            aList.add("STATUS=" + this.status);
        }
        if (key2.equals("all") || key2.equals("charge_status")) {
            aList.add("CHARGE_STATUS=" + this.chargeStatus);
        }
        if (key2.equals("all") || key2.equals("technology")) {
            aList.add("TECHNOLOGY=" + this.technology);
        }
        if (key2.equals("all") || key2.equals("temperature")) {
            aList.add("TEMPERATURE=" + this.temperature);
        }
        if (key2.equals("all") || key2.equals("voltage")) {
            aList.add("VOLTAGE=" + this.voltage);
        }
        Collections.sort(aList);
        return YailList.makeList((List) aList);
    }

    @SimpleProperty(description = "Indicating battery temperature in Centigrade")
    public float BatteryTemperature() {
        return this.temperature;
    }

    @SimpleProperty(description = "Indicating battery voltage in Volts")
    public float BatteryVoltage() {
        return this.voltage;
    }

    @SimpleProperty(description = "Indicating whether a battery is present")
    public boolean BatteryPresent() {
        return this.present;
    }

    @SimpleProperty(description = "Indicating whether the device is plugged in to a power source. Can be USB, AC or UNKNOWN")
    public String BatteryPlugged() {
        return this.plugged;
    }

    @SimpleProperty(description = "Returns battery percentage level")
    public int BatteryLevel() {
        return this.level;
    }

    @SimpleProperty(description = "Returns battery health. It can be: COLD, DEAD, GOOD, OVERHEAT, OVER_VOLTAGE, UNKNOWN")
    public String BatteryHealth() {
        return this.health;
    }

    @SimpleProperty(description = "Starts or stops monitoring battery data. StartMonitoring only when you need to get information.")
    @DesignerProperty(defaultValue = "False", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void StartMonitoring(boolean shouldMonitor) {
        this.isMonitoring = shouldMonitor;
        if (this.isMonitoring) {
            IntentFilter batteryFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
            this.container.$context().registerReceiver(this.batteryInfoReceiver, batteryFilter);
        } else {
            stopMonitoring();
        }
    }

    @Override // com.google.appinventor.components.runtime.OnDestroyListener
    public void onDestroy() {
        stopMonitoring();
    }

    @Override // com.google.appinventor.components.runtime.OnResumeListener
    public void onResume() {
        StartMonitoring(this.isMonitoring);
    }

    @Override // com.google.appinventor.components.runtime.OnStopListener
    public void onStop() {
        stopMonitoring();
    }

    private void stopMonitoring() {
        this.isMonitoring = false;
        if (this.batteryInfoReceiver != null) {
            try {
                this.container.$context().unregisterReceiver(this.batteryInfoReceiver);
            } catch (Exception e) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String convHealth(int health) {
        switch (health) {
            case 1:
                return "UNKNOWN";
            case 2:
                return "GOOD";
            case 3:
                return "OVERHEAT";
            case 4:
                return "DEAD";
            case 5:
                return "OVER_VOLTAGE";
            case 6:
                return "UNSPECIFIED_FAILURE";
            case 7:
                return "COLD";
            default:
                return "UNKNOWN";
        }
    }
}
