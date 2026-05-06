package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class zzw {
    @TargetApi(21)
    public static File getNoBackupFilesDir(Context context) {
        return zzs.zzyI() ? context.getNoBackupFilesDir() : zze(new File(context.getApplicationInfo().dataDir, "no_backup"));
    }

    private static File zze(File file) {
        synchronized (zzw.class) {
            try {
                if (!file.exists() && !file.mkdirs() && !file.exists()) {
                    String strValueOf = String.valueOf(file.getPath());
                    Log.w("SupportV4Utils", strValueOf.length() != 0 ? "Unable to create no-backup dir ".concat(strValueOf) : new String("Unable to create no-backup dir "));
                    file = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }
}
