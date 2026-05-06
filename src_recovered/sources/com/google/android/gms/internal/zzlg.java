package com.google.android.gms.internal;

import android.content.Intent;
import android.os.RemoteException;
import com.google.android.gms.ads.purchase.InAppPurchaseResult;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public class zzlg implements InAppPurchaseResult {
    private final zzlc zzPm;

    public zzlg(zzlc zzlcVar) {
        this.zzPm = zzlcVar;
    }

    @Override // com.google.android.gms.ads.purchase.InAppPurchaseResult
    public void finishPurchase() {
        try {
            this.zzPm.finishPurchase();
        } catch (RemoteException e) {
            zzpy.zzc("Could not forward finishPurchase to InAppPurchaseResult", e);
        }
    }

    @Override // com.google.android.gms.ads.purchase.InAppPurchaseResult
    public String getProductId() {
        try {
            return this.zzPm.getProductId();
        } catch (RemoteException e) {
            zzpy.zzc("Could not forward getProductId to InAppPurchaseResult", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.purchase.InAppPurchaseResult
    public Intent getPurchaseData() {
        try {
            return this.zzPm.getPurchaseData();
        } catch (RemoteException e) {
            zzpy.zzc("Could not forward getPurchaseData to InAppPurchaseResult", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.purchase.InAppPurchaseResult
    public int getResultCode() {
        try {
            return this.zzPm.getResultCode();
        } catch (RemoteException e) {
            zzpy.zzc("Could not forward getPurchaseData to InAppPurchaseResult", e);
            return 0;
        }
    }

    @Override // com.google.android.gms.ads.purchase.InAppPurchaseResult
    public boolean isVerified() {
        try {
            return this.zzPm.isVerified();
        } catch (RemoteException e) {
            zzpy.zzc("Could not forward isVerified to InAppPurchaseResult", e);
            return false;
        }
    }
}
