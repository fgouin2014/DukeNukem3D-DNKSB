package com.google.android.gms.tasks;

import android.support.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
class zzg<TResult> {
    private Queue<zzf<TResult>> zzbLD;
    private boolean zzbLE;
    private final Object zzrN = new Object();

    zzg() {
    }

    public void zza(@NonNull Task<TResult> task) {
        zzf<TResult> zzfVarPoll;
        synchronized (this.zzrN) {
            if (this.zzbLD == null || this.zzbLE) {
                return;
            }
            this.zzbLE = true;
            while (true) {
                synchronized (this.zzrN) {
                    zzfVarPoll = this.zzbLD.poll();
                    if (zzfVarPoll == null) {
                        this.zzbLE = false;
                        return;
                    }
                }
                zzfVarPoll.onComplete(task);
            }
        }
    }

    public void zza(@NonNull zzf<TResult> zzfVar) {
        synchronized (this.zzrN) {
            if (this.zzbLD == null) {
                this.zzbLD = new ArrayDeque();
            }
            this.zzbLD.add(zzfVar);
        }
    }
}
