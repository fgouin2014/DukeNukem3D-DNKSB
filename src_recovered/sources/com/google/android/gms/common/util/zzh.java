package com.google.android.gms.common.util;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public class zzh implements zze {
    private static zzh zzaGK = new zzh();

    private zzh() {
    }

    public static zze zzyv() {
        return zzaGK;
    }

    @Override // com.google.android.gms.common.util.zze
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // com.google.android.gms.common.util.zze
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.gms.common.util.zze
    public long nanoTime() {
        return System.nanoTime();
    }
}
