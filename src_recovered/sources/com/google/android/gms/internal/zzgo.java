package com.google.android.gms.internal;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.internal.zzgz;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public class zzgo extends zzgz.zza {
    private final Uri mUri;
    private final Drawable zzFQ;
    private final double zzFR;

    public zzgo(Drawable drawable, Uri uri, double d) {
        this.zzFQ = drawable;
        this.mUri = uri;
        this.zzFR = d;
    }

    @Override // com.google.android.gms.internal.zzgz
    public double getScale() {
        return this.zzFR;
    }

    @Override // com.google.android.gms.internal.zzgz
    public Uri getUri() throws RemoteException {
        return this.mUri;
    }

    @Override // com.google.android.gms.internal.zzgz
    public com.google.android.gms.dynamic.zzd zzfK() throws RemoteException {
        return com.google.android.gms.dynamic.zze.zzA(this.zzFQ);
    }
}
