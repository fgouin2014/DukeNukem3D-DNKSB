package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.net.TrafficStats;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
public class zzg extends Thread {
    private final zzb zzi;
    private final zzn zzj;
    private volatile boolean zzk;
    private final BlockingQueue<zzk<?>> zzw;
    private final zzf zzx;

    public zzg(BlockingQueue<zzk<?>> blockingQueue, zzf zzfVar, zzb zzbVar, zzn zznVar) {
        super("VolleyNetworkDispatcher");
        this.zzk = false;
        this.zzw = blockingQueue;
        this.zzx = zzfVar;
        this.zzi = zzbVar;
        this.zzj = zznVar;
    }

    @TargetApi(14)
    private void zzb(zzk<?> zzkVar) {
        if (Build.VERSION.SDK_INT >= 14) {
            TrafficStats.setThreadStatsTag(zzkVar.zzf());
        }
    }

    private void zzb(zzk<?> zzkVar, zzr zzrVar) {
        this.zzj.zza(zzkVar, zzkVar.zzb(zzrVar));
    }

    public void quit() {
        this.zzk = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        zzk<?> zzkVarTake;
        zzi zziVarZza;
        Process.setThreadPriority(10);
        while (true) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                zzkVarTake = this.zzw.take();
                try {
                    zzkVarTake.zzc("network-queue-take");
                    zzb(zzkVarTake);
                    zziVarZza = this.zzx.zza(zzkVarTake);
                    zzkVarTake.zzc("network-http-complete");
                } catch (zzr e) {
                    e.zza(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    zzb(zzkVarTake, e);
                } catch (Exception e2) {
                    zzs.zza(e2, "Unhandled exception %s", e2.toString());
                    zzr zzrVar = new zzr(e2);
                    zzrVar.zza(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    this.zzj.zza(zzkVarTake, zzrVar);
                }
            } catch (InterruptedException e3) {
                if (this.zzk) {
                    return;
                }
            }
            if (zziVarZza.zzz && zzkVarTake.zzs()) {
                zzkVarTake.zzd("not-modified");
            } else {
                zzm<?> zzmVarZza = zzkVarTake.zza(zziVarZza);
                zzkVarTake.zzc("network-parse-complete");
                if (zzkVarTake.zzn() && zzmVarZza.zzae != null) {
                    this.zzi.zza(zzkVarTake.zzg(), zzmVarZza.zzae);
                    zzkVarTake.zzc("network-cache-written");
                }
                zzkVarTake.zzr();
                this.zzj.zza(zzkVarTake, zzmVarZza);
            }
        }
    }
}
