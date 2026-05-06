package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dynamic.zzg;
import com.google.android.gms.internal.zzep;
import com.google.android.gms.internal.zzeq;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public class zzdx extends com.google.android.gms.dynamic.zzg<zzeq> {
    public zzdx() {
        super("com.google.android.gms.ads.AdManagerCreatorImpl");
    }

    public zzep zza(Context context, zzec zzecVar, String str, zzjs zzjsVar, int i) {
        try {
            return zzep.zza.zzq(zzaT(context).zza(com.google.android.gms.dynamic.zze.zzA(context), zzecVar, str, zzjsVar, 10084000, i));
        } catch (RemoteException | zzg.zza e) {
            zzpy.zza("Could not create remote AdManager.", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.dynamic.zzg
    /* JADX INFO: renamed from: zzk, reason: merged with bridge method [inline-methods] */
    public zzeq zzc(IBinder iBinder) {
        return zzeq.zza.zzr(iBinder);
    }
}
