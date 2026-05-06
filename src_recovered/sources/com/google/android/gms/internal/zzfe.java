package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.zzem;
import com.google.android.gms.internal.zzen;

/* JADX INFO: loaded from: classes2.dex */
public class zzfe extends zzen.zza {
    private zzel zzti;

    private class zza extends zzem.zza {
        private zza() {
        }

        @Override // com.google.android.gms.internal.zzem
        public String getMediationAdapterClassName() throws RemoteException {
            return null;
        }

        @Override // com.google.android.gms.internal.zzem
        public boolean isLoading() throws RemoteException {
            return false;
        }

        @Override // com.google.android.gms.internal.zzem
        public void zzf(zzdy zzdyVar) throws RemoteException {
            zzpy.e("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
            zzpx.zzXU.post(new Runnable() { // from class: com.google.android.gms.internal.zzfe.zza.1
                @Override // java.lang.Runnable
                public void run() {
                    if (zzfe.this.zzti != null) {
                        try {
                            zzfe.this.zzti.onAdFailedToLoad(1);
                        } catch (RemoteException e) {
                            zzpy.zzc("Could not notify onAdFailedToLoad event.", e);
                        }
                    }
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.zzen
    public void zza(zzgw zzgwVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzen
    public void zza(zzhj zzhjVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzen
    public void zza(zzhk zzhkVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzen
    public void zza(String str, zzhm zzhmVar, zzhl zzhlVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzen
    public void zzb(zzel zzelVar) throws RemoteException {
        this.zzti = zzelVar;
    }

    @Override // com.google.android.gms.internal.zzen
    public void zzb(zzet zzetVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzen
    public zzem zzci() throws RemoteException {
        return new zza();
    }
}
