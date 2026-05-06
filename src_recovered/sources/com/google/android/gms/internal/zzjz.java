package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.MediationAdapter;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.NativeAdMapper;
import com.google.android.gms.ads.mediation.NativeAppInstallAdMapper;
import com.google.android.gms.ads.mediation.NativeContentAdMapper;
import com.google.android.gms.ads.mediation.OnContextChangedListener;
import com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter;
import com.google.android.gms.internal.zzjt;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public final class zzjz extends zzjt.zza {
    private final MediationAdapter zzKU;
    private zzka zzKV;

    public zzjz(MediationAdapter mediationAdapter) {
        this.zzKU = mediationAdapter;
    }

    private Bundle zza(String str, int i, String str2) throws RemoteException {
        String strValueOf = String.valueOf(str);
        zzpy.zzbe(strValueOf.length() != 0 ? "Server parameters: ".concat(strValueOf) : new String("Server parameters: "));
        try {
            Bundle bundle = new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle2 = new Bundle();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    bundle2.putString(next, jSONObject.getString(next));
                }
                bundle = bundle2;
            }
            if (this.zzKU instanceof AdMobAdapter) {
                bundle.putString("adJson", str2);
                bundle.putInt("tagForChildDirectedTreatment", i);
            }
            return bundle;
        } catch (Throwable th) {
            zzpy.zzc("Could not get Server Parameters Bundle.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public void destroy() throws RemoteException {
        try {
            this.zzKU.onDestroy();
        } catch (Throwable th) {
            zzpy.zzc("Could not destroy adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public Bundle getInterstitialAdapterInfo() {
        if (this.zzKU instanceof zzrd) {
            return ((zzrd) this.zzKU).getInterstitialAdapterInfo();
        }
        String strValueOf = String.valueOf(this.zzKU.getClass().getCanonicalName());
        zzpy.zzbe(strValueOf.length() != 0 ? "MediationAdapter is not a v2 MediationInterstitialAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a v2 MediationInterstitialAdapter: "));
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.zzjt
    public com.google.android.gms.dynamic.zzd getView() throws RemoteException {
        if (!(this.zzKU instanceof MediationBannerAdapter)) {
            String strValueOf = String.valueOf(this.zzKU.getClass().getCanonicalName());
            zzpy.zzbe(strValueOf.length() != 0 ? "MediationAdapter is not a MediationBannerAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationBannerAdapter: "));
            throw new RemoteException();
        }
        try {
            return com.google.android.gms.dynamic.zze.zzA(((MediationBannerAdapter) this.zzKU).getBannerView());
        } catch (Throwable th) {
            zzpy.zzc("Could not get banner view from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public boolean isInitialized() throws RemoteException {
        if (!(this.zzKU instanceof MediationRewardedVideoAdAdapter)) {
            String strValueOf = String.valueOf(this.zzKU.getClass().getCanonicalName());
            zzpy.zzbe(strValueOf.length() != 0 ? "MediationAdapter is not a MediationRewardedVideoAdAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationRewardedVideoAdAdapter: "));
            throw new RemoteException();
        }
        zzpy.zzbc("Check if adapter is initialized.");
        try {
            return ((MediationRewardedVideoAdAdapter) this.zzKU).isInitialized();
        } catch (Throwable th) {
            zzpy.zzc("Could not check if adapter is initialized.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public void pause() throws RemoteException {
        try {
            this.zzKU.onPause();
        } catch (Throwable th) {
            zzpy.zzc("Could not pause adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public void resume() throws RemoteException {
        try {
            this.zzKU.onResume();
        } catch (Throwable th) {
            zzpy.zzc("Could not resume adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public void showInterstitial() throws RemoteException {
        if (!(this.zzKU instanceof MediationInterstitialAdapter)) {
            String strValueOf = String.valueOf(this.zzKU.getClass().getCanonicalName());
            zzpy.zzbe(strValueOf.length() != 0 ? "MediationAdapter is not a MediationInterstitialAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationInterstitialAdapter: "));
            throw new RemoteException();
        }
        zzpy.zzbc("Showing interstitial from adapter.");
        try {
            ((MediationInterstitialAdapter) this.zzKU).showInterstitial();
        } catch (Throwable th) {
            zzpy.zzc("Could not show interstitial from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public void showVideo() throws RemoteException {
        if (!(this.zzKU instanceof MediationRewardedVideoAdAdapter)) {
            String strValueOf = String.valueOf(this.zzKU.getClass().getCanonicalName());
            zzpy.zzbe(strValueOf.length() != 0 ? "MediationAdapter is not a MediationRewardedVideoAdAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationRewardedVideoAdAdapter: "));
            throw new RemoteException();
        }
        zzpy.zzbc("Show rewarded video ad from adapter.");
        try {
            ((MediationRewardedVideoAdAdapter) this.zzKU).showVideo();
        } catch (Throwable th) {
            zzpy.zzc("Could not show rewarded video ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzdy zzdyVar, String str, zzju zzjuVar) throws RemoteException {
        zza(zzdVar, zzdyVar, str, (String) null, zzjuVar);
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzdy zzdyVar, String str, zzoi zzoiVar, String str2) throws RemoteException {
        if (!(this.zzKU instanceof MediationRewardedVideoAdAdapter)) {
            String strValueOf = String.valueOf(this.zzKU.getClass().getCanonicalName());
            zzpy.zzbe(strValueOf.length() != 0 ? "MediationAdapter is not a MediationRewardedVideoAdAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationRewardedVideoAdAdapter: "));
            throw new RemoteException();
        }
        zzpy.zzbc("Initialize rewarded video adapter.");
        try {
            MediationRewardedVideoAdAdapter mediationRewardedVideoAdAdapter = (MediationRewardedVideoAdAdapter) this.zzKU;
            mediationRewardedVideoAdAdapter.initialize((Context) com.google.android.gms.dynamic.zze.zzE(zzdVar), new zzjy(zzdyVar.zzyF == -1 ? null : new Date(zzdyVar.zzyF), zzdyVar.zzyG, zzdyVar.zzyH != null ? new HashSet(zzdyVar.zzyH) : null, zzdyVar.zzyN, zzdyVar.zzyI, zzdyVar.zzyJ, zzdyVar.zzyU), str, new zzoj(zzoiVar), zza(str2, zzdyVar.zzyJ, (String) null), zzdyVar.zzyP != null ? zzdyVar.zzyP.getBundle(mediationRewardedVideoAdAdapter.getClass().getName()) : null);
        } catch (Throwable th) {
            zzpy.zzc("Could not initialize rewarded video adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzdy zzdyVar, String str, String str2, zzju zzjuVar) throws RemoteException {
        if (!(this.zzKU instanceof MediationInterstitialAdapter)) {
            String strValueOf = String.valueOf(this.zzKU.getClass().getCanonicalName());
            zzpy.zzbe(strValueOf.length() != 0 ? "MediationAdapter is not a MediationInterstitialAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationInterstitialAdapter: "));
            throw new RemoteException();
        }
        zzpy.zzbc("Requesting interstitial ad from adapter.");
        try {
            MediationInterstitialAdapter mediationInterstitialAdapter = (MediationInterstitialAdapter) this.zzKU;
            mediationInterstitialAdapter.requestInterstitialAd((Context) com.google.android.gms.dynamic.zze.zzE(zzdVar), new zzka(zzjuVar), zza(str, zzdyVar.zzyJ, str2), new zzjy(zzdyVar.zzyF == -1 ? null : new Date(zzdyVar.zzyF), zzdyVar.zzyG, zzdyVar.zzyH != null ? new HashSet(zzdyVar.zzyH) : null, zzdyVar.zzyN, zzdyVar.zzyI, zzdyVar.zzyJ, zzdyVar.zzyU), zzdyVar.zzyP != null ? zzdyVar.zzyP.getBundle(mediationInterstitialAdapter.getClass().getName()) : null);
        } catch (Throwable th) {
            zzpy.zzc("Could not request interstitial ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzdy zzdyVar, String str, String str2, zzju zzjuVar, zzgw zzgwVar, List<String> list) throws RemoteException {
        if (!(this.zzKU instanceof MediationNativeAdapter)) {
            String strValueOf = String.valueOf(this.zzKU.getClass().getCanonicalName());
            zzpy.zzbe(strValueOf.length() != 0 ? "MediationAdapter is not a MediationNativeAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationNativeAdapter: "));
            throw new RemoteException();
        }
        try {
            MediationNativeAdapter mediationNativeAdapter = (MediationNativeAdapter) this.zzKU;
            zzkd zzkdVar = new zzkd(zzdyVar.zzyF == -1 ? null : new Date(zzdyVar.zzyF), zzdyVar.zzyG, zzdyVar.zzyH != null ? new HashSet(zzdyVar.zzyH) : null, zzdyVar.zzyN, zzdyVar.zzyI, zzdyVar.zzyJ, zzgwVar, list, zzdyVar.zzyU);
            Bundle bundle = zzdyVar.zzyP != null ? zzdyVar.zzyP.getBundle(mediationNativeAdapter.getClass().getName()) : null;
            this.zzKV = new zzka(zzjuVar);
            mediationNativeAdapter.requestNativeAd((Context) com.google.android.gms.dynamic.zze.zzE(zzdVar), this.zzKV, zza(str, zzdyVar.zzyJ, str2), zzkdVar, bundle);
        } catch (Throwable th) {
            zzpy.zzc("Could not request native ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzec zzecVar, zzdy zzdyVar, String str, zzju zzjuVar) throws RemoteException {
        zza(zzdVar, zzecVar, zzdyVar, str, null, zzjuVar);
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzec zzecVar, zzdy zzdyVar, String str, String str2, zzju zzjuVar) throws RemoteException {
        if (!(this.zzKU instanceof MediationBannerAdapter)) {
            String strValueOf = String.valueOf(this.zzKU.getClass().getCanonicalName());
            zzpy.zzbe(strValueOf.length() != 0 ? "MediationAdapter is not a MediationBannerAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationBannerAdapter: "));
            throw new RemoteException();
        }
        zzpy.zzbc("Requesting banner ad from adapter.");
        try {
            MediationBannerAdapter mediationBannerAdapter = (MediationBannerAdapter) this.zzKU;
            mediationBannerAdapter.requestBannerAd((Context) com.google.android.gms.dynamic.zze.zzE(zzdVar), new zzka(zzjuVar), zza(str, zzdyVar.zzyJ, str2), com.google.android.gms.ads.zza.zza(zzecVar.width, zzecVar.height, zzecVar.zzzk), new zzjy(zzdyVar.zzyF == -1 ? null : new Date(zzdyVar.zzyF), zzdyVar.zzyG, zzdyVar.zzyH != null ? new HashSet(zzdyVar.zzyH) : null, zzdyVar.zzyN, zzdyVar.zzyI, zzdyVar.zzyJ, zzdyVar.zzyU), zzdyVar.zzyP != null ? zzdyVar.zzyP.getBundle(mediationBannerAdapter.getClass().getName()) : null);
        } catch (Throwable th) {
            zzpy.zzc("Could not request banner ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zza(zzdy zzdyVar, String str, String str2) throws RemoteException {
        if (!(this.zzKU instanceof MediationRewardedVideoAdAdapter)) {
            String strValueOf = String.valueOf(this.zzKU.getClass().getCanonicalName());
            zzpy.zzbe(strValueOf.length() != 0 ? "MediationAdapter is not a MediationRewardedVideoAdAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationRewardedVideoAdAdapter: "));
            throw new RemoteException();
        }
        zzpy.zzbc("Requesting rewarded video ad from adapter.");
        try {
            MediationRewardedVideoAdAdapter mediationRewardedVideoAdAdapter = (MediationRewardedVideoAdAdapter) this.zzKU;
            mediationRewardedVideoAdAdapter.loadAd(new zzjy(zzdyVar.zzyF == -1 ? null : new Date(zzdyVar.zzyF), zzdyVar.zzyG, zzdyVar.zzyH != null ? new HashSet(zzdyVar.zzyH) : null, zzdyVar.zzyN, zzdyVar.zzyI, zzdyVar.zzyJ, zzdyVar.zzyU), zza(str, zzdyVar.zzyJ, str2), zzdyVar.zzyP != null ? zzdyVar.zzyP.getBundle(mediationRewardedVideoAdAdapter.getClass().getName()) : null);
        } catch (Throwable th) {
            zzpy.zzc("Could not load rewarded video ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zzc(zzdy zzdyVar, String str) throws RemoteException {
        zza(zzdyVar, str, (String) null);
    }

    @Override // com.google.android.gms.internal.zzjt
    public zzjw zzgJ() {
        NativeAdMapper nativeAdMapperZzgN = this.zzKV.zzgN();
        if (nativeAdMapperZzgN instanceof NativeAppInstallAdMapper) {
            return new zzkb((NativeAppInstallAdMapper) nativeAdMapperZzgN);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.zzjt
    public zzjx zzgK() {
        NativeAdMapper nativeAdMapperZzgN = this.zzKV.zzgN();
        if (nativeAdMapperZzgN instanceof NativeContentAdMapper) {
            return new zzkc((NativeContentAdMapper) nativeAdMapperZzgN);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.zzjt
    public Bundle zzgL() {
        if (this.zzKU instanceof zzrc) {
            return ((zzrc) this.zzKU).zzgL();
        }
        String strValueOf = String.valueOf(this.zzKU.getClass().getCanonicalName());
        zzpy.zzbe(strValueOf.length() != 0 ? "MediationAdapter is not a v2 MediationBannerAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a v2 MediationBannerAdapter: "));
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.zzjt
    public Bundle zzgM() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zzj(com.google.android.gms.dynamic.zzd zzdVar) throws RemoteException {
        try {
            ((OnContextChangedListener) this.zzKU).onContextChanged((Context) com.google.android.gms.dynamic.zze.zzE(zzdVar));
        } catch (Throwable th) {
            zzpy.zza("Could not inform adapter of changed context", th);
        }
    }
}
