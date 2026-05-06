package com.google.android.gms.internal;

import com.google.android.gms.ads.purchase.PlayStorePurchaseListener;
import com.google.android.gms.internal.zzld;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public final class zzli extends zzld.zza {
    private final PlayStorePurchaseListener zzAc;

    public zzli(PlayStorePurchaseListener playStorePurchaseListener) {
        this.zzAc = playStorePurchaseListener;
    }

    @Override // com.google.android.gms.internal.zzld
    public boolean isValidPurchase(String str) {
        return this.zzAc.isValidPurchase(str);
    }

    @Override // com.google.android.gms.internal.zzld
    public void zza(zzlc zzlcVar) {
        this.zzAc.onInAppPurchaseFinished(new zzlg(zzlcVar));
    }
}
