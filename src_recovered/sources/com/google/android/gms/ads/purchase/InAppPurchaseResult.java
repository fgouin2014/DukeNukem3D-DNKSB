package com.google.android.gms.ads.purchase;

import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
public interface InAppPurchaseResult {
    void finishPurchase();

    String getProductId();

    Intent getPurchaseData();

    int getResultCode();

    boolean isVerified();
}
