package com.google.android.gms.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbup implements Cloneable {
    private static final zzbuq zzcrZ = new zzbuq();
    private int mSize;
    private boolean zzcsa;
    private int[] zzcsb;
    private zzbuq[] zzcsc;

    zzbup() {
        this(10);
    }

    zzbup(int i) {
        this.zzcsa = false;
        int iIdealIntArraySize = idealIntArraySize(i);
        this.zzcsb = new int[iIdealIntArraySize];
        this.zzcsc = new zzbuq[iIdealIntArraySize];
        this.mSize = 0;
    }

    private int idealByteArraySize(int i) {
        for (int i2 = 4; i2 < 32; i2++) {
            if (i <= (1 << i2) - 12) {
                return (1 << i2) - 12;
            }
        }
        return i;
    }

    private int idealIntArraySize(int i) {
        return idealByteArraySize(i * 4) / 4;
    }

    private boolean zza(int[] iArr, int[] iArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private boolean zza(zzbuq[] zzbuqVarArr, zzbuq[] zzbuqVarArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (!zzbuqVarArr[i2].equals(zzbuqVarArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    private int zzqz(int i) {
        int i2 = 0;
        int i3 = this.mSize - 1;
        while (i2 <= i3) {
            int i4 = (i2 + i3) >>> 1;
            int i5 = this.zzcsb[i4];
            if (i5 < i) {
                i2 = i4 + 1;
            } else {
                if (i5 <= i) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return i2 ^ (-1);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof zzbup)) {
                return false;
            }
            zzbup zzbupVar = (zzbup) obj;
            if (size() != zzbupVar.size() || !zza(this.zzcsb, zzbupVar.zzcsb, this.mSize) || !zza(this.zzcsc, zzbupVar.zzcsc, this.mSize)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 17;
        for (int i = 0; i < this.mSize; i++) {
            iHashCode = (((iHashCode * 31) + this.zzcsb[i]) * 31) + this.zzcsc[i].hashCode();
        }
        return iHashCode;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    int size() {
        return this.mSize;
    }

    void zza(int i, zzbuq zzbuqVar) {
        int iZzqz = zzqz(i);
        if (iZzqz >= 0) {
            this.zzcsc[iZzqz] = zzbuqVar;
            return;
        }
        int i2 = iZzqz ^ (-1);
        if (i2 < this.mSize && this.zzcsc[i2] == zzcrZ) {
            this.zzcsb[i2] = i;
            this.zzcsc[i2] = zzbuqVar;
            return;
        }
        if (this.mSize >= this.zzcsb.length) {
            int iIdealIntArraySize = idealIntArraySize(this.mSize + 1);
            int[] iArr = new int[iIdealIntArraySize];
            zzbuq[] zzbuqVarArr = new zzbuq[iIdealIntArraySize];
            System.arraycopy(this.zzcsb, 0, iArr, 0, this.zzcsb.length);
            System.arraycopy(this.zzcsc, 0, zzbuqVarArr, 0, this.zzcsc.length);
            this.zzcsb = iArr;
            this.zzcsc = zzbuqVarArr;
        }
        if (this.mSize - i2 != 0) {
            System.arraycopy(this.zzcsb, i2, this.zzcsb, i2 + 1, this.mSize - i2);
            System.arraycopy(this.zzcsc, i2, this.zzcsc, i2 + 1, this.mSize - i2);
        }
        this.zzcsb[i2] = i;
        this.zzcsc[i2] = zzbuqVar;
        this.mSize++;
    }

    /* JADX INFO: renamed from: zzacP, reason: merged with bridge method [inline-methods] */
    public final zzbup clone() {
        int size = size();
        zzbup zzbupVar = new zzbup(size);
        System.arraycopy(this.zzcsb, 0, zzbupVar.zzcsb, 0, size);
        for (int i = 0; i < size; i++) {
            if (this.zzcsc[i] != null) {
                zzbupVar.zzcsc[i] = (zzbuq) this.zzcsc[i].clone();
            }
        }
        zzbupVar.mSize = size;
        return zzbupVar;
    }

    zzbuq zzqx(int i) {
        int iZzqz = zzqz(i);
        if (iZzqz < 0 || this.zzcsc[iZzqz] == zzcrZ) {
            return null;
        }
        return this.zzcsc[iZzqz];
    }

    zzbuq zzqy(int i) {
        return this.zzcsc[i];
    }
}
