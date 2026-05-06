package com.google.android.gms.internal;

import android.os.SystemClock;
import com.google.android.gms.internal.zzb;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class zzv implements com.google.android.gms.internal.zzb {
    private final Map<String, zza> zzav;
    private long zzaw;
    private final File zzax;
    private final int zzay;

    static class zza {
        public String zza;
        public String zzaA;
        public long zzaz;
        public long zzb;
        public long zzc;
        public long zzd;
        public long zze;
        public Map<String, String> zzf;

        private zza() {
        }

        public zza(String str, zzb.zza zzaVar) {
            this.zzaA = str;
            this.zzaz = zzaVar.data.length;
            this.zza = zzaVar.zza;
            this.zzb = zzaVar.zzb;
            this.zzc = zzaVar.zzc;
            this.zzd = zzaVar.zzd;
            this.zze = zzaVar.zze;
            this.zzf = zzaVar.zzf;
        }

        public static zza zzf(InputStream inputStream) throws IOException {
            zza zzaVar = new zza();
            if (zzv.zzb(inputStream) != 538247942) {
                throw new IOException();
            }
            zzaVar.zzaA = zzv.zzd(inputStream);
            zzaVar.zza = zzv.zzd(inputStream);
            if (zzaVar.zza.equals("")) {
                zzaVar.zza = null;
            }
            zzaVar.zzb = zzv.zzc(inputStream);
            zzaVar.zzc = zzv.zzc(inputStream);
            zzaVar.zzd = zzv.zzc(inputStream);
            zzaVar.zze = zzv.zzc(inputStream);
            zzaVar.zzf = zzv.zze(inputStream);
            return zzaVar;
        }

        public boolean zza(OutputStream outputStream) {
            try {
                zzv.zza(outputStream, 538247942);
                zzv.zza(outputStream, this.zzaA);
                zzv.zza(outputStream, this.zza == null ? "" : this.zza);
                zzv.zza(outputStream, this.zzb);
                zzv.zza(outputStream, this.zzc);
                zzv.zza(outputStream, this.zzd);
                zzv.zza(outputStream, this.zze);
                zzv.zza(this.zzf, outputStream);
                outputStream.flush();
                return true;
            } catch (IOException e) {
                zzs.zzb("%s", e.toString());
                return false;
            }
        }

        public zzb.zza zzb(byte[] bArr) {
            zzb.zza zzaVar = new zzb.zza();
            zzaVar.data = bArr;
            zzaVar.zza = this.zza;
            zzaVar.zzb = this.zzb;
            zzaVar.zzc = this.zzc;
            zzaVar.zzd = this.zzd;
            zzaVar.zze = this.zze;
            zzaVar.zzf = this.zzf;
            return zzaVar;
        }
    }

    private static class zzb extends FilterInputStream {
        private int zzaB;

        private zzb(InputStream inputStream) {
            super(inputStream);
            this.zzaB = 0;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i = super.read();
            if (i != -1) {
                this.zzaB++;
            }
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = super.read(bArr, i, i2);
            if (i3 != -1) {
                this.zzaB += i3;
            }
            return i3;
        }
    }

    public zzv(File file) {
        this(file, 5242880);
    }

    public zzv(File file, int i) {
        this.zzav = new LinkedHashMap(16, 0.75f, true);
        this.zzaw = 0L;
        this.zzax = file;
        this.zzay = i;
    }

    private void removeEntry(String str) {
        zza zzaVar = this.zzav.get(str);
        if (zzaVar != null) {
            this.zzaw -= zzaVar.zzaz;
            this.zzav.remove(str);
        }
    }

    private static int zza(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i == -1) {
            throw new EOFException();
        }
        return i;
    }

    static void zza(OutputStream outputStream, int i) throws IOException {
        outputStream.write((i >> 0) & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
    }

    static void zza(OutputStream outputStream, long j) throws IOException {
        outputStream.write((byte) (j >>> 0));
        outputStream.write((byte) (j >>> 8));
        outputStream.write((byte) (j >>> 16));
        outputStream.write((byte) (j >>> 24));
        outputStream.write((byte) (j >>> 32));
        outputStream.write((byte) (j >>> 40));
        outputStream.write((byte) (j >>> 48));
        outputStream.write((byte) (j >>> 56));
    }

    static void zza(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        zza(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    private void zza(String str, zza zzaVar) {
        if (this.zzav.containsKey(str)) {
            this.zzaw = (zzaVar.zzaz - this.zzav.get(str).zzaz) + this.zzaw;
        } else {
            this.zzaw += zzaVar.zzaz;
        }
        this.zzav.put(str, zzaVar);
    }

    static void zza(Map<String, String> map, OutputStream outputStream) throws IOException {
        if (map == null) {
            zza(outputStream, 0);
            return;
        }
        zza(outputStream, map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            zza(outputStream, entry.getKey());
            zza(outputStream, entry.getValue());
        }
    }

    private static byte[] zza(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 == -1) {
                break;
            }
            i2 += i3;
        }
        if (i2 != i) {
            throw new IOException(new StringBuilder(50).append("Expected ").append(i).append(" bytes, read ").append(i2).append(" bytes").toString());
        }
        return bArr;
    }

    static int zzb(InputStream inputStream) throws IOException {
        return (zza(inputStream) << 0) | 0 | (zza(inputStream) << 8) | (zza(inputStream) << 16) | (zza(inputStream) << 24);
    }

    static long zzc(InputStream inputStream) throws IOException {
        return 0 | ((((long) zza(inputStream)) & 255) << 0) | ((((long) zza(inputStream)) & 255) << 8) | ((((long) zza(inputStream)) & 255) << 16) | ((((long) zza(inputStream)) & 255) << 24) | ((((long) zza(inputStream)) & 255) << 32) | ((((long) zza(inputStream)) & 255) << 40) | ((((long) zza(inputStream)) & 255) << 48) | ((((long) zza(inputStream)) & 255) << 56);
    }

    private void zzc(int i) {
        int i2;
        if (this.zzaw + ((long) i) < this.zzay) {
            return;
        }
        if (zzs.DEBUG) {
            zzs.zza("Pruning old cache entries.", new Object[0]);
        }
        long j = this.zzaw;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator<Map.Entry<String, zza>> it = this.zzav.entrySet().iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = i3;
                break;
            }
            zza value = it.next().getValue();
            if (zzf(value.zzaA).delete()) {
                this.zzaw -= value.zzaz;
            } else {
                zzs.zzb("Could not delete cache entry for key=%s, filename=%s", value.zzaA, zze(value.zzaA));
            }
            it.remove();
            i2 = i3 + 1;
            if (this.zzaw + ((long) i) < this.zzay * 0.9f) {
                break;
            } else {
                i3 = i2;
            }
        }
        if (zzs.DEBUG) {
            zzs.zza("pruned %d files, %d bytes, %d ms", Integer.valueOf(i2), Long.valueOf(this.zzaw - j), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    static String zzd(InputStream inputStream) throws IOException {
        return new String(zza(inputStream, (int) zzc(inputStream)), "UTF-8");
    }

    private String zze(String str) {
        int length = str.length() / 2;
        String strValueOf = String.valueOf(String.valueOf(str.substring(0, length).hashCode()));
        String strValueOf2 = String.valueOf(String.valueOf(str.substring(length).hashCode()));
        return strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
    }

    static Map<String, String> zze(InputStream inputStream) throws IOException {
        int iZzb = zzb(inputStream);
        Map<String, String> mapEmptyMap = iZzb == 0 ? Collections.emptyMap() : new HashMap<>(iZzb);
        for (int i = 0; i < iZzb; i++) {
            mapEmptyMap.put(zzd(inputStream).intern(), zzd(inputStream).intern());
        }
        return mapEmptyMap;
    }

    @Override // com.google.android.gms.internal.zzb
    public void initialize() {
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        synchronized (this) {
            if (this.zzax.exists()) {
                File[] fileArrListFiles = this.zzax.listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        try {
                            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                            try {
                                try {
                                    zza zzaVarZzf = zza.zzf(bufferedInputStream);
                                    zzaVarZzf.zzaz = file.length();
                                    zza(zzaVarZzf.zzaA, zzaVarZzf);
                                    try {
                                        bufferedInputStream.close();
                                    } catch (IOException e) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedInputStream2 = bufferedInputStream;
                                    if (bufferedInputStream2 != null) {
                                        try {
                                            bufferedInputStream2.close();
                                        } catch (IOException e2) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (IOException e3) {
                                if (file != null) {
                                    file.delete();
                                }
                                if (bufferedInputStream != null) {
                                    try {
                                        bufferedInputStream.close();
                                    } catch (IOException e4) {
                                    }
                                }
                            }
                        } catch (IOException e5) {
                            bufferedInputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                }
            } else if (!this.zzax.mkdirs()) {
                zzs.zzc("Unable to create cache dir %s", this.zzax.getAbsolutePath());
            }
        }
    }

    public void remove(String str) {
        synchronized (this) {
            boolean zDelete = zzf(str).delete();
            removeEntry(str);
            if (!zDelete) {
                zzs.zzb("Could not delete cache entry for key=%s, filename=%s", str, zze(str));
            }
        }
    }

    @Override // com.google.android.gms.internal.zzb
    public zzb.zza zza(String str) {
        zzb zzbVar;
        zzb.zza zzaVarZzb;
        File fileZzf;
        synchronized (this) {
            zza zzaVar = this.zzav.get(str);
            if (zzaVar == null) {
                zzaVarZzb = null;
            } else {
                try {
                    fileZzf = zzf(str);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    zzbVar = new zzb(new FileInputStream(fileZzf));
                    try {
                        zza.zzf(zzbVar);
                        zzaVarZzb = zzaVar.zzb(zza(zzbVar, (int) (fileZzf.length() - ((long) zzbVar.zzaB))));
                        try {
                            zzbVar.close();
                        } catch (IOException e) {
                            zzaVarZzb = null;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        zzs.zzb("%s: %s", fileZzf.getAbsolutePath(), e.toString());
                        remove(str);
                        if (zzbVar != null) {
                            try {
                                zzbVar.close();
                                zzaVarZzb = null;
                            } catch (IOException e3) {
                                zzaVarZzb = null;
                            }
                        } else {
                            zzaVarZzb = null;
                        }
                        return zzaVarZzb;
                    }
                } catch (IOException e4) {
                    e = e4;
                    zzbVar = null;
                } catch (Throwable th2) {
                    th = th2;
                    zzbVar = null;
                    if (zzbVar != null) {
                        try {
                            zzbVar.close();
                        } catch (IOException e5) {
                            zzaVarZzb = null;
                        }
                    }
                    throw th;
                }
            }
        }
        return zzaVarZzb;
    }

    @Override // com.google.android.gms.internal.zzb
    public void zza(String str, zzb.zza zzaVar) {
        FileOutputStream fileOutputStream;
        zza zzaVar2;
        synchronized (this) {
            zzc(zzaVar.data.length);
            File fileZzf = zzf(str);
            try {
                fileOutputStream = new FileOutputStream(fileZzf);
                zzaVar2 = new zza(str, zzaVar);
            } catch (IOException e) {
                if (!fileZzf.delete()) {
                    zzs.zzb("Could not clean up file %s", fileZzf.getAbsolutePath());
                }
            }
            if (!zzaVar2.zza(fileOutputStream)) {
                fileOutputStream.close();
                zzs.zzb("Failed to write header for %s", fileZzf.getAbsolutePath());
                throw new IOException();
            }
            fileOutputStream.write(zzaVar.data);
            fileOutputStream.close();
            zza(str, zzaVar2);
        }
    }

    public File zzf(String str) {
        return new File(this.zzax, zze(str));
    }
}
