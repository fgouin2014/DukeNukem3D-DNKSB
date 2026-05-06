package com.google.android.gms.internal;

import com.google.android.gms.internal.zzbun;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbun<M extends zzbun<M>> extends zzbut {
    protected zzbup zzcrX;

    public final <T> T zza(zzbuo<M, T> zzbuoVar) {
        zzbuq zzbuqVarZzqx;
        if (this.zzcrX == null || (zzbuqVarZzqx = this.zzcrX.zzqx(zzbuw.zzqB(zzbuoVar.tag))) == null) {
            return null;
        }
        return (T) zzbuqVarZzqx.zzb(zzbuoVar);
    }

    @Override // com.google.android.gms.internal.zzbut
    public void zza(zzbum zzbumVar) throws IOException {
        if (this.zzcrX == null) {
            return;
        }
        for (int i = 0; i < this.zzcrX.size(); i++) {
            this.zzcrX.zzqy(i).zza(zzbumVar);
        }
    }

    protected final boolean zza(zzbul zzbulVar, int i) throws IOException {
        int position = zzbulVar.getPosition();
        if (!zzbulVar.zzqh(i)) {
            return false;
        }
        int iZzqB = zzbuw.zzqB(i);
        zzbuv zzbuvVar = new zzbuv(i, zzbulVar.zzE(position, zzbulVar.getPosition() - position));
        zzbuq zzbuqVarZzqx = null;
        if (this.zzcrX == null) {
            this.zzcrX = new zzbup();
        } else {
            zzbuqVarZzqx = this.zzcrX.zzqx(iZzqB);
        }
        if (zzbuqVarZzqx == null) {
            zzbuqVarZzqx = new zzbuq();
            this.zzcrX.zza(iZzqB, zzbuqVarZzqx);
        }
        zzbuqVarZzqx.zza(zzbuvVar);
        return true;
    }

    @Override // com.google.android.gms.internal.zzbut
    /* JADX INFO: renamed from: zzacN, reason: merged with bridge method [inline-methods] */
    public M clone() throws CloneNotSupportedException {
        M m = (M) super.clone();
        zzbur.zza(this, m);
        return m;
    }

    @Override // com.google.android.gms.internal.zzbut
    /* JADX INFO: renamed from: zzacO */
    public /* synthetic */ zzbut clone() throws CloneNotSupportedException {
        return (zzbun) clone();
    }

    @Override // com.google.android.gms.internal.zzbut
    protected int zzv() {
        if (this.zzcrX == null) {
            return 0;
        }
        int iZzv = 0;
        for (int i = 0; i < this.zzcrX.size(); i++) {
            iZzv += this.zzcrX.zzqy(i).zzv();
        }
        return iZzv;
    }
}
