package com.google.android.gms.internal;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.internal.zzel;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public final class zzdv extends zzel.zza {
    private final AdListener zzyE;

    public zzdv(AdListener adListener) {
        this.zzyE = adListener;
    }

    @Override // com.google.android.gms.internal.zzel
    public void onAdClosed() {
        this.zzyE.onAdClosed();
    }

    @Override // com.google.android.gms.internal.zzel
    public void onAdFailedToLoad(int i) {
        this.zzyE.onAdFailedToLoad(i);
    }

    @Override // com.google.android.gms.internal.zzel
    public void onAdLeftApplication() {
        this.zzyE.onAdLeftApplication();
    }

    @Override // com.google.android.gms.internal.zzel
    public void onAdLoaded() {
        this.zzyE.onAdLoaded();
    }

    @Override // com.google.android.gms.internal.zzel
    public void onAdOpened() {
        this.zzyE.onAdOpened();
    }
}
