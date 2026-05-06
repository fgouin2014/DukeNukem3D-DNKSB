package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzawd implements Parcelable.Creator<zzawc> {
    static void zza(zzawc zzawcVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzawcVar.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzawcVar.name, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzawcVar.zzbzt);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzawcVar.zzbgG);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzawcVar.zzbgI);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzawcVar.zzaFy, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzawcVar.zzbzu, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 8, zzawcVar.zzbzv);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 9, zzawcVar.zzbzw);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zziu, reason: merged with bridge method [inline-methods] */
    public zzawc createFromParcel(Parcel parcel) {
        String strZzq = null;
        boolean zZzc = false;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        long jZzi = 0;
        double dZzn = 0.0d;
        String strZzq2 = null;
        byte[] bArrZzt = null;
        int iZzg = 0;
        int iZzg2 = 0;
        int iZzg3 = 0;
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
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaT);
                    break;
                case 4:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 5:
                    dZzn = com.google.android.gms.common.internal.safeparcel.zzb.zzn(parcel, iZzaT);
                    break;
                case 6:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 7:
                    bArrZzt = com.google.android.gms.common.internal.safeparcel.zzb.zzt(parcel, iZzaT);
                    break;
                case 8:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 9:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new zzawc(iZzg, strZzq, jZzi, zZzc, dZzn, strZzq2, bArrZzt, iZzg2, iZzg3);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzmm, reason: merged with bridge method [inline-methods] */
    public zzawc[] newArray(int i) {
        return new zzawc[i];
    }
}
