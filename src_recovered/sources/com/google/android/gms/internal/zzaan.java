package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.internal.zzaau;
import com.google.android.gms.internal.zzzv;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes2.dex */
public class zzaan implements zzaau, zzzz {
    private final Context mContext;
    private final Condition zzaAE;
    private final zzb zzaAF;
    private volatile zzaam zzaAH;
    int zzaAJ;
    final zzaau.zza zzaAK;
    final Map<Api.zzc<?>, Api.zze> zzaAr;
    final Api.zza<? extends zzaxn, zzaxo> zzaxY;
    final zzaal zzazd;
    private final Lock zzazn;
    final com.google.android.gms.common.internal.zzg zzazs;
    final Map<Api<?>, Integer> zzazu;
    private final com.google.android.gms.common.zzc zzazw;
    final Map<Api.zzc<?>, ConnectionResult> zzaAG = new HashMap();
    private ConnectionResult zzaAI = null;

    static abstract class zza {
        private final zzaam zzaAL;

        protected zza(zzaam zzaamVar) {
            this.zzaAL = zzaamVar;
        }

        public final void zzc(zzaan zzaanVar) {
            zzaanVar.zzazn.lock();
            try {
                if (zzaanVar.zzaAH != this.zzaAL) {
                    return;
                }
                zzvA();
            } finally {
                zzaanVar.zzazn.unlock();
            }
        }

        protected abstract void zzvA();
    }

    final class zzb extends Handler {
        zzb(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    ((zza) message.obj).zzc(zzaan.this);
                    return;
                case 2:
                    throw ((RuntimeException) message.obj);
                default:
                    Log.w("GACStateManager", new StringBuilder(31).append("Unknown message id: ").append(message.what).toString());
                    return;
            }
        }
    }

    public zzaan(Context context, zzaal zzaalVar, Lock lock, Looper looper, com.google.android.gms.common.zzc zzcVar, Map<Api.zzc<?>, Api.zze> map, com.google.android.gms.common.internal.zzg zzgVar, Map<Api<?>, Integer> map2, Api.zza<? extends zzaxn, zzaxo> zzaVar, ArrayList<zzzy> arrayList, zzaau.zza zzaVar2) {
        this.mContext = context;
        this.zzazn = lock;
        this.zzazw = zzcVar;
        this.zzaAr = map;
        this.zzazs = zzgVar;
        this.zzazu = map2;
        this.zzaxY = zzaVar;
        this.zzazd = zzaalVar;
        this.zzaAK = zzaVar2;
        Iterator<zzzy> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().zza(this);
        }
        this.zzaAF = new zzb(looper);
        this.zzaAE = lock.newCondition();
        this.zzaAH = new zzaak(this);
    }

    @Override // com.google.android.gms.internal.zzaau
    public ConnectionResult blockingConnect() {
        connect();
        while (isConnecting()) {
            try {
                this.zzaAE.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
        }
        return isConnected() ? ConnectionResult.zzawX : this.zzaAI != null ? this.zzaAI : new ConnectionResult(13, null);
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
                nanos = this.zzaAE.awaitNanos(nanos);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, null);
        }
        return isConnected() ? ConnectionResult.zzawX : this.zzaAI != null ? this.zzaAI : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.internal.zzaau
    public void connect() {
        this.zzaAH.connect();
    }

    @Override // com.google.android.gms.internal.zzaau
    public void disconnect() {
        if (this.zzaAH.disconnect()) {
            this.zzaAG.clear();
        }
    }

    @Override // com.google.android.gms.internal.zzaau
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String strConcat = String.valueOf(str).concat("  ");
        printWriter.append((CharSequence) str).append("mState=").println(this.zzaAH);
        for (Api<?> api : this.zzazu.keySet()) {
            printWriter.append((CharSequence) str).append((CharSequence) api.getName()).println(":");
            this.zzaAr.get(api.zzuH()).dump(strConcat, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.internal.zzaau
    @Nullable
    public ConnectionResult getConnectionResult(@NonNull Api<?> api) {
        Api.zzc<?> zzcVarZzuH = api.zzuH();
        if (this.zzaAr.containsKey(zzcVarZzuH)) {
            if (this.zzaAr.get(zzcVarZzuH).isConnected()) {
                return ConnectionResult.zzawX;
            }
            if (this.zzaAG.containsKey(zzcVarZzuH)) {
                return this.zzaAG.get(zzcVarZzuH);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.zzaau
    public boolean isConnected() {
        return this.zzaAH instanceof zzaai;
    }

    @Override // com.google.android.gms.internal.zzaau
    public boolean isConnecting() {
        return this.zzaAH instanceof zzaaj;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnected(@Nullable Bundle bundle) {
        this.zzazn.lock();
        try {
            this.zzaAH.onConnected(bundle);
        } finally {
            this.zzazn.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnectionSuspended(int i) {
        this.zzazn.lock();
        try {
            this.zzaAH.onConnectionSuspended(i);
        } finally {
            this.zzazn.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzaau
    public <A extends Api.zzb, R extends Result, T extends zzzv.zza<R, A>> T zza(@NonNull T t) {
        t.zzvf();
        return (T) this.zzaAH.zza(t);
    }

    @Override // com.google.android.gms.internal.zzzz
    public void zza(@NonNull ConnectionResult connectionResult, @NonNull Api<?> api, int i) {
        this.zzazn.lock();
        try {
            this.zzaAH.zza(connectionResult, api, i);
        } finally {
            this.zzazn.unlock();
        }
    }

    void zza(zza zzaVar) {
        this.zzaAF.sendMessage(this.zzaAF.obtainMessage(1, zzaVar));
    }

    void zza(RuntimeException runtimeException) {
        this.zzaAF.sendMessage(this.zzaAF.obtainMessage(2, runtimeException));
    }

    @Override // com.google.android.gms.internal.zzaau
    public boolean zza(zzabi zzabiVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.zzaau
    public <A extends Api.zzb, T extends zzzv.zza<? extends Result, A>> T zzb(@NonNull T t) {
        t.zzvf();
        return (T) this.zzaAH.zzb(t);
    }

    void zzh(ConnectionResult connectionResult) {
        this.zzazn.lock();
        try {
            this.zzaAI = connectionResult;
            this.zzaAH = new zzaak(this);
            this.zzaAH.begin();
            this.zzaAE.signalAll();
        } finally {
            this.zzazn.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzaau
    public void zzuN() {
    }

    void zzvO() {
        this.zzazn.lock();
        try {
            this.zzaAH = new zzaaj(this, this.zzazs, this.zzazu, this.zzazw, this.zzaxY, this.zzazn, this.mContext);
            this.zzaAH.begin();
            this.zzaAE.signalAll();
        } finally {
            this.zzazn.unlock();
        }
    }

    void zzvP() {
        this.zzazn.lock();
        try {
            this.zzazd.zzvL();
            this.zzaAH = new zzaai(this);
            this.zzaAH.begin();
            this.zzaAE.signalAll();
        } finally {
            this.zzazn.unlock();
        }
    }

    void zzvQ() {
        Iterator<Api.zze> it = this.zzaAr.values().iterator();
        while (it.hasNext()) {
            it.next().disconnect();
        }
    }

    @Override // com.google.android.gms.internal.zzaau
    public void zzvj() {
        if (isConnected()) {
            ((zzaai) this.zzaAH).zzvz();
        }
    }
}
