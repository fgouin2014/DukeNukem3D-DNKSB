package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzai implements Parcelable.Creator<zzah> {
    static void zza(zzah zzahVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzahVar.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, zzahVar.zzxD());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzahVar.zzxE());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable[]) zzahVar.zzxF(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzaR, reason: merged with bridge method [inline-methods] */
    public zzah createFromParcel(Parcel parcel) {
        int iZzg = 0;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        Scope[] scopeArr = null;
        int iZzg2 = 0;
        int iZzg3 = 0;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 2:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 3:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 4:
                    scopeArr = (Scope[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT, Scope.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new zzah(iZzg3, iZzg2, iZzg, scopeArr);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcU, reason: merged with bridge method [inline-methods] */
    public zzah[] newArray(int i) {
        return new zzah[i];
    }
}
