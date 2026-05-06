package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class zzf implements Parcelable.Creator<WakeLockEvent> {
    static void zza(WakeLockEvent wakeLockEvent, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, wakeLockEvent.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, wakeLockEvent.getTimeMillis());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, wakeLockEvent.zzyg(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, wakeLockEvent.zzyj());
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 6, wakeLockEvent.zzyk(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, wakeLockEvent.zzym());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, wakeLockEvent.zzyh(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 11, wakeLockEvent.getEventType());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, wakeLockEvent.zzyl(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, wakeLockEvent.zzyo(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 14, wakeLockEvent.zzyn());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, wakeLockEvent.zzyp());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 16, wakeLockEvent.zzyq());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 17, wakeLockEvent.zzyi(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzbf, reason: merged with bridge method [inline-methods] */
    public WakeLockEvent createFromParcel(Parcel parcel) {
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        int iZzg = 0;
        long jZzi = 0;
        int iZzg2 = 0;
        String strZzq = null;
        int iZzg3 = 0;
        ArrayList<String> arrayListZzE = null;
        String strZzq2 = null;
        long jZzi2 = 0;
        int iZzg4 = 0;
        String strZzq3 = null;
        String strZzq4 = null;
        float fZzl = 0.0f;
        long jZzi3 = 0;
        String strZzq5 = null;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 2:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaT);
                    break;
                case 3:
                case 7:
                case 9:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    break;
                case 4:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 5:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 6:
                    arrayListZzE = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaT);
                    break;
                case 8:
                    jZzi2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaT);
                    break;
                case 10:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 11:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 12:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 13:
                    strZzq4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
                case 14:
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 15:
                    fZzl = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, iZzaT);
                    break;
                case 16:
                    jZzi3 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaT);
                    break;
                case 17:
                    strZzq5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new WakeLockEvent(iZzg, jZzi, iZzg2, strZzq, iZzg3, arrayListZzE, strZzq2, jZzi2, iZzg4, strZzq3, strZzq4, fZzl, jZzi3, strZzq5);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzdh, reason: merged with bridge method [inline-methods] */
    public WakeLockEvent[] newArray(int i) {
        return new WakeLockEvent[i];
    }
}
