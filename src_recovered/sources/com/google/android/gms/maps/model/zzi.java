package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class zzi implements Parcelable.Creator<PolygonOptions> {
    static void zza(PolygonOptions polygonOptions, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, polygonOptions.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, polygonOptions.getPoints(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzd(parcel, 3, polygonOptions.zzIW(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, polygonOptions.getStrokeWidth());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, polygonOptions.getStrokeColor());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, polygonOptions.getFillColor());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, polygonOptions.getZIndex());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, polygonOptions.isVisible());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, polygonOptions.isGeodesic());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, polygonOptions.isClickable());
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzhB, reason: merged with bridge method [inline-methods] */
    public PolygonOptions createFromParcel(Parcel parcel) {
        float fZzl = 0.0f;
        boolean zZzc = false;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        ArrayList arrayListZzc = null;
        ArrayList arrayList = new ArrayList();
        boolean zZzc2 = false;
        boolean zZzc3 = false;
        int iZzg = 0;
        int iZzg2 = 0;
        int iZzg3 = 0;
        float fZzl2 = 0.0f;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 2:
                    arrayListZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT, LatLng.CREATOR);
                    break;
                case 3:
                    com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, arrayList, getClass().getClassLoader());
                    break;
                case 4:
                    fZzl = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, iZzaT);
                    break;
                case 5:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 6:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 7:
                    fZzl2 = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, iZzaT);
                    break;
                case 8:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 9:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaT);
                    break;
                case 10:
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
        return new PolygonOptions(iZzg, arrayListZzc, arrayList, fZzl, iZzg2, iZzg3, fZzl2, zZzc, zZzc2, zZzc3);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzlf, reason: merged with bridge method [inline-methods] */
    public PolygonOptions[] newArray(int i) {
        return new PolygonOptions[i];
    }
}
