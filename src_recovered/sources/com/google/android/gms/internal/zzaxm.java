package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaxm {
    public static final Api.zzf<zzaxy> zzahc = new Api.zzf<>();
    public static final Api.zzf<zzaxy> zzbCd = new Api.zzf<>();
    public static final Api.zza<zzaxy, zzaxo> zzahd = new Api.zza<zzaxy, zzaxo>() { // from class: com.google.android.gms.internal.zzaxm.1
        @Override // com.google.android.gms.common.api.Api.zza
        public zzaxy zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, zzaxo zzaxoVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzaxy(context, looper, true, zzgVar, zzaxoVar == null ? zzaxo.zzbCg : zzaxoVar, connectionCallbacks, onConnectionFailedListener);
        }
    };
    static final Api.zza<zzaxy, zza> zzbCe = new Api.zza<zzaxy, zza>() { // from class: com.google.android.gms.internal.zzaxm.2
        @Override // com.google.android.gms.common.api.Api.zza
        public zzaxy zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, zza zzaVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzaxy(context, looper, false, zzgVar, zzaVar.zzOd(), connectionCallbacks, onConnectionFailedListener);
        }
    };
    public static final Scope zzajd = new Scope(Scopes.PROFILE);
    public static final Scope zzaje = new Scope("email");
    public static final Api<zzaxo> API = new Api<>("SignIn.API", zzahd, zzahc);
    public static final Api<zza> zzaJq = new Api<>("SignIn.INTERNAL_API", zzbCe, zzbCd);

    public static class zza implements Api.ApiOptions.HasOptions {
        private final Bundle zzbCf;

        public Bundle zzOd() {
            return this.zzbCf;
        }
    }
}
