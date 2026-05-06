package com.google.android.gms.common.api;

import android.support.v4.util.ArrayMap;
import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.zzzs;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class zzb extends Exception {
    private final ArrayMap<zzzs<?>, ConnectionResult> zzaxy;

    public zzb(ArrayMap<zzzs<?>, ConnectionResult> arrayMap) {
        this.zzaxy = arrayMap;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        for (zzzs<?> zzzsVar : this.zzaxy.keySet()) {
            ConnectionResult connectionResult = this.zzaxy.get(zzzsVar);
            if (connectionResult.isSuccess()) {
                z = false;
            }
            String strValueOf = String.valueOf(zzzsVar.zzuV());
            String strValueOf2 = String.valueOf(connectionResult);
            arrayList.add(new StringBuilder(String.valueOf(strValueOf).length() + 2 + String.valueOf(strValueOf2).length()).append(strValueOf).append(": ").append(strValueOf2).toString());
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("None of the queried APIs are available. ");
        } else {
            sb.append("Some of the queried APIs are unavailable. ");
        }
        sb.append(TextUtils.join("; ", arrayList));
        return sb.toString();
    }

    public ArrayMap<zzzs<?>, ConnectionResult> zzuK() {
        return this.zzaxy;
    }
}
