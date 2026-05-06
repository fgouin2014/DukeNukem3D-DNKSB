package com.google.android.gms.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaar extends BroadcastReceiver {
    protected Context mContext;
    private final zza zzaBm;

    public static abstract class zza {
        public abstract void zzvb();
    }

    public zzaar(zza zzaVar) {
        this.zzaBm = zzaVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.zzaBm.zzvb();
            unregister();
        }
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public void unregister() {
        synchronized (this) {
            if (this.mContext != null) {
                this.mContext.unregisterReceiver(this);
            }
            this.mContext = null;
        }
    }
}
