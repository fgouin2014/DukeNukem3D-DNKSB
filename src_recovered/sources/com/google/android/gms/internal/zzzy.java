package com.google.android.gms.internal;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes2.dex */
public class zzzy implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    public final Api<?> zzawb;
    private final int zzazb;
    private zzzz zzazc;

    public zzzy(Api<?> api, int i) {
        this.zzawb = api;
        this.zzazb = i;
    }

    private void zzvi() {
        com.google.android.gms.common.internal.zzac.zzb(this.zzazc, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnected(@Nullable Bundle bundle) {
        zzvi();
        this.zzazc.onConnected(bundle);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        zzvi();
        this.zzazc.zza(connectionResult, this.zzawb, this.zzazb);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnectionSuspended(int i) {
        zzvi();
        this.zzazc.onConnectionSuspended(i);
    }

    public void zza(zzzz zzzzVar) {
        this.zzazc = zzzzVar;
    }
}
