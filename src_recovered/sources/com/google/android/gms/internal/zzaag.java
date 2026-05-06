package com.google.android.gms.internal;

import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzaag implements Releasable, Result {
    protected final Status zzahq;
    protected final DataHolder zzazI;

    protected zzaag(DataHolder dataHolder, Status status) {
        this.zzahq = status;
        this.zzazI = dataHolder;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.zzahq;
    }

    @Override // com.google.android.gms.common.api.Releasable
    public void release() {
        if (this.zzazI != null) {
            this.zzazI.close();
        }
    }
}
