package com.google.android.gms.common.internal;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DowngradeableSafeParcel extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    private static final Object zzaEi = new Object();
    private static ClassLoader zzaEj = null;
    private static Integer zzaEk = null;
    private boolean zzaEl = false;

    protected static boolean zzdp(String str) {
        zzxn();
        return true;
    }

    protected static ClassLoader zzxn() {
        synchronized (zzaEi) {
        }
        return null;
    }

    protected static Integer zzxo() {
        synchronized (zzaEi) {
        }
        return null;
    }
}
