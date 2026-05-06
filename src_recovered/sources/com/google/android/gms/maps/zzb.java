package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;

/* JADX INFO: loaded from: classes2.dex */
public class zzb implements Parcelable.Creator<StreetViewPanoramaOptions> {
    static void zza(StreetViewPanoramaOptions streetViewPanoramaOptions, Parcel parcel, int i) {
        int iZzaV = zzc.zzaV(parcel);
        zzc.zzc(parcel, 1, streetViewPanoramaOptions.getVersionCode());
        zzc.zza(parcel, 2, (Parcelable) streetViewPanoramaOptions.getStreetViewPanoramaCamera(), i, false);
        zzc.zza(parcel, 3, streetViewPanoramaOptions.getPanoramaId(), false);
        zzc.zza(parcel, 4, (Parcelable) streetViewPanoramaOptions.getPosition(), i, false);
        zzc.zza(parcel, 5, streetViewPanoramaOptions.getRadius(), false);
        zzc.zza(parcel, 6, streetViewPanoramaOptions.zzIN());
        zzc.zza(parcel, 7, streetViewPanoramaOptions.zzIF());
        zzc.zza(parcel, 8, streetViewPanoramaOptions.zzIO());
        zzc.zza(parcel, 9, streetViewPanoramaOptions.zzIP());
        zzc.zza(parcel, 10, streetViewPanoramaOptions.zzIB());
        zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzhs, reason: merged with bridge method [inline-methods] */
    public StreetViewPanoramaOptions createFromParcel(Parcel parcel) {
        StreetViewPanoramaCamera streetViewPanoramaCamera = null;
        int iZzg = 0;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        String strZzq = null;
        LatLng latLng = null;
        Integer numZzh = null;
        byte bZze = 0;
        byte bZze2 = 0;
        byte bZze3 = 0;
        byte bZze4 = 0;
        byte bZze5 = 0;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 2:
                    streetViewPanoramaCamera = (StreetViewPanoramaCamera) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, StreetViewPanoramaCamera.CREATOR);
                    break;
                case 3:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 4:
                    latLng = (LatLng) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, LatLng.CREATOR);
                    break;
                case 5:
                    numZzh = com.google.android.gms.common.internal.safeparcel.zzb.zzh(parcel, iZzaT);
                    break;
                case 6:
                    bZze = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, iZzaT);
                    break;
                case 7:
                    bZze2 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, iZzaT);
                    break;
                case 8:
                    bZze3 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, iZzaT);
                    break;
                case 9:
                    bZze4 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, iZzaT);
                    break;
                case 10:
                    bZze5 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, iZzaT);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new StreetViewPanoramaOptions(iZzg, streetViewPanoramaCamera, strZzq, latLng, numZzh, bZze, bZze2, bZze3, bZze4, bZze5);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzkW, reason: merged with bridge method [inline-methods] */
    public StreetViewPanoramaOptions[] newArray(int i) {
        return new StreetViewPanoramaOptions[i];
    }
}
