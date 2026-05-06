package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzasa implements Parcelable.Creator<zzarz> {
    static void zza(zzarz zzarzVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, zzarzVar.getRequestId(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzarzVar.getExpirationTime());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzarzVar.zzHG());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzarzVar.getLatitude());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzarzVar.getLongitude());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzarzVar.getRadius());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, zzarzVar.zzHH());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, zzarzVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 8, zzarzVar.zzHI());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 9, zzarzVar.zzHJ());
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgT, reason: merged with bridge method [inline-methods] */
    public zzarz createFromParcel(Parcel parcel) {
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        int iZzg = 0;
        String strZzq = null;
        int iZzg2 = 0;
        short sZzf = 0;
        double dZzn = 0.0d;
        double dZzn2 = 0.0d;
        float fZzl = 0.0f;
        long jZzi = 0;
        int iZzg3 = 0;
        int iZzg4 = -1;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 2:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaT);
                    break;
                case 3:
                    sZzf = com.google.android.gms.common.internal.safeparcel.zzb.zzf(parcel, iZzaT);
                    break;
                case 4:
                    dZzn = com.google.android.gms.common.internal.safeparcel.zzb.zzn(parcel, iZzaT);
                    break;
                case 5:
                    dZzn2 = com.google.android.gms.common.internal.safeparcel.zzb.zzn(parcel, iZzaT);
                    break;
                case 6:
                    fZzl = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, iZzaT);
                    break;
                case 7:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 8:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 9:
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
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
        return new zzarz(iZzg, strZzq, iZzg2, sZzf, dZzn, dZzn2, fZzl, jZzi, iZzg3, iZzg4);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzku, reason: merged with bridge method [inline-methods] */
    public zzarz[] newArray(int i) {
        return new zzarz[i];
    }
}
