package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dynamic.zzg;
import com.google.android.gms.internal.zznr;
import com.google.android.gms.internal.zzns;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public class zznv extends com.google.android.gms.dynamic.zzg<zzns> {
    public zznv() {
        super("com.google.android.gms.ads.reward.RewardedVideoAdCreatorImpl");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.dynamic.zzg
    /* JADX INFO: renamed from: zzak, reason: merged with bridge method [inline-methods] */
    public zzns zzc(IBinder iBinder) {
        return zzns.zza.zzai(iBinder);
    }

    public zznr zzb(Context context, zzjs zzjsVar) {
        try {
            return zznr.zza.zzah(zzaT(context).zza(com.google.android.gms.dynamic.zze.zzA(context), zzjsVar, 10084000));
        } catch (RemoteException | zzg.zza e) {
            zzpy.zzc("Could not get remote RewardedVideoAd.", e);
            return null;
        }
    }
}
