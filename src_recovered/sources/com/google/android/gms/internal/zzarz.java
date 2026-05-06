package com.google.android.gms.internal;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.Geofence;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class zzarz extends com.google.android.gms.common.internal.safeparcel.zza implements Geofence {
    public static final Parcelable.Creator<zzarz> CREATOR = new zzasa();
    private final int mVersionCode;
    private final String zzOn;
    private final int zzbja;
    private final short zzbjc;
    private final double zzbjd;
    private final double zzbje;
    private final float zzbjf;
    private final int zzbjg;
    private final int zzbjh;
    private final long zzbkw;

    public zzarz(int i, String str, int i2, short s, double d, double d2, float f, long j, int i3, int i4) {
        zzeX(str);
        zzf(f);
        zza(d, d2);
        int iZzks = zzks(i2);
        this.mVersionCode = i;
        this.zzbjc = s;
        this.zzOn = str;
        this.zzbjd = d;
        this.zzbje = d2;
        this.zzbjf = f;
        this.zzbkw = j;
        this.zzbja = iZzks;
        this.zzbjg = i3;
        this.zzbjh = i4;
    }

    public zzarz(String str, int i, short s, double d, double d2, float f, long j, int i2, int i3) {
        this(1, str, i, s, d, d2, f, j, i2, i3);
    }

    private static void zza(double d, double d2) {
        if (d > 90.0d || d < -90.0d) {
            throw new IllegalArgumentException(new StringBuilder(42).append("invalid latitude: ").append(d).toString());
        }
        if (d2 > 180.0d || d2 < -180.0d) {
            throw new IllegalArgumentException(new StringBuilder(43).append("invalid longitude: ").append(d2).toString());
        }
    }

    private static void zzeX(String str) {
        if (str == null || str.length() > 100) {
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "requestId is null or too long: ".concat(strValueOf) : new String("requestId is null or too long: "));
        }
    }

    private static void zzf(float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException(new StringBuilder(31).append("invalid radius: ").append(f).toString());
        }
    }

    private static int zzks(int i) {
        int i2 = i & 7;
        if (i2 == 0) {
            throw new IllegalArgumentException(new StringBuilder(46).append("No supported transition specified: ").append(i).toString());
        }
        return i2;
    }

    @SuppressLint({"DefaultLocale"})
    private static String zzkt(int i) {
        switch (i) {
            case 1:
                return "CIRCLE";
            default:
                return null;
        }
    }

    public static zzarz zzw(byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        zzarz zzarzVarCreateFromParcel = CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return zzarzVarCreateFromParcel;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || !(obj instanceof zzarz)) {
                return false;
            }
            zzarz zzarzVar = (zzarz) obj;
            if (this.zzbjf != zzarzVar.zzbjf || this.zzbjd != zzarzVar.zzbjd || this.zzbje != zzarzVar.zzbje || this.zzbjc != zzarzVar.zzbjc) {
                return false;
            }
        }
        return true;
    }

    public long getExpirationTime() {
        return this.zzbkw;
    }

    public double getLatitude() {
        return this.zzbjd;
    }

    public double getLongitude() {
        return this.zzbje;
    }

    public float getRadius() {
        return this.zzbjf;
    }

    @Override // com.google.android.gms.location.Geofence
    public String getRequestId() {
        return this.zzOn;
    }

    public int getVersionCode() {
        return this.mVersionCode;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.zzbjd);
        int i = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.zzbje);
        return ((((((((i + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31) + Float.floatToIntBits(this.zzbjf)) * 31) + this.zzbjc) * 31) + this.zzbja;
    }

    public String toString() {
        return String.format(Locale.US, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", zzkt(this.zzbjc), this.zzOn, Integer.valueOf(this.zzbja), Double.valueOf(this.zzbjd), Double.valueOf(this.zzbje), Float.valueOf(this.zzbjf), Integer.valueOf(this.zzbjg / 1000), Integer.valueOf(this.zzbjh), Long.valueOf(this.zzbkw));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzasa.zza(this, parcel, i);
    }

    public short zzHG() {
        return this.zzbjc;
    }

    public int zzHH() {
        return this.zzbja;
    }

    public int zzHI() {
        return this.zzbjg;
    }

    public int zzHJ() {
        return this.zzbjh;
    }
}
