package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzk implements Parcelable.Creator<zzj> {
    static void zza(zzj zzjVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzjVar.version);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, zzjVar.zzaEm);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzjVar.zzaEn);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzjVar.zzaEo, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzjVar.zzaEp, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, (Parcelable[]) zzjVar.zzaEq, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzjVar.zzaEr, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, (Parcelable) zzjVar.zzaEs, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzjVar.zzaEt);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzaO, reason: merged with bridge method [inline-methods] */
    public zzj createFromParcel(Parcel parcel) {
        int iZzg = 0;
        String strZzq = null;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        long jZzi = 0;
        IBinder iBinderZzr = null;
        Scope[] scopeArr = null;
        Bundle bundleZzs = null;
        Account account = null;
        int iZzg2 = 0;
        int iZzg3 = 0;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 2:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 3:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 4:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 5:
                    iBinderZzr = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, iZzaT);
                    break;
                case 6:
                    scopeArr = (Scope[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT, Scope.CREATOR);
                    break;
                case 7:
                    bundleZzs = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, iZzaT);
                    break;
                case 8:
                    account = (Account) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, Account.CREATOR);
                    break;
                case 9:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaT);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new zzj(iZzg, iZzg2, iZzg3, strZzq, iBinderZzr, scopeArr, bundleZzs, account, jZzi);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcO, reason: merged with bridge method [inline-methods] */
    public zzj[] newArray(int i) {
        return new zzj[i];
    }
}
