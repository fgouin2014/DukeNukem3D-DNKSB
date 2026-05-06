package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.R;
import com.google.appinventor.components.common.PropertyTypeConstants;

/* JADX INFO: loaded from: classes2.dex */
public class zzam {
    private final Resources zzaFn;
    private final String zzaFo;

    public zzam(Context context) {
        zzac.zzw(context);
        this.zzaFn = context.getResources();
        this.zzaFo = this.zzaFn.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public String getString(String str) {
        int identifier = this.zzaFn.getIdentifier(str, PropertyTypeConstants.PROPERTY_TYPE_STRING, this.zzaFo);
        if (identifier == 0) {
            return null;
        }
        return this.zzaFn.getString(identifier);
    }
}
