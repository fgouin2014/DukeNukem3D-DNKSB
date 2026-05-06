package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zze implements Parcelable.Creator<DataHolder> {
    static void zza(DataHolder dataHolder, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, dataHolder.zzwE(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable[]) dataHolder.zzwF(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, dataHolder.getStatusCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, dataHolder.zzwy(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, dataHolder.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzaK, reason: merged with bridge method [inline-methods] */
    public DataHolder createFromParcel(Parcel parcel) {
        int iZzg = 0;
        String[] strArrZzC = null;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        CursorWindow[] cursorWindowArr = null;
        Bundle bundleZzs = null;
        int iZzg2 = 0;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    strArrZzC = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, iZzaT);
                    break;
                case 2:
                    cursorWindowArr = (CursorWindow[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT, CursorWindow.CREATOR);
                    break;
                case 3:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    break;
                case 4:
                    bundleZzs = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, iZzaT);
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
        DataHolder dataHolder = new DataHolder(iZzg, strArrZzC, cursorWindowArr, iZzg2, bundleZzs);
        dataHolder.zzwD();
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcF, reason: merged with bridge method [inline-methods] */
    public DataHolder[] newArray(int i) {
        return new DataHolder[i];
    }
}
