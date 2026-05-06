package com.google.android.gms.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class zzbuq implements Cloneable {
    private Object value;
    private zzbuo<?, ?> zzcsd;
    private List<zzbuv> zzcse = new ArrayList();

    zzbuq() {
    }

    private byte[] toByteArray() throws IOException {
        byte[] bArr = new byte[zzv()];
        zza(zzbum.zzae(bArr));
        return bArr;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbuq)) {
            return false;
        }
        zzbuq zzbuqVar = (zzbuq) obj;
        if (this.value != null && zzbuqVar.value != null) {
            if (this.zzcsd == zzbuqVar.zzcsd) {
                return !this.zzcsd.zzciF.isArray() ? this.value.equals(zzbuqVar.value) : this.value instanceof byte[] ? Arrays.equals((byte[]) this.value, (byte[]) zzbuqVar.value) : this.value instanceof int[] ? Arrays.equals((int[]) this.value, (int[]) zzbuqVar.value) : this.value instanceof long[] ? Arrays.equals((long[]) this.value, (long[]) zzbuqVar.value) : this.value instanceof float[] ? Arrays.equals((float[]) this.value, (float[]) zzbuqVar.value) : this.value instanceof double[] ? Arrays.equals((double[]) this.value, (double[]) zzbuqVar.value) : this.value instanceof boolean[] ? Arrays.equals((boolean[]) this.value, (boolean[]) zzbuqVar.value) : Arrays.deepEquals((Object[]) this.value, (Object[]) zzbuqVar.value);
            }
            return false;
        }
        if (this.zzcse != null && zzbuqVar.zzcse != null) {
            return this.zzcse.equals(zzbuqVar.zzcse);
        }
        try {
            return Arrays.equals(toByteArray(), zzbuqVar.toByteArray());
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public int hashCode() {
        try {
            return Arrays.hashCode(toByteArray()) + 527;
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    void zza(zzbum zzbumVar) throws IOException {
        if (this.value != null) {
            this.zzcsd.zza(this.value, zzbumVar);
            return;
        }
        Iterator<zzbuv> it = this.zzcse.iterator();
        while (it.hasNext()) {
            it.next().zza(zzbumVar);
        }
    }

    void zza(zzbuv zzbuvVar) {
        this.zzcse.add(zzbuvVar);
    }

    /* JADX INFO: renamed from: zzacQ, reason: merged with bridge method [inline-methods] */
    public final zzbuq clone() {
        int i = 0;
        zzbuq zzbuqVar = new zzbuq();
        try {
            zzbuqVar.zzcsd = this.zzcsd;
            if (this.zzcse == null) {
                zzbuqVar.zzcse = null;
            } else {
                zzbuqVar.zzcse.addAll(this.zzcse);
            }
            if (this.value == null) {
                return zzbuqVar;
            }
            if (this.value instanceof zzbut) {
                zzbuqVar.value = (zzbut) ((zzbut) this.value).clone();
                return zzbuqVar;
            }
            if (this.value instanceof byte[]) {
                zzbuqVar.value = ((byte[]) this.value).clone();
                return zzbuqVar;
            }
            if (this.value instanceof byte[][]) {
                byte[][] bArr = (byte[][]) this.value;
                byte[][] bArr2 = new byte[bArr.length][];
                zzbuqVar.value = bArr2;
                for (int i2 = 0; i2 < bArr.length; i2++) {
                    bArr2[i2] = (byte[]) bArr[i2].clone();
                }
            } else {
                if (this.value instanceof boolean[]) {
                    zzbuqVar.value = ((boolean[]) this.value).clone();
                    return zzbuqVar;
                }
                if (this.value instanceof int[]) {
                    zzbuqVar.value = ((int[]) this.value).clone();
                    return zzbuqVar;
                }
                if (this.value instanceof long[]) {
                    zzbuqVar.value = ((long[]) this.value).clone();
                    return zzbuqVar;
                }
                if (this.value instanceof float[]) {
                    zzbuqVar.value = ((float[]) this.value).clone();
                    return zzbuqVar;
                }
                if (this.value instanceof double[]) {
                    zzbuqVar.value = ((double[]) this.value).clone();
                    return zzbuqVar;
                }
                if (this.value instanceof zzbut[]) {
                    zzbut[] zzbutVarArr = (zzbut[]) this.value;
                    zzbut[] zzbutVarArr2 = new zzbut[zzbutVarArr.length];
                    zzbuqVar.value = zzbutVarArr2;
                    while (true) {
                        int i3 = i;
                        if (i3 >= zzbutVarArr.length) {
                            break;
                        }
                        zzbutVarArr2[i3] = (zzbut) zzbutVarArr[i3].clone();
                        i = i3 + 1;
                    }
                }
            }
            return zzbuqVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    <T> T zzb(zzbuo<?, T> zzbuoVar) {
        if (this.value == null) {
            this.zzcsd = zzbuoVar;
            this.value = zzbuoVar.zzZ(this.zzcse);
            this.zzcse = null;
        } else if (!this.zzcsd.equals(zzbuoVar)) {
            throw new IllegalStateException("Tried to getExtension with a different Extension.");
        }
        return (T) this.value;
    }

    int zzv() {
        if (this.value != null) {
            return this.zzcsd.zzaR(this.value);
        }
        Iterator<zzbuv> it = this.zzcse.iterator();
        int iZzv = 0;
        while (it.hasNext()) {
            iZzv += it.next().zzv();
        }
        return iZzv;
    }
}
