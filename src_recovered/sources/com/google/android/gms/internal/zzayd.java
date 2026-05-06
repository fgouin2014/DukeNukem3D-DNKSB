package com.google.android.gms.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class zzayd {
    private final Context mContext;
    private final String zzaGw;
    private final String zzaGy;
    private final PowerManager.WakeLock zzbCu;
    private final int zzbCv;
    private final String zzbCw;
    private boolean zzbCx;
    private int zzbCy;
    private int zzbCz;
    private WorkSource zzbiJ;
    private static String TAG = "WakeLock";
    private static String zzbCt = "*gcore*:";
    private static boolean DEBUG = false;

    public zzayd(Context context, int i, String str) {
        this(context, i, str, null, context == null ? null : context.getPackageName());
    }

    @SuppressLint({"UnwrappedWakeLock"})
    public zzayd(Context context, int i, String str, String str2, String str3) {
        this(context, i, str, str2, str3, null);
    }

    @SuppressLint({"UnwrappedWakeLock"})
    public zzayd(Context context, int i, String str, String str2, String str3, String str4) {
        this.zzbCx = true;
        com.google.android.gms.common.internal.zzac.zzh(str, "Wake lock name can NOT be empty");
        this.zzbCv = i;
        this.zzbCw = str2;
        this.zzaGy = str4;
        this.mContext = context.getApplicationContext();
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.zzaGw = str;
        } else {
            String strValueOf = String.valueOf(zzbCt);
            String strValueOf2 = String.valueOf(str);
            this.zzaGw = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        }
        this.zzbCu = ((PowerManager) context.getSystemService("power")).newWakeLock(i, str);
        if (com.google.android.gms.common.util.zzy.zzaO(this.mContext)) {
            this.zzbiJ = com.google.android.gms.common.util.zzy.zzy(context, com.google.android.gms.common.util.zzv.zzdD(str3) ? context.getPackageName() : str3);
            zzc(this.zzbiJ);
        }
    }

    private void zzd(WorkSource workSource) {
        try {
            this.zzbCu.setWorkSource(workSource);
        } catch (IllegalArgumentException e) {
            Log.wtf(TAG, e.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000d, B:13:0x0020, B:14:0x0043, B:9:0x0017, B:11:0x001b), top: B:19:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0017 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000d, B:13:0x0020, B:14:0x0043, B:9:0x0017, B:11:0x001b), top: B:19:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void zzgP(java.lang.String r10) {
        /*
            r9 = this;
            boolean r0 = r9.zzgQ(r10)
            java.lang.String r5 = r9.zzo(r10, r0)
            monitor-enter(r9)
            boolean r1 = r9.zzbCx     // Catch: java.lang.Throwable -> L45
            if (r1 == 0) goto L17
            int r1 = r9.zzbCy     // Catch: java.lang.Throwable -> L45
            int r1 = r1 + (-1)
            r9.zzbCy = r1     // Catch: java.lang.Throwable -> L45
            if (r1 == 0) goto L20
            if (r0 != 0) goto L20
        L17:
            boolean r0 = r9.zzbCx     // Catch: java.lang.Throwable -> L45
            if (r0 != 0) goto L43
            int r0 = r9.zzbCz     // Catch: java.lang.Throwable -> L45
            r1 = 1
            if (r0 != r1) goto L43
        L20:
            com.google.android.gms.common.stats.zzg r0 = com.google.android.gms.common.stats.zzg.zzyr()     // Catch: java.lang.Throwable -> L45
            android.content.Context r1 = r9.mContext     // Catch: java.lang.Throwable -> L45
            android.os.PowerManager$WakeLock r2 = r9.zzbCu     // Catch: java.lang.Throwable -> L45
            java.lang.String r2 = com.google.android.gms.common.stats.zze.zza(r2, r5)     // Catch: java.lang.Throwable -> L45
            r3 = 8
            java.lang.String r4 = r9.zzaGw     // Catch: java.lang.Throwable -> L45
            java.lang.String r6 = r9.zzaGy     // Catch: java.lang.Throwable -> L45
            int r7 = r9.zzbCv     // Catch: java.lang.Throwable -> L45
            android.os.WorkSource r8 = r9.zzbiJ     // Catch: java.lang.Throwable -> L45
            java.util.List r8 = com.google.android.gms.common.util.zzy.zzb(r8)     // Catch: java.lang.Throwable -> L45
            r0.zza(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L45
            int r0 = r9.zzbCz     // Catch: java.lang.Throwable -> L45
            int r0 = r0 + (-1)
            r9.zzbCz = r0     // Catch: java.lang.Throwable -> L45
        L43:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L45
            return
        L45:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L45
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzayd.zzgP(java.lang.String):void");
    }

    private boolean zzgQ(String str) {
        return (TextUtils.isEmpty(str) || str.equals(this.zzbCw)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f A[Catch: all -> 0x0044, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000d, B:13:0x001f, B:14:0x0042, B:9:0x0017, B:11:0x001b), top: B:19:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0017 A[Catch: all -> 0x0044, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000d, B:13:0x001f, B:14:0x0042, B:9:0x0017, B:11:0x001b), top: B:19:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void zzm(java.lang.String r13, long r14) {
        /*
            r12 = this;
            boolean r0 = r12.zzgQ(r13)
            java.lang.String r6 = r12.zzo(r13, r0)
            monitor-enter(r12)
            boolean r1 = r12.zzbCx     // Catch: java.lang.Throwable -> L44
            if (r1 == 0) goto L17
            int r1 = r12.zzbCy     // Catch: java.lang.Throwable -> L44
            int r2 = r1 + 1
            r12.zzbCy = r2     // Catch: java.lang.Throwable -> L44
            if (r1 == 0) goto L1f
            if (r0 != 0) goto L1f
        L17:
            boolean r0 = r12.zzbCx     // Catch: java.lang.Throwable -> L44
            if (r0 != 0) goto L42
            int r0 = r12.zzbCz     // Catch: java.lang.Throwable -> L44
            if (r0 != 0) goto L42
        L1f:
            com.google.android.gms.common.stats.zzg r1 = com.google.android.gms.common.stats.zzg.zzyr()     // Catch: java.lang.Throwable -> L44
            android.content.Context r2 = r12.mContext     // Catch: java.lang.Throwable -> L44
            android.os.PowerManager$WakeLock r0 = r12.zzbCu     // Catch: java.lang.Throwable -> L44
            java.lang.String r3 = com.google.android.gms.common.stats.zze.zza(r0, r6)     // Catch: java.lang.Throwable -> L44
            r4 = 7
            java.lang.String r5 = r12.zzaGw     // Catch: java.lang.Throwable -> L44
            java.lang.String r7 = r12.zzaGy     // Catch: java.lang.Throwable -> L44
            int r8 = r12.zzbCv     // Catch: java.lang.Throwable -> L44
            android.os.WorkSource r0 = r12.zzbiJ     // Catch: java.lang.Throwable -> L44
            java.util.List r9 = com.google.android.gms.common.util.zzy.zzb(r0)     // Catch: java.lang.Throwable -> L44
            r10 = r14
            r1.zza(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L44
            int r0 = r12.zzbCz     // Catch: java.lang.Throwable -> L44
            int r0 = r0 + 1
            r12.zzbCz = r0     // Catch: java.lang.Throwable -> L44
        L42:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L44
            return
        L44:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L44
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzayd.zzm(java.lang.String, long):void");
    }

    private String zzo(String str, boolean z) {
        return (this.zzbCx && z) ? str : this.zzbCw;
    }

    public void acquire(long j) {
        if (!com.google.android.gms.common.util.zzs.zzyA() && this.zzbCx) {
            String str = TAG;
            String strValueOf = String.valueOf(this.zzaGw);
            Log.wtf(str, strValueOf.length() != 0 ? "Do not acquire with timeout on reference counted WakeLocks before ICS. wakelock: ".concat(strValueOf) : new String("Do not acquire with timeout on reference counted WakeLocks before ICS. wakelock: "));
        }
        zzm(null, j);
        this.zzbCu.acquire(j);
    }

    public boolean isHeld() {
        return this.zzbCu.isHeld();
    }

    public void release() {
        zzgP(null);
        this.zzbCu.release();
    }

    public void setReferenceCounted(boolean z) {
        this.zzbCu.setReferenceCounted(z);
        this.zzbCx = z;
    }

    public void zzc(WorkSource workSource) {
        if (workSource == null || !com.google.android.gms.common.util.zzy.zzaO(this.mContext)) {
            return;
        }
        if (this.zzbiJ != null) {
            this.zzbiJ.add(workSource);
        } else {
            this.zzbiJ = workSource;
        }
        zzd(this.zzbiJ);
    }
}
