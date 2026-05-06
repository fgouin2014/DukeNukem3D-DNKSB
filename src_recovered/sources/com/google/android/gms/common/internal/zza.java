package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.zzr;

/* JADX INFO: loaded from: classes2.dex */
public class zza extends zzr.zza {
    int zzaDw;

    public static Account zza(zzr zzrVar) {
        Account account = null;
        if (zzrVar != null) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                account = zzrVar.getAccount();
            } catch (RemoteException e) {
                Log.w("AccountAccessor", "Remote account accessor probably died");
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
        return account;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zza) {
            throw new NullPointerException();
        }
        return false;
    }

    @Override // com.google.android.gms.common.internal.zzr
    public Account getAccount() {
        int callingUid = Binder.getCallingUid();
        if (callingUid != this.zzaDw) {
            if (!com.google.android.gms.common.zze.zzf(null, callingUid)) {
                throw new SecurityException("Caller is not GooglePlayServices");
            }
            this.zzaDw = callingUid;
        }
        return null;
    }
}
