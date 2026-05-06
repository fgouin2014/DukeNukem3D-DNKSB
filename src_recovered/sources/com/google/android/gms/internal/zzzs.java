package com.google.android.gms.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;

/* JADX INFO: loaded from: classes2.dex */
public final class zzzs<O extends Api.ApiOptions> {
    private final Api<O> zzawb;
    private final O zzaxG;
    private final boolean zzayv;
    private final int zzayw;

    private zzzs(Api<O> api) {
        this.zzayv = true;
        this.zzawb = api;
        this.zzaxG = null;
        this.zzayw = System.identityHashCode(this);
    }

    private zzzs(Api<O> api, O o) {
        this.zzayv = false;
        this.zzawb = api;
        this.zzaxG = o;
        this.zzayw = com.google.android.gms.common.internal.zzaa.hashCode(this.zzawb, this.zzaxG);
    }

    public static <O extends Api.ApiOptions> zzzs<O> zza(Api<O> api, O o) {
        return new zzzs<>(api, o);
    }

    public static <O extends Api.ApiOptions> zzzs<O> zzb(Api<O> api) {
        return new zzzs<>(api);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof zzzs)) {
                return false;
            }
            zzzs zzzsVar = (zzzs) obj;
            if (this.zzayv || zzzsVar.zzayv || !com.google.android.gms.common.internal.zzaa.equal(this.zzawb, zzzsVar.zzawb) || !com.google.android.gms.common.internal.zzaa.equal(this.zzaxG, zzzsVar.zzaxG)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return this.zzayw;
    }

    public String zzuV() {
        return this.zzawb.getName();
    }
}
