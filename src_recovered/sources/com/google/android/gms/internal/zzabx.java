package com.google.android.gms.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes2.dex */
public final class zzabx {
    public static final Api.zzf<zzacb> zzahc = new Api.zzf<>();
    private static final Api.zza<zzacb, Api.ApiOptions.NoOptions> zzahd = new Api.zza<zzacb, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.internal.zzabx.1
        @Override // com.google.android.gms.common.api.Api.zza
        /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
        public zzacb zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzacb(context, looper, zzgVar, connectionCallbacks, onConnectionFailedListener);
        }
    };
    public static final Api<Api.ApiOptions.NoOptions> API = new Api<>("Common.API", zzahd, zzahc);
    public static final zzaby zzaFp = new zzabz();
}
