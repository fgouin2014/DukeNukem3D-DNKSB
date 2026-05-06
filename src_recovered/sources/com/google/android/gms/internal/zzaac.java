package com.google.android.gms.internal;

import android.content.Context;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.util.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.internal.zzg;
import com.google.android.gms.internal.zzzv;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes2.dex */
public class zzaac implements zzaau {
    private final zzaap zzaxK;
    private ConnectionResult zzazA;
    private final Lock zzazn;
    private final com.google.android.gms.common.internal.zzg zzazs;
    private final Map<Api.zzc<?>, com.google.android.gms.common.api.zzc<?>> zzazt = new HashMap();
    private final Map<Api<?>, Integer> zzazu;
    private final zzaal zzazv;
    private final com.google.android.gms.common.zzc zzazw;
    private final Condition zzazx;
    private boolean zzazy;
    private Map<zzzs<?>, ConnectionResult> zzazz;
    private final Looper zzrx;

    private class zza implements OnFailureListener, OnSuccessListener<Void> {
        private zza() {
        }

        @Nullable
        private ConnectionResult zzvs() {
            int iIntValue;
            int i;
            ConnectionResult connectionResult;
            ConnectionResult connectionResult2 = null;
            int i2 = 0;
            for (Api api : zzaac.this.zzazu.keySet()) {
                ConnectionResult connectionResult3 = (ConnectionResult) zzaac.this.zzazz.get(((com.google.android.gms.common.api.zzc) zzaac.this.zzazt.get(api.zzuH())).getApiKey());
                if (!connectionResult3.isSuccess() && (iIntValue = ((Integer) zzaac.this.zzazu.get(api)).intValue()) != 2 && (iIntValue != 1 || connectionResult3.hasResolution() || zzaac.this.zzazw.isUserResolvableError(connectionResult3.getErrorCode()))) {
                    int priority = api.zzuF().getPriority();
                    if (connectionResult2 == null || i2 > priority) {
                        i = priority;
                        connectionResult = connectionResult3;
                    } else {
                        connectionResult = connectionResult2;
                        i = i2;
                    }
                    connectionResult2 = connectionResult;
                    i2 = i;
                }
            }
            return connectionResult2;
        }

        private void zzvt() {
            if (zzaac.this.zzazs == null) {
                zzaac.this.zzazv.zzaAs = Collections.emptySet();
                return;
            }
            HashSet hashSet = new HashSet(zzaac.this.zzazs.zzxe());
            Map<Api<?>, zzg.zza> mapZzxg = zzaac.this.zzazs.zzxg();
            for (Api<?> api : mapZzxg.keySet()) {
                ConnectionResult connectionResult = (ConnectionResult) zzaac.this.zzazz.get(((com.google.android.gms.common.api.zzc) zzaac.this.zzazt.get(api.zzuH())).getApiKey());
                if (connectionResult != null && connectionResult.isSuccess()) {
                    hashSet.addAll(mapZzxg.get(api).zzajm);
                }
            }
            zzaac.this.zzazv.zzaAs = hashSet;
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(@NonNull Exception exc) {
            com.google.android.gms.common.api.zzb zzbVar = (com.google.android.gms.common.api.zzb) exc;
            zzaac.this.zzazn.lock();
            try {
                zzaac.this.zzazz = zzbVar.zzuK();
                zzaac.this.zzazA = zzvs();
                if (zzaac.this.zzazA == null) {
                    zzvt();
                    zzaac.this.zzazv.zzo(null);
                } else {
                    zzaac.this.zzazy = false;
                    zzaac.this.zzazv.zzc(zzaac.this.zzazA);
                }
                zzaac.this.zzazx.signalAll();
            } finally {
                zzaac.this.zzazn.unlock();
            }
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r5) {
            zzaac.this.zzazn.lock();
            try {
                zzaac.this.zzazz = new ArrayMap(zzaac.this.zzazt.size());
                Iterator it = zzaac.this.zzazt.keySet().iterator();
                while (it.hasNext()) {
                    zzaac.this.zzazz.put(((com.google.android.gms.common.api.zzc) zzaac.this.zzazt.get((Api.zzc) it.next())).getApiKey(), ConnectionResult.zzawX);
                }
                zzvt();
                zzaac.this.zzazv.zzo(null);
                zzaac.this.zzazx.signalAll();
            } finally {
                zzaac.this.zzazn.unlock();
            }
        }
    }

    public zzaac(Context context, Lock lock, Looper looper, com.google.android.gms.common.zzc zzcVar, Map<Api.zzc<?>, Api.zze> map, com.google.android.gms.common.internal.zzg zzgVar, Map<Api<?>, Integer> map2, Api.zza<? extends zzaxn, zzaxo> zzaVar, ArrayList<zzzy> arrayList, zzaal zzaalVar) {
        this.zzazn = lock;
        this.zzrx = looper;
        this.zzazx = lock.newCondition();
        this.zzazw = zzcVar;
        this.zzazv = zzaalVar;
        this.zzazu = map2;
        this.zzazs = zzgVar;
        HashMap map3 = new HashMap();
        for (Api<?> api : map2.keySet()) {
            map3.put(api.zzuH(), api);
        }
        HashMap map4 = new HashMap();
        for (zzzy zzzyVar : arrayList) {
            map4.put(zzzyVar.zzawb, zzzyVar);
        }
        for (Map.Entry<Api.zzc<?>, Api.zze> entry : map.entrySet()) {
            Api api2 = (Api) map3.get(entry.getKey());
            this.zzazt.put(entry.getKey(), new zzaab(context, api2, looper, entry.getValue(), (zzzy) map4.get(api2), zzgVar, zzaVar));
        }
        this.zzaxK = zzaap.zzvS();
    }

    @Override // com.google.android.gms.internal.zzaau
    public ConnectionResult blockingConnect() {
        connect();
        while (isConnecting()) {
            try {
                this.zzazx.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
        }
        return isConnected() ? ConnectionResult.zzawX : this.zzazA != null ? this.zzazA : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.internal.zzaau
    public ConnectionResult blockingConnect(long j, TimeUnit timeUnit) {
        connect();
        long nanos = timeUnit.toNanos(j);
        while (isConnecting()) {
            if (nanos <= 0) {
                disconnect();
                return new ConnectionResult(14, null);
            }
            try {
                nanos = this.zzazx.awaitNanos(nanos);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, null);
        }
        return isConnected() ? ConnectionResult.zzawX : this.zzazA != null ? this.zzazA : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.internal.zzaau
    public void connect() {
        this.zzazn.lock();
        try {
            if (this.zzazy) {
                return;
            }
            this.zzazy = true;
            this.zzazz = null;
            this.zzazA = null;
            zza zzaVar = new zza();
            zzact zzactVar = new zzact(this.zzrx);
            this.zzaxK.zza(this.zzazt.values()).addOnSuccessListener(zzactVar, zzaVar).addOnFailureListener(zzactVar, zzaVar);
        } finally {
            this.zzazn.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzaau
    public void disconnect() {
        this.zzazn.lock();
        try {
            this.zzazy = false;
            this.zzazz = null;
            this.zzazA = null;
            this.zzazx.signalAll();
        } finally {
            this.zzazn.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzaau
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // com.google.android.gms.internal.zzaau
    @Nullable
    public ConnectionResult getConnectionResult(@NonNull Api<?> api) {
        this.zzazn.lock();
        try {
            if (((zzaab) this.zzazt.get(api.zzuH())).zzvr().isConnected()) {
                return ConnectionResult.zzawX;
            }
            if (this.zzazz != null) {
                return this.zzazz.get(this.zzazt.get(api.zzuH()).getApiKey());
            }
            this.zzazn.unlock();
            return null;
        } finally {
            this.zzazn.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    @Override // com.google.android.gms.internal.zzaau
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isConnected() {
        /*
            r2 = this;
            java.util.concurrent.locks.Lock r0 = r2.zzazn
            r0.lock()
            java.util.Map<com.google.android.gms.internal.zzzs<?>, com.google.android.gms.common.ConnectionResult> r0 = r2.zzazz     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L14
            com.google.android.gms.common.ConnectionResult r0 = r2.zzazA     // Catch: java.lang.Throwable -> L16
            if (r0 != 0) goto L14
            r0 = 1
        Le:
            java.util.concurrent.locks.Lock r1 = r2.zzazn
            r1.unlock()
            return r0
        L14:
            r0 = 0
            goto Le
        L16:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = r2.zzazn
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzaac.isConnected():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    @Override // com.google.android.gms.internal.zzaau
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isConnecting() {
        /*
            r2 = this;
            java.util.concurrent.locks.Lock r0 = r2.zzazn
            r0.lock()
            java.util.Map<com.google.android.gms.internal.zzzs<?>, com.google.android.gms.common.ConnectionResult> r0 = r2.zzazz     // Catch: java.lang.Throwable -> L16
            if (r0 != 0) goto L14
            boolean r0 = r2.zzazy     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L14
            r0 = 1
        Le:
            java.util.concurrent.locks.Lock r1 = r2.zzazn
            r1.unlock()
            return r0
        L14:
            r0 = 0
            goto Le
        L16:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = r2.zzazn
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzaac.isConnecting():boolean");
    }

    @Override // com.google.android.gms.internal.zzaau
    public <A extends Api.zzb, R extends Result, T extends zzzv.zza<R, A>> T zza(@NonNull T t) {
        this.zzazv.zzaAx.zzb(t);
        return (T) this.zzazt.get(t.zzuH()).doRead(t);
    }

    @Override // com.google.android.gms.internal.zzaau
    public boolean zza(zzabi zzabiVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.zzaau
    public <A extends Api.zzb, T extends zzzv.zza<? extends Result, A>> T zzb(@NonNull T t) {
        this.zzazv.zzaAx.zzb(t);
        return (T) this.zzazt.get(t.zzuH()).doWrite(t);
    }

    @Override // com.google.android.gms.internal.zzaau
    public void zzuN() {
    }

    @Override // com.google.android.gms.internal.zzaau
    public void zzvj() {
    }
}
