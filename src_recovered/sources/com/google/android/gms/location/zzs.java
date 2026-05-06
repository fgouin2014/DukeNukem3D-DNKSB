package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class zzs implements Parcelable.Creator<LocationSettingsRequest> {
    static void zza(LocationSettingsRequest locationSettingsRequest, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, locationSettingsRequest.zzCr(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, locationSettingsRequest.zzHv());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, locationSettingsRequest.zzHw());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, (Parcelable) locationSettingsRequest.zzHx(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, locationSettingsRequest.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgL, reason: merged with bridge method [inline-methods] */
    public LocationSettingsRequest createFromParcel(Parcel parcel) {
        ArrayList arrayListZzc = null;
        boolean zZzc = false;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        zzq zzqVar = null;
        boolean zZzc2 = false;
        int iZzg = 0;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    arrayListZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT, LocationRequest.CREATOR);
                    break;
                case 2:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 3:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 5:
                    zzqVar = (zzq) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, zzq.CREATOR);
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
        return new LocationSettingsRequest(iZzg, arrayListZzc, zZzc, zZzc2, zzqVar);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzkh, reason: merged with bridge method [inline-methods] */
    public LocationSettingsRequest[] newArray(int i) {
        return new LocationSettingsRequest[i];
    }
}
