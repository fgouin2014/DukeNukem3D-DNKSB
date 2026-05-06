package com.google.android.gms.common.stats;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.util.zzj;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class zzg {
    private static String TAG = "WakeLockTracker";
    private static zzg zzaGH = new zzg();
    private static Boolean zzaGI;

    private static boolean zzaG(Context context) {
        if (zzaGI == null) {
            zzaGI = Boolean.valueOf(zzaH(context));
        }
        return zzaGI.booleanValue();
    }

    private static boolean zzaH(Context context) {
        return false;
    }

    public static zzg zzyr() {
        return zzaGH;
    }

    public void zza(Context context, String str, int i, String str2, String str3, String str4, int i2, List<String> list) {
        zza(context, str, i, str2, str3, str4, i2, list, 0L);
    }

    public void zza(Context context, String str, int i, String str2, String str3, String str4, int i2, List<String> list, long j) {
        if (zzaG(context)) {
            if (TextUtils.isEmpty(str)) {
                String str5 = TAG;
                String strValueOf = String.valueOf(str);
                Log.e(str5, strValueOf.length() != 0 ? "missing wakeLock key. ".concat(strValueOf) : new String("missing wakeLock key. "));
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (7 == i || 8 == i || 10 == i || 11 == i) {
                try {
                    context.startService(new Intent().setComponent(zzc.zzaGj).putExtra("com.google.android.gms.common.stats.EXTRA_LOG_EVENT", new WakeLockEvent(jCurrentTimeMillis, i, str2, i2, zze.zzz(list), str, SystemClock.elapsedRealtime(), zzj.zzaM(context), str3, zze.zzdB(context.getPackageName()), zzj.zzaN(context), j, str4)));
                } catch (Exception e) {
                    Log.wtf(TAG, e);
                }
            }
        }
    }
}
