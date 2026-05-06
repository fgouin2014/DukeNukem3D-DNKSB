package com.google.android.gms.internal;

import android.app.Activity;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dynamic.zzg;
import com.google.android.gms.internal.zzkr;
import com.google.android.gms.internal.zzks;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public final class zzkq extends com.google.android.gms.dynamic.zzg<zzks> {
    public zzkq() {
        super("com.google.android.gms.ads.AdOverlayCreatorImpl");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.dynamic.zzg
    /* JADX INFO: renamed from: zzS, reason: merged with bridge method [inline-methods] */
    public zzks zzc(IBinder iBinder) {
        return zzks.zza.zzU(iBinder);
    }

    public zzkr zzf(Activity activity) {
        try {
            return zzkr.zza.zzT(zzaT(activity).zzo(com.google.android.gms.dynamic.zze.zzA(activity)));
        } catch (RemoteException e) {
            zzpy.zzc("Could not create remote AdOverlay.", e);
            return null;
        } catch (zzg.zza e2) {
            zzpy.zzc("Could not create remote AdOverlay.", e2);
            return null;
        }
    }
}
