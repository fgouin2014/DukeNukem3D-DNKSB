package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dynamic.zzg;
import com.google.android.gms.internal.zzen;
import com.google.android.gms.internal.zzeo;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public final class zzdw extends com.google.android.gms.dynamic.zzg<zzeo> {
    public zzdw() {
        super("com.google.android.gms.ads.AdLoaderBuilderCreatorImpl");
    }

    public zzen zza(Context context, String str, zzjs zzjsVar) {
        try {
            return zzen.zza.zzo(zzaT(context).zza(com.google.android.gms.dynamic.zze.zzA(context), str, zzjsVar, 10084000));
        } catch (RemoteException e) {
            zzpy.zzc("Could not create remote builder for AdLoader.", e);
            return null;
        } catch (zzg.zza e2) {
            zzpy.zzc("Could not create remote builder for AdLoader.", e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.dynamic.zzg
    /* JADX INFO: renamed from: zzj, reason: merged with bridge method [inline-methods] */
    public zzeo zzc(IBinder iBinder) {
        return zzeo.zza.zzp(iBinder);
    }
}
