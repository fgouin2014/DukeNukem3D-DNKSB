package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.location.LocationRequest;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class zzarw implements Parcelable.Creator<zzarv> {
    static void zza(zzarv zzarvVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, (Parcelable) zzarvVar.zzaVV, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzarvVar.zzbiI);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, zzarvVar.zzbiU, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzarvVar.mTag, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzarvVar.zzbkp);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, zzarvVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzarvVar.zzbkq);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgR, reason: merged with bridge method [inline-methods] */
    public zzarv createFromParcel(Parcel parcel) {
        LocationRequest locationRequest = null;
        boolean zZzc = false;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        boolean zZzc2 = true;
        List<zzarj> listZzc = zzarv.zzbko;
        String strZzq = null;
        boolean zZzc3 = false;
        int iZzg = 0;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    locationRequest = (LocationRequest) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, LocationRequest.CREATOR);
                    break;
                case 4:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 5:
                    listZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT, zzarj.CREATOR);
                    break;
                case 6:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 7:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 8:
                    zZzc3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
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
        return new zzarv(iZzg, locationRequest, zZzc2, listZzc, strZzq, zZzc, zZzc3);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzkq, reason: merged with bridge method [inline-methods] */
    public zzarv[] newArray(int i) {
        return new zzarv[i];
    }
}
