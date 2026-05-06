package com.google.android.gms.internal;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzbuv {
    final int tag;
    final byte[] zzcsh;

    zzbuv(int i, byte[] bArr) {
        this.tag = i;
        this.zzcsh = bArr;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof zzbuv)) {
                return false;
            }
            zzbuv zzbuvVar = (zzbuv) obj;
            if (this.tag != zzbuvVar.tag || !Arrays.equals(this.zzcsh, zzbuvVar.zzcsh)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return ((this.tag + 527) * 31) + Arrays.hashCode(this.zzcsh);
    }

    void zza(zzbum zzbumVar) throws IOException {
        zzbumVar.zzqt(this.tag);
        zzbumVar.zzah(this.zzcsh);
    }

    int zzv() {
        return zzbum.zzqu(this.tag) + 0 + this.zzcsh.length;
    }
}
