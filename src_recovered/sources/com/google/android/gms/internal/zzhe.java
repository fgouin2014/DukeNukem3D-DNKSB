package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.NativeAppInstallAd;
import com.google.android.gms.internal.zzgz;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public class zzhe extends NativeAppInstallAd {
    private final zzhd zzGS;
    private final zzha zzGU;
    private final List<NativeAd.Image> zzGT = new ArrayList();
    private VideoController zzzW = new VideoController();

    public zzhe(zzhd zzhdVar) {
        zzgz zzgzVarZzfL;
        this.zzGS = zzhdVar;
        try {
            List images = this.zzGS.getImages();
            if (images != null) {
                Iterator it = images.iterator();
                while (it.hasNext()) {
                    zzgz zzgzVarZze = zze(it.next());
                    if (zzgzVarZze != null) {
                        this.zzGT.add(new zzha(zzgzVarZze));
                    }
                }
            }
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get image.", e);
        }
        try {
            zzgzVarZzfL = this.zzGS.zzfL();
        } catch (RemoteException e2) {
            zzpy.zzb("Failed to get icon.", e2);
        }
        zzha zzhaVar = zzgzVarZzfL != null ? new zzha(zzgzVarZzfL) : null;
        this.zzGU = zzhaVar;
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public void destroy() {
        try {
            this.zzGS.destroy();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to destroy", e);
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public CharSequence getBody() {
        try {
            return this.zzGS.getBody();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get body.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public CharSequence getCallToAction() {
        try {
            return this.zzGS.getCallToAction();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get call to action.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public Bundle getExtras() {
        try {
            return this.zzGS.getExtras();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get extras", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public CharSequence getHeadline() {
        try {
            return this.zzGS.getHeadline();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get headline.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public NativeAd.Image getIcon() {
        return this.zzGU;
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public List<NativeAd.Image> getImages() {
        return this.zzGT;
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public CharSequence getPrice() {
        try {
            return this.zzGS.getPrice();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get price.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public Double getStarRating() {
        try {
            double starRating = this.zzGS.getStarRating();
            if (starRating == -1.0d) {
                return null;
            }
            return Double.valueOf(starRating);
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get star rating.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public CharSequence getStore() {
        try {
            return this.zzGS.getStore();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get store", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public VideoController getVideoController() {
        try {
            if (this.zzGS.zzbG() != null) {
                this.zzzW.zza(this.zzGS.zzbG());
            }
        } catch (RemoteException e) {
            zzpy.zzb("Exception occurred while getting video controller", e);
        }
        return this.zzzW;
    }

    zzgz zze(Object obj) {
        if (obj instanceof IBinder) {
            return zzgz.zza.zzB((IBinder) obj);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.ads.formats.NativeAd
    /* JADX INFO: renamed from: zzfM, reason: merged with bridge method [inline-methods] */
    public com.google.android.gms.dynamic.zzd zzbv() {
        try {
            return this.zzGS.zzfM();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to retrieve native ad engine.", e);
            return null;
        }
    }
}
