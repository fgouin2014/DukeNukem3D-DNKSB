package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.internal.zzaps;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public class zzb {
    private static SharedPreferences zzaWS = null;

    public static SharedPreferences zzm(final Context context) {
        SharedPreferences sharedPreferences;
        synchronized (SharedPreferences.class) {
            try {
                if (zzaWS == null) {
                    zzaWS = (SharedPreferences) zzaps.zzb(new Callable<SharedPreferences>() { // from class: com.google.android.gms.flags.impl.zzb.1
                        @Override // java.util.concurrent.Callable
                        /* JADX INFO: renamed from: zzCU, reason: merged with bridge method [inline-methods] */
                        public SharedPreferences call() {
                            return context.getSharedPreferences("google_sdk_flags", 1);
                        }
                    });
                }
                sharedPreferences = zzaWS;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sharedPreferences;
    }
}
