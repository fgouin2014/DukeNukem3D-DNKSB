package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public final class zzj {
    private static long zzaGR;
    private static IntentFilter zzaGQ = new IntentFilter("android.intent.action.BATTERY_CHANGED");
    private static float zzaGS = Float.NaN;

    @TargetApi(20)
    public static int zzaM(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return -1;
        }
        Intent intentRegisterReceiver = context.getApplicationContext().registerReceiver(null, zzaGQ);
        boolean z = ((intentRegisterReceiver == null ? 0 : intentRegisterReceiver.getIntExtra("plugged", 0)) & 7) != 0;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return -1;
        }
        return ((zzb(powerManager) ? 1 : 0) << 1) | (z ? 1 : 0);
    }

    public static float zzaN(Context context) {
        float f;
        synchronized (zzj.class) {
            try {
                if (SystemClock.elapsedRealtime() - zzaGR >= 60000 || Float.isNaN(zzaGS)) {
                    if (context.getApplicationContext().registerReceiver(null, zzaGQ) != null) {
                        zzaGS = r0.getIntExtra("level", -1) / r0.getIntExtra("scale", -1);
                    }
                    zzaGR = SystemClock.elapsedRealtime();
                    f = zzaGS;
                } else {
                    f = zzaGS;
                }
            } finally {
            }
        }
        return f;
    }

    @TargetApi(20)
    public static boolean zzb(PowerManager powerManager) {
        return zzs.zzyG() ? powerManager.isInteractive() : powerManager.isScreenOn();
    }
}
