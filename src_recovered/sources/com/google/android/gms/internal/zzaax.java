package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Intent;
import android.support.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public interface zzaax {
    void startActivityForResult(Intent intent, int i);

    <T extends zzaaw> T zza(String str, Class<T> cls);

    void zza(String str, @NonNull zzaaw zzaawVar);

    Activity zzwo();
}
