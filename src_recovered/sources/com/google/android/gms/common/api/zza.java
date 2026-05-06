package com.google.android.gms.common.api;

import android.support.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class zza extends Exception {
    protected final Status zzahq;

    public zza(@NonNull Status status) {
        super(status.getStatusMessage());
        this.zzahq = status;
    }
}
