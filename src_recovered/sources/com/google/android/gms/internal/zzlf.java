package com.google.android.gms.internal;

import android.app.Activity;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dynamic.zzg;
import com.google.android.gms.internal.zzla;
import com.google.android.gms.internal.zzlb;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public final class zzlf extends com.google.android.gms.dynamic.zzg<zzlb> {
    public zzlf() {
        super("com.google.android.gms.ads.InAppPurchaseManagerCreatorImpl");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.dynamic.zzg
    /* JADX INFO: renamed from: zzac, reason: merged with bridge method [inline-methods] */
    public zzlb zzc(IBinder iBinder) {
        return zzlb.zza.zzZ(iBinder);
    }

    public zzla zzg(Activity activity) {
        try {
            return zzla.zza.zzY(zzaT(activity).zzp(com.google.android.gms.dynamic.zze.zzA(activity)));
        } catch (RemoteException e) {
            zzpy.zzc("Could not create remote InAppPurchaseManager.", e);
            return null;
        } catch (zzg.zza e2) {
            zzpy.zzc("Could not create remote InAppPurchaseManager.", e2);
            return null;
        }
    }
}
