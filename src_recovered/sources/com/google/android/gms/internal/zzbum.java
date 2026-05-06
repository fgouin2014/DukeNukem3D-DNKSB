package com.google.android.gms.internal;

import android.support.v4.media.TransportMediator;
import gnu.expr.Declaration;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbum {
    private final ByteBuffer zzcrW;

    public static class zza extends IOException {
        zza(int i, int i2) {
            super(new StringBuilder(108).append("CodedOutputStream was writing to a flat byte array and ran out of space (pos ").append(i).append(" limit ").append(i2).append(").").toString());
        }
    }

    private zzbum(ByteBuffer byteBuffer) {
        this.zzcrW = byteBuffer;
        this.zzcrW.order(ByteOrder.LITTLE_ENDIAN);
    }

    private zzbum(byte[] bArr, int i, int i2) {
        this(ByteBuffer.wrap(bArr, i, i2));
    }

    public static int zzH(int i, int i2) {
        return zzqs(i) + zzqp(i2);
    }

    public static int zzI(int i, int i2) {
        return zzqs(i) + zzqq(i2);
    }

    private static int zza(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        int i3 = i;
        while (i3 < length) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt < 2048) {
                i2 += (127 - cCharAt) >>> 31;
            } else {
                i2 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i3) < 65536) {
                        throw new IllegalArgumentException(new StringBuilder(39).append("Unpaired surrogate at index ").append(i3).toString());
                    }
                    i3++;
                }
            }
            i3++;
        }
        return i2;
    }

    private static int zza(CharSequence charSequence, byte[] bArr, int i, int i2) {
        int i3;
        int length = charSequence.length();
        int i4 = 0;
        int i5 = i + i2;
        while (i4 < length && i4 + i < i5) {
            char cCharAt = charSequence.charAt(i4);
            if (cCharAt >= 128) {
                break;
            }
            bArr[i + i4] = (byte) cCharAt;
            i4++;
        }
        if (i4 == length) {
            return i + length;
        }
        int i6 = i + i4;
        while (i4 < length) {
            char cCharAt2 = charSequence.charAt(i4);
            if (cCharAt2 < 128 && i6 < i5) {
                i3 = i6 + 1;
                bArr[i6] = (byte) cCharAt2;
            } else if (cCharAt2 < 2048 && i6 <= i5 - 2) {
                int i7 = i6 + 1;
                bArr[i6] = (byte) ((cCharAt2 >>> 6) | 960);
                i3 = i7 + 1;
                bArr[i7] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i6 > i5 - 3) {
                    if (i6 > i5 - 4) {
                        throw new ArrayIndexOutOfBoundsException(new StringBuilder(37).append("Failed writing ").append(cCharAt2).append(" at index ").append(i6).toString());
                    }
                    if (i4 + 1 != charSequence.length()) {
                        i4++;
                        char cCharAt3 = charSequence.charAt(i4);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            int i8 = i6 + 1;
                            bArr[i6] = (byte) ((codePoint >>> 18) | 240);
                            int i9 = i8 + 1;
                            bArr[i8] = (byte) (((codePoint >>> 12) & 63) | 128);
                            int i10 = i9 + 1;
                            bArr[i9] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i3 = i10 + 1;
                            bArr[i10] = (byte) ((codePoint & 63) | 128);
                        }
                    }
                    throw new IllegalArgumentException(new StringBuilder(39).append("Unpaired surrogate at index ").append(i4 - 1).toString());
                }
                int i11 = i6 + 1;
                bArr[i6] = (byte) ((cCharAt2 >>> '\f') | 480);
                int i12 = i11 + 1;
                bArr[i11] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                i3 = i12 + 1;
                bArr[i12] = (byte) ((cCharAt2 & '?') | 128);
            }
            i4++;
            i6 = i3;
        }
        return i6;
    }

    private static void zza(CharSequence charSequence, ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        if (!byteBuffer.hasArray()) {
            zzb(charSequence, byteBuffer);
            return;
        }
        try {
            byteBuffer.position(zza(charSequence, byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining()) - byteBuffer.arrayOffset());
        } catch (ArrayIndexOutOfBoundsException e) {
            BufferOverflowException bufferOverflowException = new BufferOverflowException();
            bufferOverflowException.initCause(e);
            throw bufferOverflowException;
        }
    }

    public static zzbum zzae(byte[] bArr) {
        return zzc(bArr, 0, bArr.length);
    }

    public static int zzag(byte[] bArr) {
        return zzqu(bArr.length) + bArr.length;
    }

    public static int zzb(int i, double d) {
        return zzqs(i) + 8;
    }

    public static int zzb(int i, zzbut zzbutVar) {
        return (zzqs(i) * 2) + zzd(zzbutVar);
    }

    private static int zzb(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        while (i < length && charSequence.charAt(i) < 128) {
            i++;
        }
        int i2 = i;
        int iZza = length;
        while (true) {
            if (i2 < length) {
                char cCharAt = charSequence.charAt(i2);
                if (cCharAt >= 2048) {
                    iZza += zza(charSequence, i2);
                    break;
                }
                i2++;
                iZza += (127 - cCharAt) >>> 31;
            } else {
                break;
            }
        }
        if (iZza < length) {
            throw new IllegalArgumentException(new StringBuilder(54).append("UTF-8 length does not fit in int: ").append(((long) iZza) + Declaration.TRANSIENT_ACCESS).toString());
        }
        return iZza;
    }

    private static void zzb(CharSequence charSequence, ByteBuffer byteBuffer) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt < 128) {
                byteBuffer.put((byte) cCharAt);
            } else if (cCharAt < 2048) {
                byteBuffer.put((byte) ((cCharAt >>> 6) | 960));
                byteBuffer.put((byte) ((cCharAt & '?') | 128));
            } else {
                if (cCharAt >= 55296 && 57343 >= cCharAt) {
                    if (i + 1 != charSequence.length()) {
                        i++;
                        char cCharAt2 = charSequence.charAt(i);
                        if (Character.isSurrogatePair(cCharAt, cCharAt2)) {
                            int codePoint = Character.toCodePoint(cCharAt, cCharAt2);
                            byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                            byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                            byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                            byteBuffer.put((byte) ((codePoint & 63) | 128));
                        }
                    }
                    throw new IllegalArgumentException(new StringBuilder(39).append("Unpaired surrogate at index ").append(i - 1).toString());
                }
                byteBuffer.put((byte) ((cCharAt >>> '\f') | 480));
                byteBuffer.put((byte) (((cCharAt >>> 6) & 63) | 128));
                byteBuffer.put((byte) ((cCharAt & '?') | 128));
            }
            i++;
        }
    }

    public static int zzba(long j) {
        return zzbe(j);
    }

    public static int zzbb(long j) {
        return zzbe(j);
    }

    public static int zzbc(long j) {
        return zzbe(zzbg(j));
    }

    public static int zzbe(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (Long.MIN_VALUE & j) == 0 ? 9 : 10;
    }

    public static long zzbg(long j) {
        return (j << 1) ^ (j >> 63);
    }

    public static int zzc(int i, zzbut zzbutVar) {
        return zzqs(i) + zze(zzbutVar);
    }

    public static int zzc(int i, byte[] bArr) {
        return zzqs(i) + zzag(bArr);
    }

    public static zzbum zzc(byte[] bArr, int i, int i2) {
        return new zzbum(bArr, i, i2);
    }

    public static int zzd(int i, float f) {
        return zzqs(i) + 4;
    }

    public static int zzd(zzbut zzbutVar) {
        return zzbutVar.zzacZ();
    }

    public static int zze(int i, long j) {
        return zzqs(i) + zzba(j);
    }

    public static int zze(zzbut zzbutVar) {
        int iZzacZ = zzbutVar.zzacZ();
        return iZzacZ + zzqu(iZzacZ);
    }

    public static int zzf(int i, long j) {
        return zzqs(i) + zzbb(j);
    }

    public static int zzg(int i, long j) {
        return zzqs(i) + 8;
    }

    public static int zzh(int i, long j) {
        return zzqs(i) + zzbc(j);
    }

    public static int zzh(int i, boolean z) {
        return zzqs(i) + 1;
    }

    public static int zzkc(String str) {
        int iZzb = zzb(str);
        return iZzb + zzqu(iZzb);
    }

    public static int zzqp(int i) {
        if (i >= 0) {
            return zzqu(i);
        }
        return 10;
    }

    public static int zzqq(int i) {
        return zzqu(zzqw(i));
    }

    public static int zzqs(int i) {
        return zzqu(zzbuw.zzK(i, 0));
    }

    public static int zzqu(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return ((-268435456) & i) == 0 ? 4 : 5;
    }

    public static int zzqw(int i) {
        return (i << 1) ^ (i >> 31);
    }

    public static int zzr(int i, String str) {
        return zzqs(i) + zzkc(str);
    }

    public void zzF(int i, int i2) throws IOException {
        zzJ(i, 0);
        zzqn(i2);
    }

    public void zzG(int i, int i2) throws IOException {
        zzJ(i, 0);
        zzqo(i2);
    }

    public void zzJ(int i, int i2) throws IOException {
        zzqt(zzbuw.zzK(i, i2));
    }

    public void zza(int i, double d) throws IOException {
        zzJ(i, 1);
        zzn(d);
    }

    public void zza(int i, long j) throws IOException {
        zzJ(i, 0);
        zzaW(j);
    }

    public void zza(int i, zzbut zzbutVar) throws IOException {
        zzJ(i, 2);
        zzc(zzbutVar);
    }

    public void zzaW(long j) throws IOException {
        zzbd(j);
    }

    public void zzaX(long j) throws IOException {
        zzbd(j);
    }

    public void zzaY(long j) throws IOException {
        zzbf(j);
    }

    public void zzaZ(long j) throws IOException {
        zzbd(zzbg(j));
    }

    public int zzacL() {
        return this.zzcrW.remaining();
    }

    public void zzacM() {
        if (zzacL() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public void zzaf(byte[] bArr) throws IOException {
        zzqt(bArr.length);
        zzah(bArr);
    }

    public void zzah(byte[] bArr) throws IOException {
        zzd(bArr, 0, bArr.length);
    }

    public void zzb(int i, long j) throws IOException {
        zzJ(i, 0);
        zzaX(j);
    }

    public void zzb(int i, byte[] bArr) throws IOException {
        zzJ(i, 2);
        zzaf(bArr);
    }

    public void zzb(zzbut zzbutVar) throws IOException {
        zzbutVar.zza(this);
    }

    public void zzbd(long j) throws IOException {
        while (((-128) & j) != 0) {
            zzqr((((int) j) & TransportMediator.KEYCODE_MEDIA_PAUSE) | 128);
            j >>>= 7;
        }
        zzqr((int) j);
    }

    public void zzbf(long j) throws IOException {
        if (this.zzcrW.remaining() < 8) {
            throw new zza(this.zzcrW.position(), this.zzcrW.limit());
        }
        this.zzcrW.putLong(j);
    }

    public void zzbl(boolean z) throws IOException {
        zzqr(z ? 1 : 0);
    }

    public void zzc(byte b) throws IOException {
        if (!this.zzcrW.hasRemaining()) {
            throw new zza(this.zzcrW.position(), this.zzcrW.limit());
        }
        this.zzcrW.put(b);
    }

    public void zzc(int i, float f) throws IOException {
        zzJ(i, 5);
        zzk(f);
    }

    public void zzc(int i, long j) throws IOException {
        zzJ(i, 1);
        zzaY(j);
    }

    public void zzc(zzbut zzbutVar) throws IOException {
        zzqt(zzbutVar.zzacY());
        zzbutVar.zza(this);
    }

    public void zzd(int i, long j) throws IOException {
        zzJ(i, 0);
        zzaZ(j);
    }

    public void zzd(byte[] bArr, int i, int i2) throws IOException {
        if (this.zzcrW.remaining() < i2) {
            throw new zza(this.zzcrW.position(), this.zzcrW.limit());
        }
        this.zzcrW.put(bArr, i, i2);
    }

    public void zzg(int i, boolean z) throws IOException {
        zzJ(i, 0);
        zzbl(z);
    }

    public void zzk(float f) throws IOException {
        zzqv(Float.floatToIntBits(f));
    }

    public void zzkb(String str) throws IOException {
        try {
            int iZzqu = zzqu(str.length());
            if (iZzqu != zzqu(str.length() * 3)) {
                zzqt(zzb(str));
                zza(str, this.zzcrW);
                return;
            }
            int iPosition = this.zzcrW.position();
            if (this.zzcrW.remaining() < iZzqu) {
                throw new zza(iZzqu + iPosition, this.zzcrW.limit());
            }
            this.zzcrW.position(iPosition + iZzqu);
            zza(str, this.zzcrW);
            int iPosition2 = this.zzcrW.position();
            this.zzcrW.position(iPosition);
            zzqt((iPosition2 - iPosition) - iZzqu);
            this.zzcrW.position(iPosition2);
        } catch (BufferOverflowException e) {
            zza zzaVar = new zza(this.zzcrW.position(), this.zzcrW.limit());
            zzaVar.initCause(e);
            throw zzaVar;
        }
    }

    public void zzn(double d) throws IOException {
        zzbf(Double.doubleToLongBits(d));
    }

    public void zzq(int i, String str) throws IOException {
        zzJ(i, 2);
        zzkb(str);
    }

    public void zzqn(int i) throws IOException {
        if (i >= 0) {
            zzqt(i);
        } else {
            zzbd(i);
        }
    }

    public void zzqo(int i) throws IOException {
        zzqt(zzqw(i));
    }

    public void zzqr(int i) throws IOException {
        zzc((byte) i);
    }

    public void zzqt(int i) throws IOException {
        while ((i & (-128)) != 0) {
            zzqr((i & TransportMediator.KEYCODE_MEDIA_PAUSE) | 128);
            i >>>= 7;
        }
        zzqr(i);
    }

    public void zzqv(int i) throws IOException {
        if (this.zzcrW.remaining() < 4) {
            throw new zza(this.zzcrW.position(), this.zzcrW.limit());
        }
        this.zzcrW.putInt(i);
    }
}
