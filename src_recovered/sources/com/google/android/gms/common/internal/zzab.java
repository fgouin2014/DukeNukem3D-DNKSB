package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class zzab {
    private static final zzb zzaEZ = new zzb() { // from class: com.google.android.gms.common.internal.zzab.1
        @Override // com.google.android.gms.common.internal.zzab.zzb
        public com.google.android.gms.common.api.zza zzG(Status status) {
            return com.google.android.gms.common.internal.zzb.zzF(status);
        }
    };

    public interface zza<R extends Result, T> {
        T zzf(R r);
    }

    public interface zzb {
        com.google.android.gms.common.api.zza zzG(Status status);
    }

    public static <R extends Result, T extends com.google.android.gms.common.api.zze<R>> Task<T> zza(PendingResult<R> pendingResult, final T t) {
        return zza(pendingResult, new zza<R, T>() { // from class: com.google.android.gms.common.internal.zzab.3
            /* JADX WARN: Incorrect return type in method signature: (TR;)TT; */
            @Override // com.google.android.gms.common.internal.zzab.zza
            /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
            public com.google.android.gms.common.api.zze zzf(Result result) {
                t.zzb(result);
                return t;
            }
        });
    }

    public static <R extends Result, T> Task<T> zza(PendingResult<R> pendingResult, zza<R, T> zzaVar) {
        return zza(pendingResult, zzaVar, zzaEZ);
    }

    public static <R extends Result, T> Task<T> zza(final PendingResult<R> pendingResult, final zza<R, T> zzaVar, final zzb zzbVar) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        pendingResult.zza(new PendingResult.zza() { // from class: com.google.android.gms.common.internal.zzab.2
            @Override // com.google.android.gms.common.api.PendingResult.zza
            public void zzx(Status status) {
                if (!status.isSuccess()) {
                    taskCompletionSource.setException(zzbVar.zzG(status));
                } else {
                    taskCompletionSource.setResult(zzaVar.zzf(pendingResult.await(0L, TimeUnit.MILLISECONDS)));
                }
            }
        });
        return taskCompletionSource.getTask();
    }
}
