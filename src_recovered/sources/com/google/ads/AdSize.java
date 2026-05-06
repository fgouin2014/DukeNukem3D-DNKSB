package com.google.ads;

import android.content.Context;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.runtime.util.ScreenDensityUtil;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class AdSize {
    public static final int AUTO_HEIGHT = -2;
    public static final int FULL_WIDTH = -1;
    public static final int LANDSCAPE_AD_HEIGHT = 32;
    public static final int LARGE_AD_HEIGHT = 90;
    public static final int PORTRAIT_AD_HEIGHT = 50;
    private final com.google.android.gms.ads.AdSize zzaI;
    public static final AdSize SMART_BANNER = new AdSize(-1, -2, "mb");
    public static final AdSize BANNER = new AdSize(ScreenDensityUtil.DEFAULT_NORMAL_SHORT_DIMENSION, 50, "mb");
    public static final AdSize IAB_MRECT = new AdSize(300, 250, "as");
    public static final AdSize IAB_BANNER = new AdSize(468, 60, "as");
    public static final AdSize IAB_LEADERBOARD = new AdSize(728, 90, "as");
    public static final AdSize IAB_WIDE_SKYSCRAPER = new AdSize(ComponentConstants.TEXTBOX_PREFERRED_WIDTH, 600, "as");

    public AdSize(int i, int i2) {
        this(new com.google.android.gms.ads.AdSize(i, i2));
    }

    private AdSize(int i, int i2, String str) {
        this(new com.google.android.gms.ads.AdSize(i, i2));
    }

    public AdSize(com.google.android.gms.ads.AdSize adSize) {
        this.zzaI = adSize;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AdSize) {
            return this.zzaI.equals(((AdSize) obj).zzaI);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.ads.AdSize findBestSize(com.google.ads.AdSize... r12) {
        /*
            r11 = this;
            r0 = 0
            r10 = 1065353216(0x3f800000, float:1.0)
            if (r12 != 0) goto L6
        L5:
            return r0
        L6:
            r3 = 0
            int r5 = r11.getWidth()
            int r6 = r11.getHeight()
            int r7 = r12.length
            r1 = 0
            r4 = r1
        L12:
            if (r4 >= r7) goto L5
            r1 = r12[r4]
            int r2 = r1.getWidth()
            int r8 = r1.getHeight()
            boolean r9 = r11.isSizeAppropriate(r2, r8)
            if (r9 == 0) goto L3b
            int r2 = r2 * r8
            float r2 = (float) r2
            int r8 = r5 * r6
            float r8 = (float) r8
            float r2 = r2 / r8
            int r8 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r8 <= 0) goto L30
            float r2 = r10 / r2
        L30:
            int r8 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r8 <= 0) goto L3b
            r0 = r1
            r1 = r2
        L36:
            int r2 = r4 + 1
            r4 = r2
            r3 = r1
            goto L12
        L3b:
            r1 = r3
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.AdSize.findBestSize(com.google.ads.AdSize[]):com.google.ads.AdSize");
    }

    public int getHeight() {
        return this.zzaI.getHeight();
    }

    public int getHeightInPixels(Context context) {
        return this.zzaI.getHeightInPixels(context);
    }

    public int getWidth() {
        return this.zzaI.getWidth();
    }

    public int getWidthInPixels(Context context) {
        return this.zzaI.getWidthInPixels(context);
    }

    public int hashCode() {
        return this.zzaI.hashCode();
    }

    public boolean isAutoHeight() {
        return this.zzaI.isAutoHeight();
    }

    public boolean isCustomAdSize() {
        return false;
    }

    public boolean isFullWidth() {
        return this.zzaI.isFullWidth();
    }

    public boolean isSizeAppropriate(int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        return ((float) i) <= ((float) width) * 1.25f && ((float) i) >= ((float) width) * 0.8f && ((float) i2) <= ((float) height) * 1.25f && ((float) i2) >= ((float) height) * 0.8f;
    }

    public String toString() {
        return this.zzaI.toString();
    }
}
