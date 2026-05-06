package com.google.android.gms.internal;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class zzea implements Parcelable.Creator<zzdy> {
    static void zza(zzdy zzdyVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzdyVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzdyVar.zzyF);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzdyVar.extras, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzdyVar.zzyG);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 5, zzdyVar.zzyH, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzdyVar.zzyI);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, zzdyVar.zzyJ);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzdyVar.zzyK);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzdyVar.zzyL, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, (Parcelable) zzdyVar.zzyM, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, (Parcelable) zzdyVar.zzyN, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, zzdyVar.zzyO, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, zzdyVar.zzyP, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 14, zzdyVar.zzyQ, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 15, zzdyVar.zzyR, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 16, zzdyVar.zzyS, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 17, zzdyVar.zzyT, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 18, zzdyVar.zzyU);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
    public zzdy createFromParcel(Parcel parcel) {
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        int iZzg = 0;
        long jZzi = 0;
        Bundle bundleZzs = null;
        int iZzg2 = 0;
        ArrayList<String> arrayListZzE = null;
        boolean zZzc = false;
        int iZzg3 = 0;
        boolean zZzc2 = false;
        String strZzq = null;
        zzfj zzfjVar = null;
        Location location = null;
        String strZzq2 = null;
        Bundle bundleZzs2 = null;
        Bundle bundleZzs3 = null;
        ArrayList<String> arrayListZzE2 = null;
        String strZzq3 = null;
        String strZzq4 = null;
        boolean zZzc3 = false;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 2:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaT);
                    break;
                case 3:
                    bundleZzs = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, iZzaT);
                    break;
                case 4:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 5:
                    arrayListZzE = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaT);
                    break;
                case 6:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 7:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 8:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 9:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 10:
                    zzfjVar = (zzfj) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, zzfj.CREATOR);
                    break;
                case 11:
                    location = (Location) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, Location.CREATOR);
                    break;
                case 12:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 13:
                    bundleZzs2 = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, iZzaT);
                    break;
                case 14:
                    bundleZzs3 = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, iZzaT);
                    break;
                case 15:
                    arrayListZzE2 = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaT);
                    break;
                case 16:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 17:
                    strZzq4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 18:
                    zZzc3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new zzdy(iZzg, jZzi, bundleZzs, iZzg2, arrayListZzE, zZzc, iZzg3, zZzc2, strZzq, zzfjVar, location, strZzq2, bundleZzs2, bundleZzs3, arrayListZzE2, strZzq3, strZzq4, zZzc3);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzv, reason: merged with bridge method [inline-methods] */
    public zzdy[] newArray(int i) {
        return new zzdy[i];
    }
}
