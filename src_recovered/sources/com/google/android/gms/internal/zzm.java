package com.google.android.gms.internal;

import com.google.android.gms.internal.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzm<T> {
    public final T result;
    public final zzb.zza zzae;
    public final zzr zzaf;
    public boolean zzag;

    public interface zza {
        void zze(zzr zzrVar);
    }

    public interface zzb<T> {
        void zzb(T t);
    }

    private zzm(zzr zzrVar) {
        this.zzag = false;
        this.result = null;
        this.zzae = null;
        this.zzaf = zzrVar;
    }

    private zzm(T t, zzb.zza zzaVar) {
        this.zzag = false;
        this.result = t;
        this.zzae = zzaVar;
        this.zzaf = null;
    }

    public static <T> zzm<T> zza(T t, zzb.zza zzaVar) {
        return new zzm<>(t, zzaVar);
    }

    public static <T> zzm<T> zzd(zzr zzrVar) {
        return new zzm<>(zzrVar);
    }

    public boolean isSuccess() {
        return this.zzaf == null;
    }
}
