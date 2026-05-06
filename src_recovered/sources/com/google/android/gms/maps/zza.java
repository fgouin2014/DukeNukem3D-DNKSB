package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes2.dex */
public class zza implements Parcelable.Creator<GoogleMapOptions> {
    static void zza(GoogleMapOptions googleMapOptions, Parcel parcel, int i) {
        int iZzaV = zzc.zzaV(parcel);
        zzc.zzc(parcel, 1, googleMapOptions.getVersionCode());
        zzc.zza(parcel, 2, googleMapOptions.zzIA());
        zzc.zza(parcel, 3, googleMapOptions.zzIB());
        zzc.zzc(parcel, 4, googleMapOptions.getMapType());
        zzc.zza(parcel, 5, (Parcelable) googleMapOptions.getCamera(), i, false);
        zzc.zza(parcel, 6, googleMapOptions.zzIC());
        zzc.zza(parcel, 7, googleMapOptions.zzID());
        zzc.zza(parcel, 8, googleMapOptions.zzIE());
        zzc.zza(parcel, 9, googleMapOptions.zzIF());
        zzc.zza(parcel, 10, googleMapOptions.zzIG());
        zzc.zza(parcel, 11, googleMapOptions.zzIH());
        zzc.zza(parcel, 12, googleMapOptions.zzII());
        zzc.zza(parcel, 14, googleMapOptions.zzIJ());
        zzc.zza(parcel, 15, googleMapOptions.zzIK());
        zzc.zza(parcel, 16, googleMapOptions.getMinZoomPreference(), false);
        zzc.zza(parcel, 17, googleMapOptions.getMaxZoomPreference(), false);
        zzc.zza(parcel, 18, (Parcelable) googleMapOptions.getLatLngBoundsForCameraTarget(), i, false);
        zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzhr, reason: merged with bridge method [inline-methods] */
    public GoogleMapOptions createFromParcel(Parcel parcel) {
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        int iZzg = 0;
        byte bZze = -1;
        byte bZze2 = -1;
        int iZzg2 = 0;
        CameraPosition cameraPosition = null;
        byte bZze3 = -1;
        byte bZze4 = -1;
        byte bZze5 = -1;
        byte bZze6 = -1;
        byte bZze7 = -1;
        byte bZze8 = -1;
        byte bZze9 = -1;
        byte bZze10 = -1;
        byte bZze11 = -1;
        Float fZzm = null;
        Float fZzm2 = null;
        LatLngBounds latLngBounds = null;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 2:
                    bZze = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, iZzaT);
                    break;
                case 3:
                    bZze2 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, iZzaT);
                    break;
                case 4:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 5:
                    cameraPosition = (CameraPosition) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, CameraPosition.CREATOR);
                    break;
                case 6:
                    bZze3 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, iZzaT);
                    break;
                case 7:
                    bZze4 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, iZzaT);
                    break;
                case 8:
                    bZze5 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, iZzaT);
                    break;
                case 9:
                    bZze6 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, iZzaT);
                    break;
                case 10:
                    bZze7 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, iZzaT);
                    break;
                case 11:
                    bZze8 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, iZzaT);
                    break;
                case 12:
                    bZze9 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, iZzaT);
                    break;
                case 13:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    break;
                case 14:
                    bZze10 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, iZzaT);
                    break;
                case 15:
                    bZze11 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, iZzaT);
                    break;
                case 16:
                    fZzm = com.google.android.gms.common.internal.safeparcel.zzb.zzm(parcel, iZzaT);
                    break;
                case 17:
                    fZzm2 = com.google.android.gms.common.internal.safeparcel.zzb.zzm(parcel, iZzaT);
                    break;
                case 18:
                    latLngBounds = (LatLngBounds) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, LatLngBounds.CREATOR);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new GoogleMapOptions(iZzg, bZze, bZze2, iZzg2, cameraPosition, bZze3, bZze4, bZze5, bZze6, bZze7, bZze8, bZze9, bZze10, bZze11, fZzm, fZzm2, latLngBounds);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzkV, reason: merged with bridge method [inline-methods] */
    public GoogleMapOptions[] newArray(int i) {
        return new GoogleMapOptions[i];
    }
}
