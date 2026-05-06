package com.google.android.gms.ads;

import android.content.Context;
import com.google.android.gms.internal.zzec;
import com.google.android.gms.internal.zzeh;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.runtime.util.ScreenDensityUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AdSize {
    public static final int AUTO_HEIGHT = -2;
    public static final int FULL_WIDTH = -1;
    private final int zzrG;
    private final int zzrH;
    private final String zzrI;
    public static final AdSize BANNER = new AdSize(ScreenDensityUtil.DEFAULT_NORMAL_SHORT_DIMENSION, 50, "320x50_mb");
    public static final AdSize FULL_BANNER = new AdSize(468, 60, "468x60_as");
    public static final AdSize LARGE_BANNER = new AdSize(ScreenDensityUtil.DEFAULT_NORMAL_SHORT_DIMENSION, 100, "320x100_as");
    public static final AdSize LEADERBOARD = new AdSize(728, 90, "728x90_as");
    public static final AdSize MEDIUM_RECTANGLE = new AdSize(300, 250, "300x250_as");
    public static final AdSize WIDE_SKYSCRAPER = new AdSize(ComponentConstants.TEXTBOX_PREFERRED_WIDTH, 600, "160x600_as");
    public static final AdSize SMART_BANNER = new AdSize(-1, -2, "smart_banner");
    public static final AdSize FLUID = new AdSize(-3, -4, "fluid");
    public static final AdSize SEARCH = new AdSize(-3, 0, "search_v2");

    /* JADX WARN: Illegal instructions before constructor call */
    public AdSize(int i, int i2) {
        String strValueOf = i == -1 ? "FULL" : String.valueOf(i);
        String strValueOf2 = i2 == -2 ? "AUTO" : String.valueOf(i2);
        String strValueOf3 = String.valueOf("_as");
        this(i, i2, new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length()).append(strValueOf).append("x").append(strValueOf2).append(strValueOf3).toString());
    }

    AdSize(int i, int i2, String str) {
        if (i < 0 && i != -1 && i != -3) {
            throw new IllegalArgumentException(new StringBuilder(37).append("Invalid width for AdSize: ").append(i).toString());
        }
        if (i2 < 0 && i2 != -2 && i2 != -4) {
            throw new IllegalArgumentException(new StringBuilder(38).append("Invalid height for AdSize: ").append(i2).toString());
        }
        this.zzrG = i;
        this.zzrH = i2;
        this.zzrI = str;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof AdSize)) {
                return false;
            }
            AdSize adSize = (AdSize) obj;
            if (this.zzrG != adSize.zzrG || this.zzrH != adSize.zzrH || !this.zzrI.equals(adSize.zzrI)) {
                return false;
            }
        }
        return true;
    }

    public int getHeight() {
        return this.zzrH;
    }

    public int getHeightInPixels(Context context) {
        switch (this.zzrH) {
            case -4:
            case -3:
                return -1;
            case -2:
                return zzec.zzb(context.getResources().getDisplayMetrics());
            default:
                return zzeh.zzeO().zzb(context, this.zzrH);
        }
    }

    public int getWidth() {
        return this.zzrG;
    }

    public int getWidthInPixels(Context context) {
        switch (this.zzrG) {
            case -4:
            case -3:
                return -1;
            case -2:
            default:
                return zzeh.zzeO().zzb(context, this.zzrG);
            case -1:
                return zzec.zza(context.getResources().getDisplayMetrics());
        }
    }

    public int hashCode() {
        return this.zzrI.hashCode();
    }

    public boolean isAutoHeight() {
        return this.zzrH == -2;
    }

    public boolean isFluid() {
        return this.zzrG == -3 && this.zzrH == -4;
    }

    public boolean isFullWidth() {
        return this.zzrG == -1;
    }

    public String toString() {
        return this.zzrI;
    }
}
