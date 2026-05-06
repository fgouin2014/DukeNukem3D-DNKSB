package com.google.android.gms.dynamic;

import android.content.Context;
import android.os.IBinder;
import com.google.android.gms.common.internal.zzac;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzg<T> {
    private final String zzaQo;
    private T zzaQp;

    public static class zza extends Exception {
        public zza(String str) {
            super(str);
        }

        public zza(String str, Throwable th) {
            super(str, th);
        }
    }

    protected zzg(String str) {
        this.zzaQo = str;
    }

    protected final T zzaT(Context context) throws zza {
        if (this.zzaQp == null) {
            zzac.zzw(context);
            Context remoteContext = com.google.android.gms.common.zze.getRemoteContext(context);
            if (remoteContext == null) {
                throw new zza("Could not get remote context.");
            }
            try {
                this.zzaQp = zzc((IBinder) remoteContext.getClassLoader().loadClass(this.zzaQo).newInstance());
            } catch (ClassNotFoundException e) {
                throw new zza("Could not load creator class.", e);
            } catch (IllegalAccessException e2) {
                throw new zza("Could not access creator.", e2);
            } catch (InstantiationException e3) {
                throw new zza("Could not instantiate creator.", e3);
            }
        }
        return this.zzaQp;
    }

    protected abstract T zzc(IBinder iBinder);
}
