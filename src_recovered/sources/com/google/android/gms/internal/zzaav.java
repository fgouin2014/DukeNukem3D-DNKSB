package com.google.android.gms.internal;

import android.app.Activity;
import android.support.v4.app.FragmentActivity;

/* JADX INFO: loaded from: classes2.dex */
public class zzaav {
    private final Object zzaBr;

    public zzaav(Activity activity) {
        com.google.android.gms.common.internal.zzac.zzb(activity, "Activity must not be null");
        com.google.android.gms.common.internal.zzac.zzb(com.google.android.gms.common.util.zzs.zzyx() || (activity instanceof FragmentActivity), "This Activity is not supported before platform version 11 (3.0 Honeycomb). Please use FragmentActivity instead.");
        this.zzaBr = activity;
    }

    public boolean zzwl() {
        return this.zzaBr instanceof FragmentActivity;
    }

    public Activity zzwm() {
        return (Activity) this.zzaBr;
    }

    public FragmentActivity zzwn() {
        return (FragmentActivity) this.zzaBr;
    }
}
