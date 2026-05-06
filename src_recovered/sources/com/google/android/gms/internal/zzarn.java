package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzarn implements Parcelable.Creator<zzarm> {
    static void zza(zzarm zzarmVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, (Parcelable) zzarmVar.getStatus(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, zzarmVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgQ, reason: merged with bridge method [inline-methods] */
    public zzarm createFromParcel(Parcel parcel) {
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        int iZzg = 0;
        Status status = null;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    status = (Status) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, Status.CREATOR);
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
        return new zzarm(iZzg, status);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzko, reason: merged with bridge method [inline-methods] */
    public zzarm[] newArray(int i) {
        return new zzarm[i];
    }
}
