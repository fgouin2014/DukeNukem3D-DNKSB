package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzayc implements Parcelable.Creator<zzayb> {
    static void zza(zzayb zzaybVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzaybVar.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zzaybVar.zzxA(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) zzaybVar.zzOp(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zziS, reason: merged with bridge method [inline-methods] */
    public zzayb createFromParcel(Parcel parcel) {
        int iZzg;
        ConnectionResult connectionResult;
        com.google.android.gms.common.internal.zzaf zzafVar;
        ConnectionResult connectionResult2 = null;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        int i = 0;
        com.google.android.gms.common.internal.zzaf zzafVar2 = null;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    ConnectionResult connectionResult3 = connectionResult2;
                    zzafVar = zzafVar2;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    connectionResult = connectionResult3;
                    break;
                case 2:
                    connectionResult = (ConnectionResult) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, ConnectionResult.CREATOR);
                    zzafVar = zzafVar2;
                    iZzg = i;
                    break;
                case 3:
                    com.google.android.gms.common.internal.zzaf zzafVar3 = (com.google.android.gms.common.internal.zzaf) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, com.google.android.gms.common.internal.zzaf.CREATOR);
                    iZzg = i;
                    connectionResult = connectionResult2;
                    zzafVar = zzafVar3;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    connectionResult = connectionResult2;
                    zzafVar = zzafVar2;
                    iZzg = i;
                    break;
            }
            i = iZzg;
            zzafVar2 = zzafVar;
            connectionResult2 = connectionResult;
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new zzayb(i, connectionResult2, zzafVar2);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzmN, reason: merged with bridge method [inline-methods] */
    public zzayb[] newArray(int i) {
        return new zzayb[i];
    }
}
