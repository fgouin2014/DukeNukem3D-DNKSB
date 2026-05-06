package com.google.android.gms.internal;

import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public class zzfl extends zzec {
    public zzfl(zzec zzecVar) {
        super(zzecVar.versionCode, zzecVar.zzzk, zzecVar.height, zzecVar.heightPixels, zzecVar.zzzl, zzecVar.width, zzecVar.widthPixels, zzecVar.zzzm, zzecVar.zzzn, zzecVar.zzzo, zzecVar.zzzp);
    }

    @Override // com.google.android.gms.internal.zzec, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, this.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, this.zzzk, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, this.height);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, this.width);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }
}
