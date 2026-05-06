package com.google.android.gms.internal;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class zzs {
    public static String TAG = "Volley";
    public static boolean DEBUG = Log.isLoggable(TAG, 2);

    static class zza {
        public static final boolean zzai = zzs.DEBUG;
        private final List<C0081zza> zzaj = new ArrayList();
        private boolean zzak = false;

        /* JADX INFO: renamed from: com.google.android.gms.internal.zzs$zza$zza, reason: collision with other inner class name */
        private static class C0081zza {
            public final String name;
            public final long time;
            public final long zzal;

            public C0081zza(String str, long j, long j2) {
                this.name = str;
                this.zzal = j;
                this.time = j2;
            }
        }

        zza() {
        }

        private long getTotalDuration() {
            if (this.zzaj.size() == 0) {
                return 0L;
            }
            return this.zzaj.get(this.zzaj.size() - 1).time - this.zzaj.get(0).time;
        }

        protected void finalize() throws Throwable {
            if (this.zzak) {
                return;
            }
            zzd("Request on the loose");
            zzs.zzc("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }

        public void zza(String str, long j) {
            synchronized (this) {
                if (this.zzak) {
                    throw new IllegalStateException("Marker added to finished log");
                }
                this.zzaj.add(new C0081zza(str, j, SystemClock.elapsedRealtime()));
            }
        }

        public void zzd(String str) {
            synchronized (this) {
                this.zzak = true;
                long totalDuration = getTotalDuration();
                if (totalDuration > 0) {
                    long j = this.zzaj.get(0).time;
                    zzs.zzb("(%-4d ms) %s", Long.valueOf(totalDuration), str);
                    long j2 = j;
                    for (C0081zza c0081zza : this.zzaj) {
                        long j3 = c0081zza.time;
                        zzs.zzb("(+%-4d) [%2d] %s", Long.valueOf(j3 - j2), Long.valueOf(c0081zza.zzal), c0081zza.name);
                        j2 = j3;
                    }
                }
            }
        }
    }

    public static void zza(String str, Object... objArr) {
        if (DEBUG) {
            Log.v(TAG, zzd(str, objArr));
        }
    }

    public static void zza(Throwable th, String str, Object... objArr) {
        Log.e(TAG, zzd(str, objArr), th);
    }

    public static void zzb(String str, Object... objArr) {
        Log.d(TAG, zzd(str, objArr));
    }

    public static void zzc(String str, Object... objArr) {
        Log.e(TAG, zzd(str, objArr));
    }

    private static String zzd(String str, Object... objArr) {
        String string;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i = 2;
        while (true) {
            if (i >= stackTrace.length) {
                string = "<unknown>";
                break;
            }
            if (!stackTrace[i].getClass().equals(zzs.class)) {
                String className = stackTrace[i].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf(36) + 1);
                String strValueOf = String.valueOf(stackTrace[i].getMethodName());
                string = new StringBuilder(String.valueOf(strSubstring2).length() + 1 + String.valueOf(strValueOf).length()).append(strSubstring2).append(".").append(strValueOf).toString();
                break;
            }
            i++;
        }
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), string, str);
    }
}
