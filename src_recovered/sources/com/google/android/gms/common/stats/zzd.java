package com.google.android.gms.common.stats;

import android.support.v4.util.SimpleArrayMap;

/* JADX INFO: loaded from: classes2.dex */
public class zzd {
    private final long zzaGr;
    private final int zzaGs;
    private final SimpleArrayMap<String, Long> zzaGt;

    public zzd() {
        this.zzaGr = 60000L;
        this.zzaGs = 10;
        this.zzaGt = new SimpleArrayMap<>(10);
    }

    public zzd(int i, long j) {
        this.zzaGr = j;
        this.zzaGs = i;
        this.zzaGt = new SimpleArrayMap<>();
    }
}
