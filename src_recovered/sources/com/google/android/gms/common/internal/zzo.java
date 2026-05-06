package com.google.android.gms.common.internal;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzo extends zzn implements Handler.Callback {
    private final Handler mHandler;
    private final HashMap<zza, zzb> zzaEF = new HashMap<>();
    private final com.google.android.gms.common.stats.zza zzaEG = com.google.android.gms.common.stats.zza.zzyc();
    private final long zzaEH = 5000;
    private final Context zzvZ;

    private static final class zza {
        private final String zzaEI;
        private final ComponentName zzaEJ;
        private final String zzaca;

        public zza(ComponentName componentName) {
            this.zzaca = null;
            this.zzaEI = null;
            this.zzaEJ = (ComponentName) zzac.zzw(componentName);
        }

        public zza(String str, String str2) {
            this.zzaca = zzac.zzdv(str);
            this.zzaEI = zzac.zzdv(str2);
            this.zzaEJ = null;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (!(obj instanceof zza)) {
                    return false;
                }
                zza zzaVar = (zza) obj;
                if (!zzaa.equal(this.zzaca, zzaVar.zzaca) || !zzaa.equal(this.zzaEJ, zzaVar.zzaEJ)) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            return zzaa.hashCode(this.zzaca, this.zzaEJ);
        }

        public String toString() {
            return this.zzaca == null ? this.zzaEJ.flattenToString() : this.zzaca;
        }

        public Intent zzxs() {
            return this.zzaca != null ? new Intent(this.zzaca).setPackage(this.zzaEI) : new Intent().setComponent(this.zzaEJ);
        }
    }

    private final class zzb {
        private ComponentName zzaEJ;
        private boolean zzaEM;
        private final zza zzaEN;
        private IBinder zzaEa;
        private final zza zzaEK = new zza();
        private final Set<ServiceConnection> zzaEL = new HashSet();
        private int mState = 2;

        public class zza implements ServiceConnection {
            public zza() {
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                synchronized (zzo.this.zzaEF) {
                    zzb.this.zzaEa = iBinder;
                    zzb.this.zzaEJ = componentName;
                    Iterator it = zzb.this.zzaEL.iterator();
                    while (it.hasNext()) {
                        ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                    }
                    zzb.this.mState = 1;
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                synchronized (zzo.this.zzaEF) {
                    zzb.this.zzaEa = null;
                    zzb.this.zzaEJ = componentName;
                    Iterator it = zzb.this.zzaEL.iterator();
                    while (it.hasNext()) {
                        ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                    }
                    zzb.this.mState = 2;
                }
            }
        }

        public zzb(zza zzaVar) {
            this.zzaEN = zzaVar;
        }

        public IBinder getBinder() {
            return this.zzaEa;
        }

        public ComponentName getComponentName() {
            return this.zzaEJ;
        }

        public int getState() {
            return this.mState;
        }

        public boolean isBound() {
            return this.zzaEM;
        }

        public void zza(ServiceConnection serviceConnection, String str) {
            zzo.this.zzaEG.zza(zzo.this.zzvZ, serviceConnection, str, this.zzaEN.zzxs());
            this.zzaEL.add(serviceConnection);
        }

        public boolean zza(ServiceConnection serviceConnection) {
            return this.zzaEL.contains(serviceConnection);
        }

        public void zzb(ServiceConnection serviceConnection, String str) {
            zzo.this.zzaEG.zzb(zzo.this.zzvZ, serviceConnection);
            this.zzaEL.remove(serviceConnection);
        }

        @TargetApi(14)
        public void zzdr(String str) {
            this.mState = 3;
            this.zzaEM = zzo.this.zzaEG.zza(zzo.this.zzvZ, str, this.zzaEN.zzxs(), this.zzaEK, 129);
            if (this.zzaEM) {
                return;
            }
            this.mState = 2;
            try {
                zzo.this.zzaEG.zza(zzo.this.zzvZ, this.zzaEK);
            } catch (IllegalArgumentException e) {
            }
        }

        public void zzds(String str) {
            zzo.this.zzaEG.zza(zzo.this.zzvZ, this.zzaEK);
            this.zzaEM = false;
            this.mState = 2;
        }

        public boolean zzxt() {
            return this.zzaEL.isEmpty();
        }
    }

    zzo(Context context) {
        this.zzvZ = context.getApplicationContext();
        this.mHandler = new Handler(context.getMainLooper(), this);
    }

    private boolean zza(zza zzaVar, ServiceConnection serviceConnection, String str) {
        boolean zIsBound;
        zzac.zzb(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zzaEF) {
            zzb zzbVar = this.zzaEF.get(zzaVar);
            if (zzbVar != null) {
                this.mHandler.removeMessages(0, zzaVar);
                if (!zzbVar.zza(serviceConnection)) {
                    zzbVar.zza(serviceConnection, str);
                    switch (zzbVar.getState()) {
                        case 1:
                            serviceConnection.onServiceConnected(zzbVar.getComponentName(), zzbVar.getBinder());
                            break;
                        case 2:
                            zzbVar.zzdr(str);
                            break;
                    }
                } else {
                    String strValueOf = String.valueOf(zzaVar);
                    throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 81).append("Trying to bind a GmsServiceConnection that was already connected before.  config=").append(strValueOf).toString());
                }
            } else {
                zzbVar = new zzb(zzaVar);
                zzbVar.zza(serviceConnection, str);
                zzbVar.zzdr(str);
                this.zzaEF.put(zzaVar, zzbVar);
            }
            zIsBound = zzbVar.isBound();
        }
        return zIsBound;
    }

    private void zzb(zza zzaVar, ServiceConnection serviceConnection, String str) {
        zzac.zzb(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zzaEF) {
            zzb zzbVar = this.zzaEF.get(zzaVar);
            if (zzbVar == null) {
                String strValueOf = String.valueOf(zzaVar);
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 50).append("Nonexistent connection status for service config: ").append(strValueOf).toString());
            }
            if (!zzbVar.zza(serviceConnection)) {
                String strValueOf2 = String.valueOf(zzaVar);
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf2).length() + 76).append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=").append(strValueOf2).toString());
            }
            zzbVar.zzb(serviceConnection, str);
            if (zzbVar.zzxt()) {
                this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(0, zzaVar), this.zzaEH);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 0:
                zza zzaVar = (zza) message.obj;
                synchronized (this.zzaEF) {
                    zzb zzbVar = this.zzaEF.get(zzaVar);
                    if (zzbVar != null && zzbVar.zzxt()) {
                        if (zzbVar.isBound()) {
                            zzbVar.zzds("GmsClientSupervisor");
                        }
                        this.zzaEF.remove(zzaVar);
                    }
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.common.internal.zzn
    public boolean zza(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        return zza(new zza(componentName), serviceConnection, str);
    }

    @Override // com.google.android.gms.common.internal.zzn
    public boolean zza(String str, String str2, ServiceConnection serviceConnection, String str3) {
        return zza(new zza(str, str2), serviceConnection, str3);
    }

    @Override // com.google.android.gms.common.internal.zzn
    public void zzb(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        zzb(new zza(componentName), serviceConnection, str);
    }

    @Override // com.google.android.gms.common.internal.zzn
    public void zzb(String str, String str2, ServiceConnection serviceConnection, String str3) {
        zzb(new zza(str, str2), serviceConnection, str3);
    }
}
