package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v7.internal.widget.ActivityChooserView;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzo implements Parcelable.Creator<LocationRequest> {
    static void zza(LocationRequest locationRequest, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, locationRequest.mPriority);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, locationRequest.zzbjw);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, locationRequest.zzbjx);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, locationRequest.zzaVX);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, locationRequest.zzbjb);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, locationRequest.zzbjy);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, locationRequest.zzbjz);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, locationRequest.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, locationRequest.zzbjA);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgI, reason: merged with bridge method [inline-methods] */
    public LocationRequest createFromParcel(Parcel parcel) {
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        int iZzg = 0;
        int iZzg2 = 102;
        long jZzi = 3600000;
        long jZzi2 = 600000;
        boolean zZzc = false;
        long jZzi3 = Long.MAX_VALUE;
        int iZzg3 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        float fZzl = 0.0f;
        long jZzi4 = 0;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 2:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaT);
                    break;
                case 3:
                    jZzi2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaT);
                    break;
                case 4:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 5:
                    jZzi3 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaT);
                    break;
                case 6:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 7:
                    fZzl = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, iZzaT);
                    break;
                case 8:
                    jZzi4 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaT);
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
        return new LocationRequest(iZzg, iZzg2, jZzi, jZzi2, zZzc, jZzi3, iZzg3, fZzl, jZzi4);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzke, reason: merged with bridge method [inline-methods] */
    public LocationRequest[] newArray(int i) {
        return new LocationRequest[i];
    }
}
