package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.NativeCustomTemplateAd;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public class zzhi implements NativeCustomTemplateAd {
    private final zzhh zzGX;

    public zzhi(zzhh zzhhVar) {
        this.zzGX = zzhhVar;
    }

    @Override // com.google.android.gms.ads.formats.NativeCustomTemplateAd
    public List<String> getAvailableAssetNames() {
        try {
            return this.zzGX.getAvailableAssetNames();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get available asset names.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeCustomTemplateAd
    public String getCustomTemplateId() {
        try {
            return this.zzGX.getCustomTemplateId();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get custom template id.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeCustomTemplateAd
    public NativeAd.Image getImage(String str) {
        try {
            zzgz zzgzVarZzZ = this.zzGX.zzZ(str);
            if (zzgzVarZzZ != null) {
                return new zzha(zzgzVarZzZ);
            }
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get image.", e);
        }
        return null;
    }

    @Override // com.google.android.gms.ads.formats.NativeCustomTemplateAd
    public CharSequence getText(String str) {
        try {
            return this.zzGX.zzY(str);
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get string.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeCustomTemplateAd
    public void performClick(String str) {
        try {
            this.zzGX.performClick(str);
        } catch (RemoteException e) {
            zzpy.zzb("Failed to perform click.", e);
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeCustomTemplateAd
    public void recordImpression() {
        try {
            this.zzGX.recordImpression();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to record impression.", e);
        }
    }
}
