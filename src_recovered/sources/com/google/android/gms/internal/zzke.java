package com.google.android.gms.internal;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.ads.mediation.MediationAdapter;
import com.google.ads.mediation.MediationBannerAdapter;
import com.google.ads.mediation.MediationInterstitialAdapter;
import com.google.ads.mediation.MediationServerParameters;
import com.google.ads.mediation.NetworkExtras;
import com.google.android.gms.internal.zzjt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public final class zzke<NETWORK_EXTRAS extends NetworkExtras, SERVER_PARAMETERS extends MediationServerParameters> extends zzjt.zza {
    private final MediationAdapter<NETWORK_EXTRAS, SERVER_PARAMETERS> zzLa;
    private final NETWORK_EXTRAS zzLb;

    public zzke(MediationAdapter<NETWORK_EXTRAS, SERVER_PARAMETERS> mediationAdapter, NETWORK_EXTRAS network_extras) {
        this.zzLa = mediationAdapter;
        this.zzLb = network_extras;
    }

    private SERVER_PARAMETERS zzb(String str, int i, String str2) throws RemoteException {
        HashMap map;
        try {
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                map = new HashMap(jSONObject.length());
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.getString(next));
                }
            } else {
                map = new HashMap(0);
            }
            Class<SERVER_PARAMETERS> serverParametersType = this.zzLa.getServerParametersType();
            if (serverParametersType == null) {
                return null;
            }
            SERVER_PARAMETERS server_parametersNewInstance = serverParametersType.newInstance();
            server_parametersNewInstance.load(map);
            return server_parametersNewInstance;
        } catch (Throwable th) {
            zzpy.zzc("Could not get MediationServerParameters.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public void destroy() throws RemoteException {
        try {
            this.zzLa.destroy();
        } catch (Throwable th) {
            zzpy.zzc("Could not destroy adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public Bundle getInterstitialAdapterInfo() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.zzjt
    public com.google.android.gms.dynamic.zzd getView() throws RemoteException {
        if (!(this.zzLa instanceof MediationBannerAdapter)) {
            String strValueOf = String.valueOf(this.zzLa.getClass().getCanonicalName());
            zzpy.zzbe(strValueOf.length() != 0 ? "MediationAdapter is not a MediationBannerAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationBannerAdapter: "));
            throw new RemoteException();
        }
        try {
            return com.google.android.gms.dynamic.zze.zzA(((MediationBannerAdapter) this.zzLa).getBannerView());
        } catch (Throwable th) {
            zzpy.zzc("Could not get banner view from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public boolean isInitialized() {
        return true;
    }

    @Override // com.google.android.gms.internal.zzjt
    public void pause() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.zzjt
    public void resume() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.zzjt
    public void showInterstitial() throws RemoteException {
        if (!(this.zzLa instanceof MediationInterstitialAdapter)) {
            String strValueOf = String.valueOf(this.zzLa.getClass().getCanonicalName());
            zzpy.zzbe(strValueOf.length() != 0 ? "MediationAdapter is not a MediationInterstitialAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationInterstitialAdapter: "));
            throw new RemoteException();
        }
        zzpy.zzbc("Showing interstitial from adapter.");
        try {
            ((MediationInterstitialAdapter) this.zzLa).showInterstitial();
        } catch (Throwable th) {
            zzpy.zzc("Could not show interstitial from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public void showVideo() {
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzdy zzdyVar, String str, zzju zzjuVar) throws RemoteException {
        zza(zzdVar, zzdyVar, str, (String) null, zzjuVar);
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzdy zzdyVar, String str, zzoi zzoiVar, String str2) throws RemoteException {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.zzjt
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzdy zzdyVar, String str, String str2, zzju zzjuVar) throws RemoteException {
        if (!(this.zzLa instanceof MediationInterstitialAdapter)) {
            String strValueOf = String.valueOf(this.zzLa.getClass().getCanonicalName());
            zzpy.zzbe(strValueOf.length() != 0 ? "MediationAdapter is not a MediationInterstitialAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationInterstitialAdapter: "));
            throw new RemoteException();
        }
        zzpy.zzbc("Requesting interstitial ad from adapter.");
        try {
            ((MediationInterstitialAdapter) this.zzLa).requestInterstitialAd(new zzkf(zzjuVar), (Activity) com.google.android.gms.dynamic.zze.zzE(zzdVar), zzb(str, zzdyVar.zzyJ, str2), zzkg.zzs(zzdyVar), this.zzLb);
        } catch (Throwable th) {
            zzpy.zzc("Could not request interstitial ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzdy zzdyVar, String str, String str2, zzju zzjuVar, zzgw zzgwVar, List<String> list) {
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzec zzecVar, zzdy zzdyVar, String str, zzju zzjuVar) throws RemoteException {
        zza(zzdVar, zzecVar, zzdyVar, str, null, zzjuVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.zzjt
    public void zza(com.google.android.gms.dynamic.zzd zzdVar, zzec zzecVar, zzdy zzdyVar, String str, String str2, zzju zzjuVar) throws RemoteException {
        if (!(this.zzLa instanceof MediationBannerAdapter)) {
            String strValueOf = String.valueOf(this.zzLa.getClass().getCanonicalName());
            zzpy.zzbe(strValueOf.length() != 0 ? "MediationAdapter is not a MediationBannerAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationBannerAdapter: "));
            throw new RemoteException();
        }
        zzpy.zzbc("Requesting banner ad from adapter.");
        try {
            ((MediationBannerAdapter) this.zzLa).requestBannerAd(new zzkf(zzjuVar), (Activity) com.google.android.gms.dynamic.zze.zzE(zzdVar), zzb(str, zzdyVar.zzyJ, str2), zzkg.zzc(zzecVar), zzkg.zzs(zzdyVar), this.zzLb);
        } catch (Throwable th) {
            zzpy.zzc("Could not request banner ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zza(zzdy zzdyVar, String str, String str2) {
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zzc(zzdy zzdyVar, String str) {
    }

    @Override // com.google.android.gms.internal.zzjt
    public zzjw zzgJ() {
        return null;
    }

    @Override // com.google.android.gms.internal.zzjt
    public zzjx zzgK() {
        return null;
    }

    @Override // com.google.android.gms.internal.zzjt
    public Bundle zzgL() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.zzjt
    public Bundle zzgM() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.zzjt
    public void zzj(com.google.android.gms.dynamic.zzd zzdVar) throws RemoteException {
    }
}
