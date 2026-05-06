package com.google.android.gms.internal;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public final class zzdy extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzdy> CREATOR = new zzea();
    public final Bundle extras;
    public final int versionCode;
    public final long zzyF;
    public final int zzyG;
    public final List<String> zzyH;
    public final boolean zzyI;
    public final int zzyJ;
    public final boolean zzyK;
    public final String zzyL;
    public final zzfj zzyM;
    public final Location zzyN;
    public final String zzyO;
    public final Bundle zzyP;
    public final Bundle zzyQ;
    public final List<String> zzyR;
    public final String zzyS;
    public final String zzyT;
    public final boolean zzyU;

    public zzdy(int i, long j, Bundle bundle, int i2, List<String> list, boolean z, int i3, boolean z2, String str, zzfj zzfjVar, Location location, String str2, Bundle bundle2, Bundle bundle3, List<String> list2, String str3, String str4, boolean z3) {
        this.versionCode = i;
        this.zzyF = j;
        this.extras = bundle == null ? new Bundle() : bundle;
        this.zzyG = i2;
        this.zzyH = list;
        this.zzyI = z;
        this.zzyJ = i3;
        this.zzyK = z2;
        this.zzyL = str;
        this.zzyM = zzfjVar;
        this.zzyN = location;
        this.zzyO = str2;
        this.zzyP = bundle2 == null ? new Bundle() : bundle2;
        this.zzyQ = bundle3;
        this.zzyR = list2;
        this.zzyS = str3;
        this.zzyT = str4;
        this.zzyU = z3;
    }

    public static void zzj(zzdy zzdyVar) {
        zzdyVar.zzyP.putBundle("com.google.ads.mediation.admob.AdMobAdapter", zzdyVar.extras);
    }

    public boolean equals(Object obj) {
        if (obj instanceof zzdy) {
            zzdy zzdyVar = (zzdy) obj;
            if (this.versionCode == zzdyVar.versionCode && this.zzyF == zzdyVar.zzyF && com.google.android.gms.common.internal.zzaa.equal(this.extras, zzdyVar.extras) && this.zzyG == zzdyVar.zzyG && com.google.android.gms.common.internal.zzaa.equal(this.zzyH, zzdyVar.zzyH) && this.zzyI == zzdyVar.zzyI && this.zzyJ == zzdyVar.zzyJ && this.zzyK == zzdyVar.zzyK && com.google.android.gms.common.internal.zzaa.equal(this.zzyL, zzdyVar.zzyL) && com.google.android.gms.common.internal.zzaa.equal(this.zzyM, zzdyVar.zzyM) && com.google.android.gms.common.internal.zzaa.equal(this.zzyN, zzdyVar.zzyN) && com.google.android.gms.common.internal.zzaa.equal(this.zzyO, zzdyVar.zzyO) && com.google.android.gms.common.internal.zzaa.equal(this.zzyP, zzdyVar.zzyP) && com.google.android.gms.common.internal.zzaa.equal(this.zzyQ, zzdyVar.zzyQ) && com.google.android.gms.common.internal.zzaa.equal(this.zzyR, zzdyVar.zzyR) && com.google.android.gms.common.internal.zzaa.equal(this.zzyS, zzdyVar.zzyS) && com.google.android.gms.common.internal.zzaa.equal(this.zzyT, zzdyVar.zzyT) && this.zzyU == zzdyVar.zzyU) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzaa.hashCode(Integer.valueOf(this.versionCode), Long.valueOf(this.zzyF), this.extras, Integer.valueOf(this.zzyG), this.zzyH, Boolean.valueOf(this.zzyI), Integer.valueOf(this.zzyJ), Boolean.valueOf(this.zzyK), this.zzyL, this.zzyM, this.zzyN, this.zzyO, this.zzyP, this.zzyQ, this.zzyR, this.zzyS, this.zzyT, Boolean.valueOf(this.zzyU));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzea.zza(this, parcel, i);
    }
}
