package com.google.android.gms.internal;

import com.google.android.gms.ads.purchase.InAppPurchaseListener;
import com.google.android.gms.internal.zzkz;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public final class zzle extends zzkz.zza {
    private final InAppPurchaseListener zzAa;

    public zzle(InAppPurchaseListener inAppPurchaseListener) {
        this.zzAa = inAppPurchaseListener;
    }

    @Override // com.google.android.gms.internal.zzkz
    public void zza(zzky zzkyVar) {
        this.zzAa.onInAppPurchaseRequested(new zzlh(zzkyVar));
    }
}
