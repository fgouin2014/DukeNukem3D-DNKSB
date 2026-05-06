package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new zzf();
    private final long mTimeout;
    final int mVersionCode;
    private final List<String> zzaGA;
    private final String zzaGB;
    private final long zzaGC;
    private int zzaGD;
    private final String zzaGE;
    private final float zzaGF;
    private long zzaGG;
    private final long zzaGu;
    private int zzaGv;
    private final String zzaGw;
    private final String zzaGx;
    private final String zzaGy;
    private final int zzaGz;

    WakeLockEvent(int i, long j, int i2, String str, int i3, List<String> list, String str2, long j2, int i4, String str3, String str4, float f, long j3, String str5) {
        this.mVersionCode = i;
        this.zzaGu = j;
        this.zzaGv = i2;
        this.zzaGw = str;
        this.zzaGx = str3;
        this.zzaGy = str5;
        this.zzaGz = i3;
        this.zzaGG = -1L;
        this.zzaGA = list;
        this.zzaGB = str2;
        this.zzaGC = j2;
        this.zzaGD = i4;
        this.zzaGE = str4;
        this.zzaGF = f;
        this.mTimeout = j3;
    }

    public WakeLockEvent(long j, int i, String str, int i2, List<String> list, String str2, long j2, int i3, String str3, String str4, float f, long j3, String str5) {
        this(2, j, i, str, i2, list, str2, j2, i3, str3, str4, f, j3, str5);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public int getEventType() {
        return this.zzaGv;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public long getTimeMillis() {
        return this.zzaGu;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzf.zza(this, parcel, i);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public long zzye() {
        return this.zzaGG;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public String zzyf() {
        String strValueOf = String.valueOf("\t");
        String strValueOf2 = String.valueOf(zzyg());
        String strValueOf3 = String.valueOf("\t");
        int iZzyj = zzyj();
        String strValueOf4 = String.valueOf("\t");
        String strJoin = zzyk() == null ? "" : TextUtils.join(",", zzyk());
        String strValueOf5 = String.valueOf("\t");
        int iZzyn = zzyn();
        String strValueOf6 = String.valueOf("\t");
        String strZzyh = zzyh() == null ? "" : zzyh();
        String strValueOf7 = String.valueOf("\t");
        String strZzyo = zzyo() == null ? "" : zzyo();
        String strValueOf8 = String.valueOf("\t");
        float fZzyp = zzyp();
        String strValueOf9 = String.valueOf("\t");
        String strZzyi = zzyi() == null ? "" : zzyi();
        return new StringBuilder(String.valueOf(strValueOf).length() + 37 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length() + String.valueOf(strJoin).length() + String.valueOf(strValueOf5).length() + String.valueOf(strValueOf6).length() + String.valueOf(strZzyh).length() + String.valueOf(strValueOf7).length() + String.valueOf(strZzyo).length() + String.valueOf(strValueOf8).length() + String.valueOf(strValueOf9).length() + String.valueOf(strZzyi).length()).append(strValueOf).append(strValueOf2).append(strValueOf3).append(iZzyj).append(strValueOf4).append(strJoin).append(strValueOf5).append(iZzyn).append(strValueOf6).append(strZzyh).append(strValueOf7).append(strZzyo).append(strValueOf8).append(fZzyp).append(strValueOf9).append(strZzyi).toString();
    }

    public String zzyg() {
        return this.zzaGw;
    }

    public String zzyh() {
        return this.zzaGx;
    }

    public String zzyi() {
        return this.zzaGy;
    }

    public int zzyj() {
        return this.zzaGz;
    }

    public List<String> zzyk() {
        return this.zzaGA;
    }

    public String zzyl() {
        return this.zzaGB;
    }

    public long zzym() {
        return this.zzaGC;
    }

    public int zzyn() {
        return this.zzaGD;
    }

    public String zzyo() {
        return this.zzaGE;
    }

    public float zzyp() {
        return this.zzaGF;
    }

    public long zzyq() {
        return this.mTimeout;
    }
}
