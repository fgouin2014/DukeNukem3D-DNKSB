package com.google.android.gms.internal;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.internal.zzaaz;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzaaf<L> implements zzaaz.zzc<L> {
    private final DataHolder zzazI;

    protected zzaaf(DataHolder dataHolder) {
        this.zzazI = dataHolder;
    }

    protected abstract void zza(L l, DataHolder dataHolder);

    @Override // com.google.android.gms.internal.zzaaz.zzc
    public final void zzs(L l) {
        zza(l, this.zzazI);
    }

    @Override // com.google.android.gms.internal.zzaaz.zzc
    public void zzvy() {
        if (this.zzazI != null) {
            this.zzazI.close();
        }
    }
}
