package com.google.android.gms.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class zzw implements Parcelable.Creator<zzv> {
    static void zza(zzv zzvVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 1, zzvVar.zzHy(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zzvVar.zzuT(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzvVar.getTag(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, zzvVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgO, reason: merged with bridge method [inline-methods] */
    public zzv createFromParcel(Parcel parcel) {
        PendingIntent pendingIntent;
        String strZzq;
        int iZzg;
        ArrayList<String> arrayListZzE;
        PendingIntent pendingIntent2 = null;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        int i = 0;
        String str = "";
        ArrayList<String> arrayList = null;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    arrayListZzE = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaT);
                    pendingIntent = pendingIntent2;
                    strZzq = str;
                    iZzg = i;
                    break;
                case 2:
                    strZzq = str;
                    iZzg = i;
                    ArrayList<String> arrayList2 = arrayList;
                    pendingIntent = (PendingIntent) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, PendingIntent.CREATOR);
                    arrayListZzE = arrayList2;
                    break;
                case 3:
                    iZzg = i;
                    PendingIntent pendingIntent3 = pendingIntent2;
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaT);
                    arrayListZzE = arrayList;
                    pendingIntent = pendingIntent3;
                    break;
                case 1000:
                    ArrayList<String> arrayList3 = arrayList;
                    pendingIntent = pendingIntent2;
                    strZzq = str;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    arrayListZzE = arrayList3;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    arrayListZzE = arrayList;
                    pendingIntent = pendingIntent2;
                    strZzq = str;
                    iZzg = i;
                    break;
            }
            i = iZzg;
            str = strZzq;
            pendingIntent2 = pendingIntent;
            arrayList = arrayListZzE;
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new zzv(i, arrayList, pendingIntent2, str);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzkm, reason: merged with bridge method [inline-methods] */
    public zzv[] newArray(int i) {
        return new zzv[i];
    }
}
