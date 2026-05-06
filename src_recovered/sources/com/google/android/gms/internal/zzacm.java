package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.internal.zzack;

/* JADX INFO: loaded from: classes2.dex */
public class zzacm implements Parcelable.Creator<zzack.zza> {
    static void zza(zzack.zza zzaVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzaVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, zzaVar.zzxL());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzaVar.zzxM());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzaVar.zzxN());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzaVar.zzxO());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzaVar.zzxP(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, zzaVar.zzxQ());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzaVar.zzxS(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, (Parcelable) zzaVar.zzxU(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzba, reason: merged with bridge method [inline-methods] */
    public zzack.zza createFromParcel(Parcel parcel) {
        String strZzq = null;
        boolean zZzc = false;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        String strZzq2 = null;
        zzacf zzacfVar = null;
        boolean zZzc2 = false;
        int iZzg = 0;
        int iZzg2 = 0;
        int iZzg3 = 0;
        int iZzg4 = 0;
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
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 4:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 5:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 6:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 7:
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 8:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 9:
                    zzacfVar = (zzacf) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, zzacf.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new zzack.zza(iZzg, iZzg2, zZzc, iZzg3, zZzc2, strZzq, iZzg4, strZzq2, zzacfVar);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdc, reason: merged with bridge method [inline-methods] */
    public zzack.zza[] newArray(int i) {
        return new zzack.zza[i];
    }
}
