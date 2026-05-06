package com.google.android.gms.internal;

import android.os.Process;

/* JADX INFO: loaded from: classes2.dex */
class zzacv implements Runnable {
    private final int mPriority;
    private final Runnable zzv;

    public zzacv(Runnable runnable, int i) {
        this.zzv = runnable;
        this.mPriority = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        Process.setThreadPriority(this.mPriority);
        this.zzv.run();
    }
}
