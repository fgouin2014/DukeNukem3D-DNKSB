package com.google.android.gms.maps.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.maps.internal.zzc;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes2.dex */
public class zzai {
    private static zzc zzboA;
    private static Context zzboz;

    private static Context getRemoteContext(Context context) {
        if (zzboz == null) {
            zzboz = GooglePlayServicesUtil.getRemoteContext(context);
        }
        return zzboz;
    }

    private static <T> T zza(ClassLoader classLoader, String str) {
        try {
            return (T) zze(((ClassLoader) com.google.android.gms.common.internal.zzac.zzw(classLoader)).loadClass(str));
        } catch (ClassNotFoundException e) {
            String strValueOf = String.valueOf(str);
            throw new IllegalStateException(strValueOf.length() != 0 ? "Unable to find dynamic class ".concat(strValueOf) : new String("Unable to find dynamic class "));
        }
    }

    public static zzc zzbq(Context context) throws GooglePlayServicesNotAvailableException {
        com.google.android.gms.common.internal.zzac.zzw(context);
        if (zzboA != null) {
            return zzboA;
        }
        zzbr(context);
        zzboA = zzbs(context);
        try {
            zzboA.zzh(com.google.android.gms.dynamic.zze.zzA(getRemoteContext(context).getResources()), GooglePlayServicesUtil.GOOGLE_PLAY_SERVICES_VERSION_CODE);
            return zzboA;
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    private static void zzbr(Context context) throws GooglePlayServicesNotAvailableException {
        int iIsGooglePlayServicesAvailable = GooglePlayServicesUtil.isGooglePlayServicesAvailable(context);
        switch (iIsGooglePlayServicesAvailable) {
            case 0:
                return;
            default:
                throw new GooglePlayServicesNotAvailableException(iIsGooglePlayServicesAvailable);
        }
    }

    private static zzc zzbs(Context context) {
        Log.i(zzai.class.getSimpleName(), "Making Creator dynamically");
        return zzc.zza.zzdt((IBinder) zza(getRemoteContext(context).getClassLoader(), "com.google.android.gms.maps.internal.CreatorImpl"));
    }

    private static <T> T zze(Class<?> cls) {
        try {
            return (T) cls.newInstance();
        } catch (IllegalAccessException e) {
            String strValueOf = String.valueOf(cls.getName());
            throw new IllegalStateException(strValueOf.length() != 0 ? "Unable to call the default constructor of ".concat(strValueOf) : new String("Unable to call the default constructor of "));
        } catch (InstantiationException e2) {
            String strValueOf2 = String.valueOf(cls.getName());
            throw new IllegalStateException(strValueOf2.length() != 0 ? "Unable to instantiate the dynamic class ".concat(strValueOf2) : new String("Unable to instantiate the dynamic class "));
        }
    }
}
