package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzny implements Parcelable.Creator<zznx> {
    static void zza(zznx zznxVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zznxVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zznxVar.zzRd, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zznxVar.zzvd, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzaa, reason: merged with bridge method [inline-methods] */
    public zznx[] newArray(int i) {
        return new zznx[i];
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzs, reason: merged with bridge method [inline-methods] */
    public zznx createFromParcel(Parcel parcel) {
        zzdy zzdyVar = null;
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
                    zzdyVar = (zzdy) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, zzdy.CREATOR);
                    break;
                case 3:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new zznx(iZzg, zzdyVar, strZzq);
    }
}
