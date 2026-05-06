package com.google.android.gms.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.internal.zzzv;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public class zzaak implements zzaam {
    private final zzaan zzazK;

    public zzaak(zzaan zzaanVar) {
        this.zzazK = zzaanVar;
    }

    @Override // com.google.android.gms.internal.zzaam
    public void begin() {
        this.zzazK.zzvQ();
        this.zzazK.zzazd.zzaAs = Collections.emptySet();
    }

    @Override // com.google.android.gms.internal.zzaam
    public void connect() {
        this.zzazK.zzvO();
    }

    @Override // com.google.android.gms.internal.zzaam
    public boolean disconnect() {
        return true;
    }

    @Override // com.google.android.gms.internal.zzaam
    public void onConnected(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.zzaam
    public void onConnectionSuspended(int i) {
    }

    @Override // com.google.android.gms.internal.zzaam
    public <A extends Api.zzb, R extends Result, T extends zzzv.zza<R, A>> T zza(T t) {
        this.zzazK.zzazd.zzaAl.add(t);
        return t;
    }

    @Override // com.google.android.gms.internal.zzaam
    public void zza(ConnectionResult connectionResult, Api<?> api, int i) {
    }

    @Override // com.google.android.gms.internal.zzaam
    public <A extends Api.zzb, T extends zzzv.zza<? extends Result, A>> T zzb(T t) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }
}
