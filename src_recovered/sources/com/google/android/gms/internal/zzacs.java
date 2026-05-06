package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzacs implements Parcelable.Creator<zzacr> {
    static void zza(zzacr zzacrVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzacrVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzacrVar.zzya(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) zzacrVar.zzyb(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzbe, reason: merged with bridge method [inline-methods] */
    public zzacr createFromParcel(Parcel parcel) {
        zzaco zzacoVar = null;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        int iZzg = 0;
        Parcel parcelZzF = null;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 2:
                    parcelZzF = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, iZzaT);
                    break;
                case 3:
                    zzacoVar = (zzaco) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, zzaco.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new zzacr(iZzg, parcelZzF, zzacoVar);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdg, reason: merged with bridge method [inline-methods] */
    public zzacr[] newArray(int i) {
        return new zzacr[i];
    }
}
