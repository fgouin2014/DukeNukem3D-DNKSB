package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzfk implements Parcelable.Creator<zzfj> {
    static void zza(zzfj zzfjVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzfjVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, zzfjVar.zzAr);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzfjVar.backgroundColor);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzfjVar.zzAs);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, zzfjVar.zzAt);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, zzfjVar.zzAu);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, zzfjVar.zzAv);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 8, zzfjVar.zzAw);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 9, zzfjVar.zzAx);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, zzfjVar.zzAy, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 11, zzfjVar.zzAz);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, zzfjVar.zzAA, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 13, zzfjVar.zzAB);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 14, zzfjVar.zzAC);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, zzfjVar.zzAD, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public zzfj createFromParcel(Parcel parcel) {
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        int iZzg = 0;
        int iZzg2 = 0;
        int iZzg3 = 0;
        int iZzg4 = 0;
        int iZzg5 = 0;
        int iZzg6 = 0;
        int iZzg7 = 0;
        int iZzg8 = 0;
        int iZzg9 = 0;
        String strZzq = null;
        int iZzg10 = 0;
        String strZzq2 = null;
        int iZzg11 = 0;
        int iZzg12 = 0;
        String strZzq3 = null;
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
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 5:
                    iZzg5 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 6:
                    iZzg6 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 7:
                    iZzg7 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 8:
                    iZzg8 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 9:
                    iZzg9 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 10:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 11:
                    iZzg10 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 12:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 13:
                    iZzg11 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 14:
                    iZzg12 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 15:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new zzfj(iZzg, iZzg2, iZzg3, iZzg4, iZzg5, iZzg6, iZzg7, iZzg8, iZzg9, strZzq, iZzg10, strZzq2, iZzg11, iZzg12, strZzq3);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzz, reason: merged with bridge method [inline-methods] */
    public zzfj[] newArray(int i) {
        return new zzfj[i];
    }
}
