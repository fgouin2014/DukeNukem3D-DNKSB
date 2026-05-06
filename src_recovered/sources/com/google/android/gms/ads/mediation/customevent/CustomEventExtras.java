package com.google.android.gms.ads.mediation.customevent;

import com.google.ads.mediation.NetworkExtras;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class CustomEventExtras implements NetworkExtras {
    private final HashMap<String, Object> zzZV = new HashMap<>();

    public Object getExtra(String str) {
        return this.zzZV.get(str);
    }

    public void setExtra(String str, Object obj) {
        this.zzZV.put(str, obj);
    }
}
