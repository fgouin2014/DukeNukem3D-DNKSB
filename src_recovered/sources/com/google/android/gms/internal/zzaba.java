package com.google.android.gms.internal;

import android.os.Looper;
import android.support.annotation.NonNull;
import com.google.android.gms.internal.zzaaz;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class zzaba {
    private final Set<zzaaz<?>> zzarH = Collections.newSetFromMap(new WeakHashMap());

    public static <L> zzaaz.zzb<L> zza(@NonNull L l, @NonNull String str) {
        com.google.android.gms.common.internal.zzac.zzb(l, "Listener must not be null");
        com.google.android.gms.common.internal.zzac.zzb(str, "Listener type must not be null");
        com.google.android.gms.common.internal.zzac.zzh(str, "Listener type must not be empty");
        return new zzaaz.zzb<>(l, str);
    }

    public static <L> zzaaz<L> zzb(@NonNull L l, @NonNull Looper looper, @NonNull String str) {
        com.google.android.gms.common.internal.zzac.zzb(l, "Listener must not be null");
        com.google.android.gms.common.internal.zzac.zzb(looper, "Looper must not be null");
        com.google.android.gms.common.internal.zzac.zzb(str, "Listener type must not be null");
        return new zzaaz<>(looper, l, str);
    }

    public void release() {
        Iterator<zzaaz<?>> it = this.zzarH.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.zzarH.clear();
    }

    public <L> zzaaz<L> zza(@NonNull L l, @NonNull Looper looper, @NonNull String str) {
        zzaaz<L> zzaazVarZzb = zzb(l, looper, str);
        this.zzarH.add(zzaazVarZzb);
        return zzaazVarZzb;
    }

    public <L> zzaaz<L> zzb(@NonNull L l, Looper looper) {
        return zza(l, looper, "NO_TYPE");
    }
}
