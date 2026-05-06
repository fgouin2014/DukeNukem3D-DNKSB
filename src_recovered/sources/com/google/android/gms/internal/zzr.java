package com.google.android.gms.internal;

/* JADX INFO: loaded from: classes2.dex */
public class zzr extends Exception {
    private long zzA;
    public final zzi zzah;

    public zzr() {
        this.zzah = null;
    }

    public zzr(zzi zziVar) {
        this.zzah = zziVar;
    }

    public zzr(Throwable th) {
        super(th);
        this.zzah = null;
    }

    void zza(long j) {
        this.zzA = j;
    }
}
