package com.google.android.gms.internal;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import com.google.android.gms.ads.AdSize;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public class zzec extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzec> CREATOR = new zzed();
    public final int height;
    public final int heightPixels;
    public final int versionCode;
    public final int width;
    public final int widthPixels;
    public final String zzzk;
    public final boolean zzzl;
    public final zzec[] zzzm;
    public final boolean zzzn;
    public final boolean zzzo;
    public boolean zzzp;

    public zzec() {
        this(5, "interstitial_mb", 0, 0, true, 0, 0, null, false, false, false);
    }

    zzec(int i, String str, int i2, int i3, boolean z, int i4, int i5, zzec[] zzecVarArr, boolean z2, boolean z3, boolean z4) {
        this.versionCode = i;
        this.zzzk = str;
        this.height = i2;
        this.heightPixels = i3;
        this.zzzl = z;
        this.width = i4;
        this.widthPixels = i5;
        this.zzzm = zzecVarArr;
        this.zzzn = z2;
        this.zzzo = z3;
        this.zzzp = z4;
    }

    public zzec(Context context, AdSize adSize) {
        this(context, new AdSize[]{adSize});
    }

    public zzec(Context context, AdSize[] adSizeArr) {
        int i;
        AdSize adSize = adSizeArr[0];
        this.versionCode = 5;
        this.zzzl = false;
        this.zzzo = adSize.isFluid();
        if (this.zzzo) {
            this.width = AdSize.BANNER.getWidth();
            this.height = AdSize.BANNER.getHeight();
        } else {
            this.width = adSize.getWidth();
            this.height = adSize.getHeight();
        }
        boolean z = this.width == -1;
        boolean z2 = this.height == -2;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (z) {
            if (zzeh.zzeO().zzQ(context) && zzeh.zzeO().zzR(context)) {
                this.widthPixels = zza(displayMetrics) - zzeh.zzeO().zzS(context);
            } else {
                this.widthPixels = zza(displayMetrics);
            }
            double d = this.widthPixels / displayMetrics.density;
            int i2 = (int) d;
            i = d - ((double) ((int) d)) >= 0.01d ? i2 + 1 : i2;
        } else {
            int i3 = this.width;
            this.widthPixels = zzeh.zzeO().zza(displayMetrics, this.width);
            i = i3;
        }
        int iZzc = z2 ? zzc(displayMetrics) : this.height;
        this.heightPixels = zzeh.zzeO().zza(displayMetrics, iZzc);
        if (z || z2) {
            this.zzzk = new StringBuilder(26).append(i).append("x").append(iZzc).append("_as").toString();
        } else if (this.zzzo) {
            this.zzzk = "320x50_mb";
        } else {
            this.zzzk = adSize.toString();
        }
        if (adSizeArr.length > 1) {
            this.zzzm = new zzec[adSizeArr.length];
            for (int i4 = 0; i4 < adSizeArr.length; i4++) {
                this.zzzm[i4] = new zzec(context, adSizeArr[i4]);
            }
        } else {
            this.zzzm = null;
        }
        this.zzzn = false;
        this.zzzp = false;
    }

    public zzec(zzec zzecVar, zzec[] zzecVarArr) {
        this(5, zzecVar.zzzk, zzecVar.height, zzecVar.heightPixels, zzecVar.zzzl, zzecVar.width, zzecVar.widthPixels, zzecVarArr, zzecVar.zzzn, zzecVar.zzzo, zzecVar.zzzp);
    }

    public static int zza(DisplayMetrics displayMetrics) {
        return displayMetrics.widthPixels;
    }

    public static int zzb(DisplayMetrics displayMetrics) {
        return (int) (zzc(displayMetrics) * displayMetrics.density);
    }

    private static int zzc(DisplayMetrics displayMetrics) {
        int i = (int) (displayMetrics.heightPixels / displayMetrics.density);
        if (i <= 400) {
            return 32;
        }
        return i <= 720 ? 50 : 90;
    }

    public static zzec zzez() {
        return new zzec(5, "reward_mb", 0, 0, true, 0, 0, null, false, false, false);
    }

    public static zzec zzj(Context context) {
        return new zzec(5, "320x50_mb", 0, 0, false, 0, 0, null, true, false, false);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzed.zza(this, parcel, i);
    }

    public AdSize zzeA() {
        return com.google.android.gms.ads.zza.zza(this.width, this.height, this.zzzk);
    }

    public void zzl(boolean z) {
        this.zzzp = z;
    }
}
