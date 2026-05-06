package com.google.android.gms.internal;

import com.google.android.gms.ads.formats.NativeAppInstallAd;
import com.google.android.gms.internal.zzhj;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public class zzho extends zzhj.zza {
    private final NativeAppInstallAd.OnAppInstallAdLoadedListener zzGY;

    public zzho(NativeAppInstallAd.OnAppInstallAdLoadedListener onAppInstallAdLoadedListener) {
        this.zzGY = onAppInstallAdLoadedListener;
    }

    @Override // com.google.android.gms.internal.zzhj
    public void zza(zzhd zzhdVar) {
        this.zzGY.onAppInstallAdLoaded(zzb(zzhdVar));
    }

    zzhe zzb(zzhd zzhdVar) {
        return new zzhe(zzhdVar);
    }
}
