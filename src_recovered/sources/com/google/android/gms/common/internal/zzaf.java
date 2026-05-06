package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zzr;

/* JADX INFO: loaded from: classes2.dex */
public class zzaf extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzaf> CREATOR = new zzag();
    final int mVersionCode;
    IBinder zzaDx;
    private ConnectionResult zzaFh;
    private boolean zzaFi;
    private boolean zzazX;

    zzaf(int i, IBinder iBinder, ConnectionResult connectionResult, boolean z, boolean z2) {
        this.mVersionCode = i;
        this.zzaDx = iBinder;
        this.zzaFh = connectionResult;
        this.zzazX = z;
        this.zzaFi = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof zzaf)) {
                return false;
            }
            zzaf zzafVar = (zzaf) obj;
            if (!this.zzaFh.equals(zzafVar.zzaFh) || !zzxz().equals(zzafVar.zzxz())) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzag.zza(this, parcel, i);
    }

    public ConnectionResult zzxA() {
        return this.zzaFh;
    }

    public boolean zzxB() {
        return this.zzazX;
    }

    public boolean zzxC() {
        return this.zzaFi;
    }

    public zzr zzxz() {
        return zzr.zza.zzbr(this.zzaDx);
    }
}
