package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzed implements Parcelable.Creator<zzec> {
    static void zza(zzec zzecVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzecVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzecVar.zzzk, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzecVar.height);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzecVar.heightPixels);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzecVar.zzzl);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, zzecVar.width);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, zzecVar.widthPixels);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, (Parcelable[]) zzecVar.zzzm, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzecVar.zzzn);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, zzecVar.zzzo);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, zzecVar.zzzp);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public zzec createFromParcel(Parcel parcel) {
        String strZzq = null;
        boolean zZzc = false;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        zzec[] zzecVarArr = null;
        boolean zZzc2 = false;
        boolean zZzc3 = false;
        boolean zZzc4 = false;
        int iZzg = 0;
        int iZzg2 = 0;
        int iZzg3 = 0;
        int iZzg4 = 0;
        int iZzg5 = 0;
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
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 4:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 5:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 6:
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 7:
                    iZzg5 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 8:
                    zzecVarArr = (zzec[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT, zzec.CREATOR);
                    break;
                case 9:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 10:
                    zZzc3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 11:
                    zZzc4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new zzec(iZzg, strZzq, iZzg2, iZzg3, zZzc, iZzg4, iZzg5, zzecVarArr, zZzc2, zZzc3, zZzc4);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzw, reason: merged with bridge method [inline-methods] */
    public zzec[] newArray(int i) {
        return new zzec[i];
    }
}
