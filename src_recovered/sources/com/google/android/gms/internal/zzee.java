package com.google.android.gms.internal;

import com.google.android.gms.ads.doubleclick.AppEventListener;
import com.google.android.gms.internal.zzer;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public final class zzee extends zzer.zza {
    private final AppEventListener zzzq;

    public zzee(AppEventListener appEventListener) {
        this.zzzq = appEventListener;
    }

    @Override // com.google.android.gms.internal.zzer
    public void onAppEvent(String str, String str2) {
        this.zzzq.onAppEvent(str, str2);
    }
}
