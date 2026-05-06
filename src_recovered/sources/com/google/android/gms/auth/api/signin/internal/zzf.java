package com.google.android.gms.auth.api.signin.internal;

/* JADX INFO: loaded from: classes2.dex */
public class zzf {
    static int zzajy = 31;
    private int zzajz = 1;

    public zzf zzad(boolean z) {
        this.zzajz = (z ? 1 : 0) + (zzajy * this.zzajz);
        return this;
    }

    public zzf zzq(Object obj) {
        this.zzajz = (obj == null ? 0 : obj.hashCode()) + (zzajy * this.zzajz);
        return this;
    }

    public int zzqV() {
        return this.zzajz;
    }
}
