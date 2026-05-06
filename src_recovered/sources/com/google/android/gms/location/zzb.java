package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzb implements Parcelable.Creator<zza> {
    static void zza(zza zzaVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, zzaVar.getIntervalMillis());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzaVar.zzHi());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) zzaVar.zzHj(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzaVar.getTag(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzaVar.zzHk(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzaVar.zzHl());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzaVar.getAccountName(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, zzaVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzaVar.zzHm());
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgA, reason: merged with bridge method [inline-methods] */
    public zza createFromParcel(Parcel parcel) {
        long jZzi = 0;
        boolean zZzc = false;
        WorkSource workSource = null;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        String strZzq = null;
        int[] iArrZzw = null;
        String strZzq2 = null;
        boolean zZzc2 = false;
        long jZzi2 = 0;
        int iZzg = 0;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaT);
                    break;
                case 2:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 3:
                    workSource = (WorkSource) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, WorkSource.CREATOR);
                    break;
                case 4:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 5:
                    iArrZzw = com.google.android.gms.common.internal.safeparcel.zzb.zzw(parcel, iZzaT);
                    break;
                case 6:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 7:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 8:
                    jZzi2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaT);
                    break;
                case 1000:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new zza(iZzg, jZzi, zZzc, workSource, strZzq, iArrZzw, zZzc2, strZzq2, jZzi2);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzjR, reason: merged with bridge method [inline-methods] */
    public zza[] newArray(int i) {
        return new zza[i];
    }
}
