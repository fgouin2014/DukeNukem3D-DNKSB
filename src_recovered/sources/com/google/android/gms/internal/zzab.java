package com.google.android.gms.internal;

import com.google.android.gms.internal.zzm;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public class zzab extends zzk<String> {
    private final zzm.zzb<String> zzaF;

    public zzab(int i, String str, zzm.zzb<String> zzbVar, zzm.zza zzaVar) {
        super(i, str, zzaVar);
        this.zzaF = zzbVar;
    }

    @Override // com.google.android.gms.internal.zzk
    protected zzm<String> zza(zzi zziVar) {
        String str;
        try {
            str = new String(zziVar.data, zzx.zza(zziVar.zzy));
        } catch (UnsupportedEncodingException e) {
            str = new String(zziVar.data);
        }
        return zzm.zza(str, zzx.zzb(zziVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzk
    /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public void zza(String str) {
        this.zzaF.zzb(str);
    }
}
