package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.internal.zzack;
import com.google.android.gms.internal.zzaco;

/* JADX INFO: loaded from: classes2.dex */
public class zzacn implements Parcelable.Creator<zzaco.zzb> {
    static void zza(zzaco.zzb zzbVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzbVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzbVar.zzaA, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) zzbVar.zzaFO, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzbb, reason: merged with bridge method [inline-methods] */
    public zzaco.zzb createFromParcel(Parcel parcel) {
        zzack.zza zzaVar = null;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        int iZzg = 0;
        String strZzq = null;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 2:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 3:
                    zzaVar = (zzack.zza) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, zzack.zza.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new zzaco.zzb(iZzg, strZzq, zzaVar);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdd, reason: merged with bridge method [inline-methods] */
    public zzaco.zzb[] newArray(int i) {
        return new zzaco.zzb[i];
    }
}
