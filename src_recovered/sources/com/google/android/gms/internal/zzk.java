package com.google.android.gms.internal;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.zzb;
import com.google.android.gms.internal.zzm;
import com.google.android.gms.internal.zzs;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzk<T> implements Comparable<zzk<T>> {
    private final zzs.zza zzB;
    private final int zzC;
    private final String zzD;
    private final int zzE;
    private final zzm.zza zzF;
    private Integer zzG;
    private zzl zzH;
    private boolean zzI;
    private boolean zzJ;
    private boolean zzK;
    private long zzL;
    private zzo zzM;
    private zzb.zza zzN;

    public enum zza {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    public zzk(int i, String str, zzm.zza zzaVar) {
        this.zzB = zzs.zza.zzai ? new zzs.zza() : null;
        this.zzI = true;
        this.zzJ = false;
        this.zzK = false;
        this.zzL = 0L;
        this.zzN = null;
        this.zzC = i;
        this.zzD = str;
        this.zzF = zzaVar;
        zza((zzo) new zzd());
        this.zzE = zzb(str);
    }

    private static int zzb(String str) {
        Uri uri;
        String host;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || (host = uri.getHost()) == null) {
            return 0;
        }
        return host.hashCode();
    }

    public Map<String, String> getHeaders() throws com.google.android.gms.internal.zza {
        return Collections.emptyMap();
    }

    public int getMethod() {
        return this.zzC;
    }

    public String getUrl() {
        return this.zzD;
    }

    public String toString() {
        String strValueOf = String.valueOf(Integer.toHexString(zzf()));
        String strConcat = strValueOf.length() != 0 ? "0x".concat(strValueOf) : new String("0x");
        String strValueOf2 = String.valueOf(getUrl());
        String strValueOf3 = String.valueOf(zzo());
        String strValueOf4 = String.valueOf(this.zzG);
        return new StringBuilder(String.valueOf("[ ] ").length() + 3 + String.valueOf(strValueOf2).length() + String.valueOf(strConcat).length() + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length()).append("[ ] ").append(strValueOf2).append(" ").append(strConcat).append(" ").append(strValueOf3).append(" ").append(strValueOf4).toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzk<?> zza(int i) {
        this.zzG = Integer.valueOf(i);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zzk<?> zza(zzb.zza zzaVar) {
        this.zzN = zzaVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zzk<?> zza(zzl zzlVar) {
        this.zzH = zzlVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zzk<?> zza(zzo zzoVar) {
        this.zzM = zzoVar;
        return this;
    }

    protected abstract zzm<T> zza(zzi zziVar);

    protected abstract void zza(T t);

    protected zzr zzb(zzr zzrVar) {
        return zzrVar;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public int compareTo(zzk<T> zzkVar) {
        zza zzaVarZzo = zzo();
        zza zzaVarZzo2 = zzkVar.zzo();
        return zzaVarZzo == zzaVarZzo2 ? this.zzG.intValue() - zzkVar.zzG.intValue() : zzaVarZzo2.ordinal() - zzaVarZzo.ordinal();
    }

    public void zzc(zzr zzrVar) {
        if (this.zzF != null) {
            this.zzF.zze(zzrVar);
        }
    }

    public void zzc(String str) {
        if (zzs.zza.zzai) {
            this.zzB.zza(str, Thread.currentThread().getId());
        } else if (this.zzL == 0) {
            this.zzL = SystemClock.elapsedRealtime();
        }
    }

    void zzd(final String str) {
        if (this.zzH != null) {
            this.zzH.zzf(this);
        }
        if (!zzs.zza.zzai) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.zzL;
            if (jElapsedRealtime >= 3000) {
                zzs.zzb("%d ms: %s", Long.valueOf(jElapsedRealtime), toString());
                return;
            }
            return;
        }
        final long id = Thread.currentThread().getId();
        if (Looper.myLooper() != Looper.getMainLooper()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.google.android.gms.internal.zzk.1
                @Override // java.lang.Runnable
                public void run() {
                    zzk.this.zzB.zza(str, id);
                    zzk.this.zzB.zzd(toString());
                }
            });
        } else {
            this.zzB.zza(str, id);
            this.zzB.zzd(toString());
        }
    }

    public int zzf() {
        return this.zzE;
    }

    public String zzg() {
        return getUrl();
    }

    public zzb.zza zzh() {
        return this.zzN;
    }

    @Deprecated
    public String zzi() {
        return zzl();
    }

    @Deprecated
    public byte[] zzj() throws com.google.android.gms.internal.zza {
        return null;
    }

    protected String zzk() {
        return "UTF-8";
    }

    public String zzl() {
        String strValueOf = String.valueOf(zzk());
        return strValueOf.length() != 0 ? "application/x-www-form-urlencoded; charset=".concat(strValueOf) : new String("application/x-www-form-urlencoded; charset=");
    }

    public byte[] zzm() throws com.google.android.gms.internal.zza {
        return null;
    }

    public final boolean zzn() {
        return this.zzI;
    }

    public zza zzo() {
        return zza.NORMAL;
    }

    public final int zzp() {
        return this.zzM.zzc();
    }

    public zzo zzq() {
        return this.zzM;
    }

    public void zzr() {
        this.zzK = true;
    }

    public boolean zzs() {
        return this.zzK;
    }
}
