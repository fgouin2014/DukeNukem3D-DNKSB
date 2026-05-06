package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.ads.reward.RewardItem;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public class zznu implements RewardItem {
    private final zznq zzUJ;

    public zznu(zznq zznqVar) {
        this.zzUJ = zznqVar;
    }

    @Override // com.google.android.gms.ads.reward.RewardItem
    public int getAmount() {
        if (this.zzUJ == null) {
            return 0;
        }
        try {
            return this.zzUJ.getAmount();
        } catch (RemoteException e) {
            zzpy.zzc("Could not forward getAmount to RewardItem", e);
            return 0;
        }
    }

    @Override // com.google.android.gms.ads.reward.RewardItem
    public String getType() {
        if (this.zzUJ == null) {
            return null;
        }
        try {
            return this.zzUJ.getType();
        } catch (RemoteException e) {
            zzpy.zzc("Could not forward getType to RewardItem", e);
            return null;
        }
    }
}
