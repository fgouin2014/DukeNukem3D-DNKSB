package com.google.android.gms.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzzv;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzaca<R extends Result> extends zzzv.zza<R, zzacb> {

    static abstract class zza extends zzaca<Status> {
        public zza(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override // com.google.android.gms.internal.zzzx
        /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
        public Status zzc(Status status) {
            return status;
        }
    }

    public zzaca(GoogleApiClient googleApiClient) {
        super(zzabx.API, googleApiClient);
    }
}
