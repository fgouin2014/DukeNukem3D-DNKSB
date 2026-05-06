package com.google.android.gms.internal;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.NativeAd;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public class zzha extends NativeAd.Image {
    private final Drawable mDrawable;
    private final Uri mUri;
    private final double zzFR;
    private final zzgz zzGR;

    public zzha(zzgz zzgzVar) {
        com.google.android.gms.dynamic.zzd zzdVarZzfK;
        Uri uri = null;
        this.zzGR = zzgzVar;
        try {
            zzdVarZzfK = this.zzGR.zzfK();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get drawable.", e);
        }
        Drawable drawable = zzdVarZzfK != null ? (Drawable) com.google.android.gms.dynamic.zze.zzE(zzdVarZzfK) : null;
        this.mDrawable = drawable;
        try {
            uri = this.zzGR.getUri();
        } catch (RemoteException e2) {
            zzpy.zzb("Failed to get uri.", e2);
        }
        this.mUri = uri;
        double scale = 1.0d;
        try {
            scale = this.zzGR.getScale();
        } catch (RemoteException e3) {
            zzpy.zzb("Failed to get scale.", e3);
        }
        this.zzFR = scale;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public Drawable getDrawable() {
        return this.mDrawable;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public double getScale() {
        return this.zzFR;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public Uri getUri() {
        return this.mUri;
    }
}
