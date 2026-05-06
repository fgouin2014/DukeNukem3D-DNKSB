package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IBinder;
import android.view.View;
import com.google.android.gms.common.internal.zzy;
import com.google.android.gms.dynamic.zzg;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaj extends com.google.android.gms.dynamic.zzg<zzy> {
    private static final zzaj zzaFl = new zzaj();

    private zzaj() {
        super("com.google.android.gms.common.ui.SignInButtonCreatorImpl");
    }

    public static View zzd(Context context, int i, int i2) throws zzg.zza {
        return zzaFl.zze(context, i, i2);
    }

    private View zze(Context context, int i, int i2) throws zzg.zza {
        try {
            zzah zzahVar = new zzah(i, i2, null);
            return (View) com.google.android.gms.dynamic.zze.zzE(zzaT(context).zza(com.google.android.gms.dynamic.zze.zzA(context), zzahVar));
        } catch (Exception e) {
            throw new zzg.zza(new StringBuilder(64).append("Could not get button with size ").append(i).append(" and color ").append(i2).toString(), e);
        }
    }

    @Override // com.google.android.gms.dynamic.zzg
    /* JADX INFO: renamed from: zzby, reason: merged with bridge method [inline-methods] */
    public zzy zzc(IBinder iBinder) {
        return zzy.zza.zzbx(iBinder);
    }
}
