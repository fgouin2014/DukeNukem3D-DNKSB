package com.google.android.gms.internal;

import com.google.android.gms.internal.zzet;
import gnu.expr.Declaration;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public class zzei extends zzet.zza {
    private Object zzrN = new Object();
    private final Random zzzI = new Random();
    private long zzzJ;

    public zzei() {
        zzeQ();
    }

    @Override // com.google.android.gms.internal.zzet
    public long getValue() {
        return this.zzzJ;
    }

    public void zzeQ() {
        synchronized (this.zzrN) {
            int i = 3;
            long jNextInt = 0;
            while (true) {
                i--;
                if (i <= 0) {
                    break;
                }
                jNextInt = ((long) this.zzzI.nextInt()) + Declaration.VOLATILE_ACCESS;
                if (jNextInt != this.zzzJ && jNextInt != 0) {
                    break;
                }
            }
            this.zzzJ = jNextInt;
        }
    }
}
