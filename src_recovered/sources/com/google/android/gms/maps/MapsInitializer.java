package com.google.android.gms.maps;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.maps.internal.zzai;
import com.google.android.gms.maps.internal.zzc;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class MapsInitializer {
    private static boolean zzpW = false;

    private MapsInitializer() {
    }

    public static int initialize(Context context) {
        int i = 0;
        synchronized (MapsInitializer.class) {
            try {
                zzac.zzb(context, "Context is null");
                if (!zzpW) {
                    try {
                        zza(zzai.zzbq(context));
                        zzpW = true;
                    } catch (GooglePlayServicesNotAvailableException e) {
                        i = e.errorCode;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public static void zza(zzc zzcVar) {
        try {
            CameraUpdateFactory.zza(zzcVar.zzIQ());
            BitmapDescriptorFactory.zza(zzcVar.zzIR());
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}
