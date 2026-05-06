package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzaya implements Parcelable.Creator<zzaxz> {
    static void zza(zzaxz zzaxzVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzaxzVar.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zzaxzVar.zzOo(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zziR, reason: merged with bridge method [inline-methods] */
    public zzaxz createFromParcel(Parcel parcel) {
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        int iZzg = 0;
        com.google.android.gms.common.internal.zzad zzadVar = null;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 2:
                    zzadVar = (com.google.android.gms.common.internal.zzad) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, com.google.android.gms.common.internal.zzad.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new zzaxz(iZzg, zzadVar);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzmM, reason: merged with bridge method [inline-methods] */
    public zzaxz[] newArray(int i) {
        return new zzaxz[i];
    }
}
