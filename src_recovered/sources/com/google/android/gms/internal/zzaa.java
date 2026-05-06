package com.google.android.gms.internal;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class zzaa extends ByteArrayOutputStream {
    private final zzu zzap;

    public zzaa(zzu zzuVar, int i) {
        this.zzap = zzuVar;
        this.buf = this.zzap.zzb(Math.max(i, 256));
    }

    private void zzd(int i) {
        if (this.count + i <= this.buf.length) {
            return;
        }
        byte[] bArrZzb = this.zzap.zzb((this.count + i) * 2);
        System.arraycopy(this.buf, 0, bArrZzb, 0, this.count);
        this.zzap.zza(this.buf);
        this.buf = bArrZzb;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.zzap.zza(this.buf);
        this.buf = null;
        super.close();
    }

    public void finalize() {
        this.zzap.zza(this.buf);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public void write(int i) {
        synchronized (this) {
            zzd(1);
            super.write(i);
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        synchronized (this) {
            zzd(i2);
            super.write(bArr, i, i2);
        }
    }
}
