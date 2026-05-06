package com.google.android.gms.internal;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
public class zzaae extends zzzw {
    private zzaap zzaxK;
    private final com.google.android.gms.common.util.zza<zzzs<?>> zzazH;

    private zzaae(zzaax zzaaxVar) {
        super(zzaaxVar);
        this.zzazH = new com.google.android.gms.common.util.zza<>();
        this.zzaBs.zza("ConnectionlessLifecycleHelper", this);
    }

    public static void zza(Activity activity, zzaap zzaapVar, zzzs<?> zzzsVar) {
        zzaax zzaaxVarZzs = zzs(activity);
        zzaae zzaaeVar = (zzaae) zzaaxVarZzs.zza("ConnectionlessLifecycleHelper", zzaae.class);
        if (zzaaeVar == null) {
            zzaaeVar = new zzaae(zzaaxVarZzs);
        }
        zzaaeVar.zzaxK = zzaapVar;
        zzaaeVar.zza(zzzsVar);
        zzaapVar.zza(zzaaeVar);
    }

    private void zza(zzzs<?> zzzsVar) {
        com.google.android.gms.common.internal.zzac.zzb(zzzsVar, "ApiKey cannot be null");
        this.zzazH.add(zzzsVar);
    }

    @Override // com.google.android.gms.internal.zzzw, com.google.android.gms.internal.zzaaw
    public void onStart() {
        super.onStart();
        if (this.zzazH.isEmpty()) {
            return;
        }
        this.zzaxK.zza(this);
    }

    @Override // com.google.android.gms.internal.zzzw, com.google.android.gms.internal.zzaaw
    public void onStop() {
        super.onStop();
        this.zzaxK.zzb(this);
    }

    @Override // com.google.android.gms.internal.zzzw
    protected void zza(ConnectionResult connectionResult, int i) {
        this.zzaxK.zza(connectionResult, i);
    }

    @Override // com.google.android.gms.internal.zzzw
    protected void zzuW() {
        this.zzaxK.zzuW();
    }

    com.google.android.gms.common.util.zza<zzzs<?>> zzvx() {
        return this.zzazH;
    }
}
