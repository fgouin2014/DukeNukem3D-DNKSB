package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class zzl {
    private AtomicInteger zzW;
    private final Map<String, Queue<zzk<?>>> zzX;
    private final Set<zzk<?>> zzY;
    private final PriorityBlockingQueue<zzk<?>> zzZ;
    private final PriorityBlockingQueue<zzk<?>> zzaa;
    private zzg[] zzab;
    private zzc zzac;
    private List<Object> zzad;
    private final zzb zzi;
    private final zzn zzj;
    private final zzf zzx;

    public zzl(zzb zzbVar, zzf zzfVar) {
        this(zzbVar, zzfVar, 4);
    }

    public zzl(zzb zzbVar, zzf zzfVar, int i) {
        this(zzbVar, zzfVar, i, new zze(new Handler(Looper.getMainLooper())));
    }

    public zzl(zzb zzbVar, zzf zzfVar, int i, zzn zznVar) {
        this.zzW = new AtomicInteger();
        this.zzX = new HashMap();
        this.zzY = new HashSet();
        this.zzZ = new PriorityBlockingQueue<>();
        this.zzaa = new PriorityBlockingQueue<>();
        this.zzad = new ArrayList();
        this.zzi = zzbVar;
        this.zzx = zzfVar;
        this.zzab = new zzg[i];
        this.zzj = zznVar;
    }

    public int getSequenceNumber() {
        return this.zzW.incrementAndGet();
    }

    public void start() {
        stop();
        this.zzac = new zzc(this.zzZ, this.zzaa, this.zzi, this.zzj);
        this.zzac.start();
        for (int i = 0; i < this.zzab.length; i++) {
            zzg zzgVar = new zzg(this.zzaa, this.zzx, this.zzi, this.zzj);
            this.zzab[i] = zzgVar;
            zzgVar.start();
        }
    }

    public void stop() {
        if (this.zzac != null) {
            this.zzac.quit();
        }
        for (int i = 0; i < this.zzab.length; i++) {
            if (this.zzab[i] != null) {
                this.zzab[i].quit();
            }
        }
    }

    public <T> zzk<T> zze(zzk<T> zzkVar) {
        zzkVar.zza(this);
        synchronized (this.zzY) {
            this.zzY.add(zzkVar);
        }
        zzkVar.zza(getSequenceNumber());
        zzkVar.zzc("add-to-queue");
        if (zzkVar.zzn()) {
            synchronized (this.zzX) {
                String strZzg = zzkVar.zzg();
                if (this.zzX.containsKey(strZzg)) {
                    Queue<zzk<?>> linkedList = this.zzX.get(strZzg);
                    if (linkedList == null) {
                        linkedList = new LinkedList<>();
                    }
                    linkedList.add(zzkVar);
                    this.zzX.put(strZzg, linkedList);
                    if (zzs.DEBUG) {
                        zzs.zza("Request for cacheKey=%s is in flight, putting on hold.", strZzg);
                    }
                } else {
                    this.zzX.put(strZzg, null);
                    this.zzZ.add(zzkVar);
                }
            }
        } else {
            this.zzaa.add(zzkVar);
        }
        return zzkVar;
    }

    <T> void zzf(zzk<T> zzkVar) {
        synchronized (this.zzY) {
            this.zzY.remove(zzkVar);
        }
        synchronized (this.zzad) {
            Iterator<Object> it = this.zzad.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        if (zzkVar.zzn()) {
            synchronized (this.zzX) {
                String strZzg = zzkVar.zzg();
                Queue<zzk<?>> queueRemove = this.zzX.remove(strZzg);
                if (queueRemove != null) {
                    if (zzs.DEBUG) {
                        zzs.zza("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(queueRemove.size()), strZzg);
                    }
                    this.zzZ.addAll(queueRemove);
                }
            }
        }
    }
}
