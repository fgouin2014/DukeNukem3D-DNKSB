package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.zzd;
import com.google.android.gms.dynamic.zze;
import com.google.android.gms.flags.impl.zza;
import com.google.android.gms.internal.zzapq;

/* JADX INFO: loaded from: classes2.dex */
@DynamiteApi
public class FlagProviderImpl extends zzapq.zza {
    private SharedPreferences zzAN;
    private boolean zztW = false;

    @Override // com.google.android.gms.internal.zzapq
    public boolean getBooleanFlagValue(String str, boolean z, int i) {
        return !this.zztW ? z : zza.C0018zza.zza(this.zzAN, str, Boolean.valueOf(z)).booleanValue();
    }

    @Override // com.google.android.gms.internal.zzapq
    public int getIntFlagValue(String str, int i, int i2) {
        return !this.zztW ? i : zza.zzb.zza(this.zzAN, str, Integer.valueOf(i)).intValue();
    }

    @Override // com.google.android.gms.internal.zzapq
    public long getLongFlagValue(String str, long j, int i) {
        return !this.zztW ? j : zza.zzc.zza(this.zzAN, str, Long.valueOf(j)).longValue();
    }

    @Override // com.google.android.gms.internal.zzapq
    public String getStringFlagValue(String str, String str2, int i) {
        return !this.zztW ? str2 : zza.zzd.zza(this.zzAN, str, str2);
    }

    @Override // com.google.android.gms.internal.zzapq
    public void init(zzd zzdVar) {
        Context context = (Context) zze.zzE(zzdVar);
        if (this.zztW) {
            return;
        }
        try {
            this.zzAN = zzb.zzm(context.createPackageContext("com.google.android.gms", 0));
            this.zztW = true;
        } catch (PackageManager.NameNotFoundException e) {
        }
    }
}
