package com.google.android.gms.common.images;

/* JADX INFO: loaded from: classes2.dex */
public final class Size {
    private final int zzrG;
    private final int zzrH;

    public Size(int i, int i2) {
        this.zzrG = i;
        this.zzrH = i2;
    }

    public static Size parseSize(String str) throws NumberFormatException {
        if (str == null) {
            throw new IllegalArgumentException("string must not be null");
        }
        int iIndexOf = str.indexOf(42);
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(120);
        }
        if (iIndexOf < 0) {
            throw zzdm(str);
        }
        try {
            return new Size(Integer.parseInt(str.substring(0, iIndexOf)), Integer.parseInt(str.substring(iIndexOf + 1)));
        } catch (NumberFormatException e) {
            throw zzdm(str);
        }
    }

    private static NumberFormatException zzdm(String str) {
        throw new NumberFormatException(new StringBuilder(String.valueOf(str).length() + 16).append("Invalid Size: \"").append(str).append("\"").toString());
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Size) {
                Size size = (Size) obj;
                return this.zzrG == size.zzrG && this.zzrH == size.zzrH;
            }
        }
        return false;
    }

    public int getHeight() {
        return this.zzrH;
    }

    public int getWidth() {
        return this.zzrG;
    }

    public int hashCode() {
        return this.zzrH ^ ((this.zzrG << 16) | (this.zzrG >>> 16));
    }

    public String toString() {
        int i = this.zzrG;
        return new StringBuilder(23).append(i).append("x").append(this.zzrH).toString();
    }
}
