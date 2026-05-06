package com.google.appinventor.components.runtime;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.PhoneCallUtil;
import com.google.appinventor.components.runtime.util.YailList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UsesPermissions(permissionNames = "android.permission.CALL_PHONE, android.permission.READ_PHONE_STATE, android.permission.PROCESS_OUTGOING_CALLS")
@DesignerComponent(category = ComponentCategory.SOCIAL, description = "<p>A non-visible component that makes a phone call to the number specified in the <code>PhoneNumber</code> property, which can be set either in the Designer or Blocks Editor. The component has a <code>MakePhoneCall</code> method, enabling the program to launch a phone call.</p><p>Often, this component is used with the <code>ContactPicker</code> component, which lets the user select a contact from the ones stored on the phone and sets the <code>PhoneNumber</code> property to the contact's phone number.</p><p>To directly specify the phone number (e.g., 650-555-1212), set the <code>PhoneNumber</code> property to a Text with the specified digits (e.g., \"6505551212\").  Dashes, dots, and parentheses may be included (e.g., \"(650)-555-1212\") but will be ignored; spaces may not be included.</p><p>This component will also allow you to retrieve such device information such as IMEI, COUNTRY, etc.", iconName = "images/phoneCall.png", nonVisible = true, version = 2)
@SimpleObject
public class PhoneCall extends AndroidNonvisibleComponent implements Component, OnDestroyListener {
    private static final String LOG_TAG = "PhoneCall";
    private final CallStateReceiver callStateReceiver;
    private final Context context;
    private String phoneNumber;

    public PhoneCall(ComponentContainer container) {
        super(container.$form());
        this.context = container.$context();
        this.form.registerForOnDestroy(this);
        PhoneNumber("");
        this.callStateReceiver = new CallStateReceiver();
        registerCallStateMonitor();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String PhoneNumber() {
        return this.phoneNumber;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void PhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @SimpleFunction
    public void MakePhoneCall() {
        PhoneCallUtil.makePhoneCall(this.context, this.phoneNumber);
    }

    @SimpleEvent(description = "Event indicating that a phonecall has started. If status is 1, incoming call is ringing; if status is 2, outgoing call is dialled. phoneNumber is the incoming/outgoing phone number.")
    public void PhoneCallStarted(int status, String phoneNumber) {
        EventDispatcher.dispatchEvent(this, "PhoneCallStarted", Integer.valueOf(status), phoneNumber);
    }

    @SimpleEvent(description = "Event indicating that a phone call has ended. If status is 1, incoming call is missed or rejected; if status is 2, incoming call is answered before hanging up; if status is 3, outgoing call is hung up. phoneNumber is the ended call phone number.")
    public void PhoneCallEnded(int status, String phoneNumber) {
        EventDispatcher.dispatchEvent(this, "PhoneCallEnded", Integer.valueOf(status), phoneNumber);
    }

    @SimpleEvent(description = "Event indicating that an incoming phone call is answered. phoneNumber is the incoming call phone number.")
    public void IncomingCallAnswered(String phoneNumber) {
        EventDispatcher.dispatchEvent(this, "IncomingCallAnswered", phoneNumber);
    }

    private class CallStateReceiver extends BroadcastReceiver {
        private int status = 0;
        private String number = "";

        public CallStateReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.PHONE_STATE".equals(action)) {
                String state = intent.getStringExtra("state");
                if (TelephonyManager.EXTRA_STATE_RINGING.equals(state)) {
                    this.status = 1;
                    this.number = intent.getStringExtra("incoming_number");
                    PhoneCall.this.PhoneCallStarted(1, this.number);
                    return;
                }
                if (TelephonyManager.EXTRA_STATE_OFFHOOK.equals(state)) {
                    if (this.status == 1) {
                        this.status = 3;
                        PhoneCall.this.IncomingCallAnswered(this.number);
                        return;
                    }
                    return;
                }
                if (TelephonyManager.EXTRA_STATE_IDLE.equals(state)) {
                    if (this.status == 1) {
                        PhoneCall.this.PhoneCallEnded(1, this.number);
                    } else if (this.status == 3) {
                        PhoneCall.this.PhoneCallEnded(2, this.number);
                    } else if (this.status == 2) {
                        PhoneCall.this.PhoneCallEnded(3, this.number);
                    }
                    this.status = 0;
                    this.number = "";
                    return;
                }
                return;
            }
            if ("android.intent.action.NEW_OUTGOING_CALL".equals(action)) {
                this.status = 2;
                this.number = intent.getStringExtra("android.intent.extra.PHONE_NUMBER");
                PhoneCall.this.PhoneCallStarted(2, this.number);
            }
        }
    }

    private void registerCallStateMonitor() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.NEW_OUTGOING_CALL");
        intentFilter.addAction("android.intent.action.PHONE_STATE");
        this.context.registerReceiver(this.callStateReceiver, intentFilter);
    }

    private void unregisterCallStateMonitor() {
        this.context.unregisterReceiver(this.callStateReceiver);
    }

    @Override // com.google.appinventor.components.runtime.OnDestroyListener
    public void onDestroy() {
        unregisterCallStateMonitor();
    }

    @SimpleFunction(description = "Returns the unique device ID, for example, the IMEI for GSM and the MEID or ESN for CDMA phones. Return empty if device ID is not available")
    public String GetDeviceId() {
        try {
            TelephonyManager mngr = (TelephonyManager) this.form.getSystemService("phone");
            return mngr.getDeviceId();
        } catch (Exception e) {
            Log.e(LOG_TAG, "Unable to get device id", e);
            return "";
        }
    }

    @SimpleFunction(description = "Retrieves device information such as IMEI, model, etc. If key is passed in, it will return info for the specified key. ")
    public YailList GetDeviceInfo(String key) {
        String key2 = key.toUpperCase().trim();
        TelephonyManager mngr = (TelephonyManager) this.form.getSystemService("phone");
        List<String> aList = new ArrayList<>();
        if (key2.equals("")) {
            aList.add("MODEL=" + Build.MODEL);
            aList.add("MANUFACTURER=" + Build.MANUFACTURER);
            aList.add("DEVICE=" + Build.DEVICE);
            aList.add("PRODUCT=" + Build.PRODUCT);
            aList.add("BRAND=" + Build.BRAND);
            aList.add("HARDWARE=" + Build.HARDWARE);
            aList.add("API=" + Build.VERSION.SDK_INT);
            aList.add("ID=" + Build.ID);
            aList.add("DISPLAY=" + Build.DISPLAY);
            aList.add("FINGERPRINT=" + Build.FINGERPRINT);
            aList.add("IMEI=" + mngr.getDeviceId());
            aList.add("PHONE_NUMBER=" + mngr.getLine1Number());
            aList.add("COUNTRY=" + getNetworkCountry(mngr));
        } else if (key2.contains("IMEI")) {
            aList.add("IMEI=" + mngr.getDeviceId());
        } else if (key2.contains("PHONE")) {
            aList.add("PHONE_NUMBER" + mngr.getLine1Number());
        } else if (key2.equals("MODEL")) {
            aList.add(key2 + "=" + Build.MODEL);
        } else if (key2.equals("MANUFACTURER")) {
            aList.add(key2 + "=" + Build.MANUFACTURER);
        } else if (key2.equals("DEVICE")) {
            aList.add(key2 + "=" + Build.DEVICE);
        } else if (key2.equals("PRODUCT")) {
            aList.add(key2 + "=" + Build.PRODUCT);
        } else if (key2.equals("BRAND")) {
            aList.add(key2 + "=" + Build.BRAND);
        } else if (key2.equals("HARDWARE")) {
            aList.add(key2 + "=" + Build.HARDWARE);
        } else if (key2.equals("API")) {
            aList.add(key2 + "=" + Build.VERSION.SDK);
        } else if (key2.equals("ID")) {
            aList.add(key2 + "=" + Build.ID);
        } else if (key2.equals("DISPLAY")) {
            aList.add(key2 + "=" + Build.DISPLAY);
        } else if (key2.equals("FINGERPRINT")) {
            aList.add(key2 + "=" + Build.FINGERPRINT);
        } else if (key2.equals("COUNTRY")) {
            aList.add(key2 + "=" + getNetworkCountry(mngr));
        } else {
            aList.add(key2 + "=INVALID KEY");
        }
        Collections.sort(aList);
        return YailList.makeList((List) aList);
    }

    private String getNetworkCountry(TelephonyManager telephonyManager) {
        if (telephonyManager.getPhoneType() == 2) {
            String country = telephonyManager.getSimCountryIso();
            return country;
        }
        String country2 = telephonyManager.getNetworkCountryIso();
        return country2;
    }
}
