package com.google.android.gms.internal;

import com.google.android.gms.ads.doubleclick.OnCustomRenderedAdLoadedListener;
import com.google.android.gms.internal.zzgj;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public final class zzgk extends zzgj.zza {
    private final OnCustomRenderedAdLoadedListener zzAb;

    public zzgk(OnCustomRenderedAdLoadedListener onCustomRenderedAdLoadedListener) {
        this.zzAb = onCustomRenderedAdLoadedListener;
    }

    @Override // com.google.android.gms.internal.zzgj
    public void zza(zzgi zzgiVar) {
        this.zzAb.onCustomRenderedAdLoaded(new zzgh(zzgiVar));
    }
}
