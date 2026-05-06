package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.NativeContentAd;
import com.google.android.gms.internal.zzgz;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public class zzhg extends NativeContentAd {
    private final List<NativeAd.Image> zzGT = new ArrayList();
    private final zzhf zzGV;
    private final zzha zzGW;

    public zzhg(zzhf zzhfVar) {
        zzgz zzgzVarZzfQ;
        this.zzGV = zzhfVar;
        try {
            List images = this.zzGV.getImages();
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
            zzgzVarZzfQ = this.zzGV.zzfQ();
        } catch (RemoteException e2) {
            zzpy.zzb("Failed to get icon.", e2);
        }
        zzha zzhaVar = zzgzVarZzfQ != null ? new zzha(zzgzVarZzfQ) : null;
        this.zzGW = zzhaVar;
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public void destroy() {
        try {
            this.zzGV.destroy();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to destroy", e);
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public CharSequence getAdvertiser() {
        try {
            return this.zzGV.getAdvertiser();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get attribution.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public CharSequence getBody() {
        try {
            return this.zzGV.getBody();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get body.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public CharSequence getCallToAction() {
        try {
            return this.zzGV.getCallToAction();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get call to action.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public Bundle getExtras() {
        try {
            return this.zzGV.getExtras();
        } catch (RemoteException e) {
            zzpy.zzc("Failed to get extras", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public CharSequence getHeadline() {
        try {
            return this.zzGV.getHeadline();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to get headline.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public List<NativeAd.Image> getImages() {
        return this.zzGT;
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public NativeAd.Image getLogo() {
        return this.zzGW;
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
            return this.zzGV.zzfM();
        } catch (RemoteException e) {
            zzpy.zzb("Failed to retrieve native ad engine.", e);
            return null;
        }
    }
}
