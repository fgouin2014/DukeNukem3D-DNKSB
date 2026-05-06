package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zzacd;

/* JADX INFO: loaded from: classes2.dex */
public class zzacb extends com.google.android.gms.common.internal.zzl<zzacd> {
    public zzacb(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, 39, zzgVar, connectionCallbacks, onConnectionFailedListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzf
    /* JADX INFO: renamed from: zzbz, reason: merged with bridge method [inline-methods] */
    public zzacd zzh(IBinder iBinder) {
        return zzacd.zza.zzbB(iBinder);
    }

    @Override // com.google.android.gms.common.internal.zzf
    public String zzeu() {
        return "com.google.android.gms.common.service.START";
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzev() {
        return "com.google.android.gms.common.internal.service.ICommonService";
    }
}
