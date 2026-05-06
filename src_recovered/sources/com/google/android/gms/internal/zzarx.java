package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import com.google.android.gms.internal.zzarp;
import com.google.android.gms.location.zzl;
import com.google.android.gms.location.zzm;

/* JADX INFO: loaded from: classes2.dex */
public class zzarx extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzarx> CREATOR = new zzary();
    PendingIntent mPendingIntent;
    private final int mVersionCode;
    int zzbkr;
    zzarv zzbks;
    com.google.android.gms.location.zzm zzbkt;
    com.google.android.gms.location.zzl zzbku;
    zzarp zzbkv;

    zzarx(int i, int i2, zzarv zzarvVar, IBinder iBinder, PendingIntent pendingIntent, IBinder iBinder2, IBinder iBinder3) {
        this.mVersionCode = i;
        this.zzbkr = i2;
        this.zzbks = zzarvVar;
        this.zzbkt = iBinder == null ? null : zzm.zza.zzde(iBinder);
        this.mPendingIntent = pendingIntent;
        this.zzbku = iBinder2 == null ? null : zzl.zza.zzdd(iBinder2);
        this.zzbkv = iBinder3 != null ? zzarp.zza.zzdg(iBinder3) : null;
    }

    public static zzarx zza(zzarv zzarvVar, PendingIntent pendingIntent, @Nullable zzarp zzarpVar) {
        return new zzarx(1, 1, zzarvVar, null, pendingIntent, null, zzarpVar != null ? zzarpVar.asBinder() : null);
    }

    public static zzarx zza(zzarv zzarvVar, com.google.android.gms.location.zzl zzlVar, @Nullable zzarp zzarpVar) {
        return new zzarx(1, 1, zzarvVar, null, null, zzlVar.asBinder(), zzarpVar != null ? zzarpVar.asBinder() : null);
    }

    public static zzarx zza(zzarv zzarvVar, com.google.android.gms.location.zzm zzmVar, @Nullable zzarp zzarpVar) {
        return new zzarx(1, 1, zzarvVar, zzmVar.asBinder(), null, null, zzarpVar != null ? zzarpVar.asBinder() : null);
    }

    public static zzarx zza(com.google.android.gms.location.zzl zzlVar, @Nullable zzarp zzarpVar) {
        return new zzarx(1, 2, null, null, null, zzlVar.asBinder(), zzarpVar != null ? zzarpVar.asBinder() : null);
    }

    public static zzarx zza(com.google.android.gms.location.zzm zzmVar, @Nullable zzarp zzarpVar) {
        return new zzarx(1, 2, null, zzmVar.asBinder(), null, null, zzarpVar != null ? zzarpVar.asBinder() : null);
    }

    public static zzarx zzb(PendingIntent pendingIntent, @Nullable zzarp zzarpVar) {
        return new zzarx(1, 2, null, null, pendingIntent, null, zzarpVar != null ? zzarpVar.asBinder() : null);
    }

    int getVersionCode() {
        return this.mVersionCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzary.zza(this, parcel, i);
    }

    IBinder zzHD() {
        if (this.zzbkt == null) {
            return null;
        }
        return this.zzbkt.asBinder();
    }

    IBinder zzHE() {
        if (this.zzbku == null) {
            return null;
        }
        return this.zzbku.asBinder();
    }

    IBinder zzHF() {
        if (this.zzbkv == null) {
            return null;
        }
        return this.zzbkv.asBinder();
    }
}
