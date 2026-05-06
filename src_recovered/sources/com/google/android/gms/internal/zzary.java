package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzary implements Parcelable.Creator<zzarx> {
    static void zza(zzarx zzarxVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzarxVar.zzbkr);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zzarxVar.zzbks, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzarxVar.zzHD(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) zzarxVar.mPendingIntent, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzarxVar.zzHE(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzarxVar.zzHF(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, zzarxVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgS, reason: merged with bridge method [inline-methods] */
    public zzarx createFromParcel(Parcel parcel) {
        zzarv zzarvVar = null;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        int iZzg = 0;
        int iZzg2 = 1;
        IBinder iBinderZzr = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderZzr2 = null;
        IBinder iBinderZzr3 = null;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 2:
                    zzarvVar = (zzarv) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, zzarv.CREATOR);
                    break;
                case 3:
                    iBinderZzr = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, iZzaT);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderZzr2 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, iZzaT);
                    break;
                case 6:
                    iBinderZzr3 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, iZzaT);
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
        return new zzarx(iZzg, iZzg2, zzarvVar, iBinderZzr, pendingIntent, iBinderZzr2, iBinderZzr3);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzkr, reason: merged with bridge method [inline-methods] */
    public zzarx[] newArray(int i) {
        return new zzarx[i];
    }
}
