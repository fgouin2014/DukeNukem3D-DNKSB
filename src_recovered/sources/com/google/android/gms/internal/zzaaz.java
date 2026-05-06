package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaaz<L> {
    private volatile L mListener;
    private final zza zzaBy;
    private final zzb<L> zzaBz;

    private final class zza extends Handler {
        public zza(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            com.google.android.gms.common.internal.zzac.zzas(message.what == 1);
            zzaaz.this.zzb((zzc) message.obj);
        }
    }

    public static final class zzb<L> {
        private final L mListener;
        private final String zzaBB;

        zzb(L l, String str) {
            this.mListener = l;
            this.zzaBB = str;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (!(obj instanceof zzb)) {
                    return false;
                }
                zzb zzbVar = (zzb) obj;
                if (this.mListener != zzbVar.mListener || !this.zzaBB.equals(zzbVar.zzaBB)) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            return (System.identityHashCode(this.mListener) * 31) + this.zzaBB.hashCode();
        }
    }

    public interface zzc<L> {
        void zzs(L l);

        void zzvy();
    }

    zzaaz(@NonNull Looper looper, @NonNull L l, @NonNull String str) {
        this.zzaBy = new zza(looper);
        this.mListener = (L) com.google.android.gms.common.internal.zzac.zzb(l, "Listener must not be null");
        this.zzaBz = new zzb<>(l, com.google.android.gms.common.internal.zzac.zzdv(str));
    }

    public void clear() {
        this.mListener = null;
    }

    public void zza(zzc<? super L> zzcVar) {
        com.google.android.gms.common.internal.zzac.zzb(zzcVar, "Notifier must not be null");
        this.zzaBy.sendMessage(this.zzaBy.obtainMessage(1, zzcVar));
    }

    void zzb(zzc<? super L> zzcVar) {
        L l = this.mListener;
        if (l == null) {
            zzcVar.zzvy();
            return;
        }
        try {
            zzcVar.zzs(l);
        } catch (RuntimeException e) {
            zzcVar.zzvy();
            throw e;
        }
    }

    @NonNull
    public zzb<L> zzwp() {
        return this.zzaBz;
    }
}
