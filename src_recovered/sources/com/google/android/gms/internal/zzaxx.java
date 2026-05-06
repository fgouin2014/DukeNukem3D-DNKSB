package com.google.android.gms.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzaxx implements Parcelable.Creator<zzaxw> {
    static void zza(zzaxw zzaxwVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzaxwVar.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zzaxwVar.getAccount(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable[]) zzaxwVar.zzOm(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzaxwVar.zzqN(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zziQ, reason: merged with bridge method [inline-methods] */
    public zzaxw createFromParcel(Parcel parcel) {
        int iZzg;
        String strZzq;
        Account account;
        Scope[] scopeArr;
        Scope[] scopeArr2 = null;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        int i = 0;
        Account account2 = null;
        String str = null;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    Account account3 = account2;
                    scopeArr = scopeArr2;
                    strZzq = str;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    account = account3;
                    break;
                case 2:
                    account = (Account) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, Account.CREATOR);
                    scopeArr = scopeArr2;
                    strZzq = str;
                    iZzg = i;
                    break;
                case 3:
                    strZzq = str;
                    iZzg = i;
                    Account account4 = account2;
                    scopeArr = (Scope[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT, Scope.CREATOR);
                    account = account4;
                    break;
                case 4:
                    iZzg = i;
                    Scope[] scopeArr3 = scopeArr2;
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    account = account2;
                    scopeArr = scopeArr3;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    account = account2;
                    scopeArr = scopeArr2;
                    strZzq = str;
                    iZzg = i;
                    break;
            }
            i = iZzg;
            str = strZzq;
            scopeArr2 = scopeArr;
            account2 = account;
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new zzaxw(i, account2, scopeArr2, str);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzmL, reason: merged with bridge method [inline-methods] */
    public zzaxw[] newArray(int i) {
        return new zzaxw[i];
    }
}
