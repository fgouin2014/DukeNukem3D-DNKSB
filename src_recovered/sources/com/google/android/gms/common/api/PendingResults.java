package com.google.android.gms.common.api;

import android.os.Looper;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzabc;
import com.google.android.gms.internal.zzabl;
import com.google.android.gms.internal.zzzx;

/* JADX INFO: loaded from: classes2.dex */
public final class PendingResults {

    private static final class zza<R extends Result> extends zzzx<R> {
        private final R zzayc;

        public zza(R r) {
            super(Looper.getMainLooper());
            this.zzayc = r;
        }

        @Override // com.google.android.gms.internal.zzzx
        protected R zzc(Status status) {
            if (status.getStatusCode() != this.zzayc.getStatus().getStatusCode()) {
                throw new UnsupportedOperationException("Creating failed results is not supported");
            }
            return this.zzayc;
        }
    }

    private static final class zzb<R extends Result> extends zzzx<R> {
        private final R zzayd;

        public zzb(GoogleApiClient googleApiClient, R r) {
            super(googleApiClient);
            this.zzayd = r;
        }

        @Override // com.google.android.gms.internal.zzzx
        protected R zzc(Status status) {
            return this.zzayd;
        }
    }

    private static final class zzc<R extends Result> extends zzzx<R> {
        public zzc(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override // com.google.android.gms.internal.zzzx
        protected R zzc(Status status) {
            throw new UnsupportedOperationException("Creating failed results is not supported");
        }
    }

    private PendingResults() {
    }

    public static PendingResult<Status> canceledPendingResult() {
        zzabl zzablVar = new zzabl(Looper.getMainLooper());
        zzablVar.cancel();
        return zzablVar;
    }

    public static <R extends Result> PendingResult<R> canceledPendingResult(R r) {
        zzac.zzb(r, "Result must not be null");
        zzac.zzb(r.getStatus().getStatusCode() == 16, "Status code must be CommonStatusCodes.CANCELED");
        zza zzaVar = new zza(r);
        zzaVar.cancel();
        return zzaVar;
    }

    public static <R extends Result> OptionalPendingResult<R> immediatePendingResult(R r) {
        zzac.zzb(r, "Result must not be null");
        zzc zzcVar = new zzc(null);
        zzcVar.zzb(r);
        return new zzabc(zzcVar);
    }

    public static PendingResult<Status> immediatePendingResult(Status status) {
        zzac.zzb(status, "Result must not be null");
        zzabl zzablVar = new zzabl(Looper.getMainLooper());
        zzablVar.zzb(status);
        return zzablVar;
    }

    public static <R extends Result> PendingResult<R> zza(R r, GoogleApiClient googleApiClient) {
        zzac.zzb(r, "Result must not be null");
        zzac.zzb(!r.getStatus().isSuccess(), "Status code must not be SUCCESS");
        zzb zzbVar = new zzb(googleApiClient, r);
        zzbVar.zzb(r);
        return zzbVar;
    }

    public static PendingResult<Status> zza(Status status, GoogleApiClient googleApiClient) {
        zzac.zzb(status, "Result must not be null");
        zzabl zzablVar = new zzabl(googleApiClient);
        zzablVar.zzb(status);
        return zzablVar;
    }

    public static <R extends Result> OptionalPendingResult<R> zzb(R r, GoogleApiClient googleApiClient) {
        zzac.zzb(r, "Result must not be null");
        zzc zzcVar = new zzc(googleApiClient);
        zzcVar.zzb(r);
        return new zzabc(zzcVar);
    }
}
