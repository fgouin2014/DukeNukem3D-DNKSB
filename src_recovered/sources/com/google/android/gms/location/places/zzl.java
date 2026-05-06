package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;

/* JADX INFO: loaded from: classes2.dex */
public class zzl implements Parcelable.Creator<PlaceReport> {
    static void zza(PlaceReport placeReport, Parcel parcel, int i) {
        int iZzaV = zzc.zzaV(parcel);
        zzc.zzc(parcel, 1, placeReport.mVersionCode);
        zzc.zza(parcel, 2, placeReport.getPlaceId(), false);
        zzc.zza(parcel, 3, placeReport.getTag(), false);
        zzc.zza(parcel, 4, placeReport.getSource(), false);
        zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzhb, reason: merged with bridge method [inline-methods] */
    public PlaceReport createFromParcel(Parcel parcel) {
        String strZzq = null;
        int iZzaU = zzb.zzaU(parcel);
        String strZzq2 = null;
        int iZzg = 0;
        String strZzq3 = null;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = zzb.zzaT(parcel);
            switch (zzb.zzcW(iZzaT)) {
                case 1:
                    iZzg = zzb.zzg(parcel, iZzaT);
                    break;
                case 2:
                    strZzq2 = zzb.zzq(parcel, iZzaT);
                    break;
                case 3:
                    strZzq3 = zzb.zzq(parcel, iZzaT);
                    break;
                case 4:
                    strZzq = zzb.zzq(parcel, iZzaT);
                    break;
                default:
                    zzb.zzb(parcel, iZzaT);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new PlaceReport(iZzg, strZzq2, strZzq3, strZzq);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzkD, reason: merged with bridge method [inline-methods] */
    public PlaceReport[] newArray(int i) {
        return new PlaceReport[i];
    }
}
