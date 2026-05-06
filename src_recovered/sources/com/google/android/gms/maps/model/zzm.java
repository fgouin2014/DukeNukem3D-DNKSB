package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzm implements Parcelable.Creator<StreetViewPanoramaLocation> {
    static void zza(StreetViewPanoramaLocation streetViewPanoramaLocation, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, streetViewPanoramaLocation.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable[]) streetViewPanoramaLocation.links, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) streetViewPanoramaLocation.position, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, streetViewPanoramaLocation.panoId, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzhF, reason: merged with bridge method [inline-methods] */
    public StreetViewPanoramaLocation createFromParcel(Parcel parcel) {
        int iZzg;
        String strZzq;
        StreetViewPanoramaLink[] streetViewPanoramaLinkArr;
        LatLng latLng;
        LatLng latLng2 = null;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        int i = 0;
        StreetViewPanoramaLink[] streetViewPanoramaLinkArr2 = null;
        String str = null;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    StreetViewPanoramaLink[] streetViewPanoramaLinkArr3 = streetViewPanoramaLinkArr2;
                    latLng = latLng2;
                    strZzq = str;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    streetViewPanoramaLinkArr = streetViewPanoramaLinkArr3;
                    break;
                case 2:
                    streetViewPanoramaLinkArr = (StreetViewPanoramaLink[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT, StreetViewPanoramaLink.CREATOR);
                    latLng = latLng2;
                    strZzq = str;
                    iZzg = i;
                    break;
                case 3:
                    strZzq = str;
                    iZzg = i;
                    StreetViewPanoramaLink[] streetViewPanoramaLinkArr4 = streetViewPanoramaLinkArr2;
                    latLng = (LatLng) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, LatLng.CREATOR);
                    streetViewPanoramaLinkArr = streetViewPanoramaLinkArr4;
                    break;
                case 4:
                    iZzg = i;
                    LatLng latLng3 = latLng2;
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    streetViewPanoramaLinkArr = streetViewPanoramaLinkArr2;
                    latLng = latLng3;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    streetViewPanoramaLinkArr = streetViewPanoramaLinkArr2;
                    latLng = latLng2;
                    strZzq = str;
                    iZzg = i;
                    break;
            }
            i = iZzg;
            str = strZzq;
            latLng2 = latLng;
            streetViewPanoramaLinkArr2 = streetViewPanoramaLinkArr;
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new StreetViewPanoramaLocation(i, streetViewPanoramaLinkArr2, latLng2, str);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzlj, reason: merged with bridge method [inline-methods] */
    public StreetViewPanoramaLocation[] newArray(int i) {
        return new StreetViewPanoramaLocation[i];
    }
}
