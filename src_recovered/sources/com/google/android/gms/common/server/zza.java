package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;

/* JADX INFO: loaded from: classes2.dex */
public class zza implements Parcelable.Creator<FavaDiagnosticsEntity> {
    static void zza(FavaDiagnosticsEntity favaDiagnosticsEntity, Parcel parcel, int i) {
        int iZzaV = zzc.zzaV(parcel);
        zzc.zzc(parcel, 1, favaDiagnosticsEntity.mVersionCode);
        zzc.zza(parcel, 2, favaDiagnosticsEntity.zzaFs, false);
        zzc.zzc(parcel, 3, favaDiagnosticsEntity.zzaFt);
        zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzaW, reason: merged with bridge method [inline-methods] */
    public FavaDiagnosticsEntity createFromParcel(Parcel parcel) {
        int iZzg = 0;
        int iZzaU = zzb.zzaU(parcel);
        String strZzq = null;
        int iZzg2 = 0;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = zzb.zzaT(parcel);
            switch (zzb.zzcW(iZzaT)) {
                case 1:
                    iZzg2 = zzb.zzg(parcel, iZzaT);
                    break;
                case 2:
                    strZzq = zzb.zzq(parcel, iZzaT);
                    break;
                case 3:
                    iZzg = zzb.zzg(parcel, iZzaT);
                    break;
                default:
                    zzb.zzb(parcel, iZzaT);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new FavaDiagnosticsEntity(iZzg2, strZzq, iZzg);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcY, reason: merged with bridge method [inline-methods] */
    public FavaDiagnosticsEntity[] newArray(int i) {
        return new FavaDiagnosticsEntity[i];
    }
}
