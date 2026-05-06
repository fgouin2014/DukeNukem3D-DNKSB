package com.google.android.gms.common.util;

import android.os.Process;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class zzt {
    private static String zzaGZ = null;
    private static final int zzaHa = Process.myPid();

    static String zzdk(int i) throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        String strTrim = null;
        if (i > 0) {
            try {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    bufferedReader = new BufferedReader(new FileReader(new StringBuilder(25).append("/proc/").append(i).append("/cmdline").toString()));
                    try {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        strTrim = bufferedReader.readLine().trim();
                        zzo.zzb(bufferedReader);
                    } catch (IOException e) {
                        zzo.zzb(bufferedReader);
                    } catch (Throwable th2) {
                        th = th2;
                        zzo.zzb(bufferedReader);
                        throw th;
                    }
                } finally {
                }
            } catch (IOException e2) {
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        }
        return strTrim;
    }

    public static String zzyK() {
        if (zzaGZ == null) {
            zzaGZ = zzdk(zzaHa);
        }
        return zzaGZ;
    }
}
