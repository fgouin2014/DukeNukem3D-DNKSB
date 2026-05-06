package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public final class zznx extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zznx> CREATOR = new zzny();
    public final int versionCode;
    public final zzdy zzRd;
    public final String zzvd;

    public zznx(int i, zzdy zzdyVar, String str) {
        this.versionCode = i;
        this.zzRd = zzdyVar;
        this.zzvd = str;
    }

    public zznx(zzdy zzdyVar, String str) {
        this(1, zzdyVar, str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzny.zza(this, parcel, i);
    }
}
