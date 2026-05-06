package com.google.android.gms.internal;

import android.os.Looper;
import android.support.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.internal.zzzv;

/* JADX INFO: loaded from: classes2.dex */
public class zzaaq<O extends Api.ApiOptions> extends zzaah {
    private final com.google.android.gms.common.api.zzc<O> zzaBl;

    public zzaaq(com.google.android.gms.common.api.zzc<O> zzcVar) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.zzaBl = zzcVar;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public Looper getLooper() {
        return this.zzaBl.getLooper();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public <A extends Api.zzb, R extends Result, T extends zzzv.zza<R, A>> T zza(@NonNull T t) {
        return (T) this.zzaBl.doRead(t);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void zza(zzabp zzabpVar) {
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public <A extends Api.zzb, T extends zzzv.zza<? extends Result, A>> T zzb(@NonNull T t) {
        return (T) this.zzaBl.doWrite(t);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void zzb(zzabp zzabpVar) {
    }
}
