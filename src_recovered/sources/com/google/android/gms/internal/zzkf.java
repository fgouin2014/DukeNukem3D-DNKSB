package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.ads.AdRequest;
import com.google.ads.mediation.MediationBannerAdapter;
import com.google.ads.mediation.MediationBannerListener;
import com.google.ads.mediation.MediationInterstitialAdapter;
import com.google.ads.mediation.MediationInterstitialListener;
import com.google.ads.mediation.MediationServerParameters;
import com.google.ads.mediation.NetworkExtras;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public final class zzkf<NETWORK_EXTRAS extends NetworkExtras, SERVER_PARAMETERS extends MediationServerParameters> implements MediationBannerListener, MediationInterstitialListener {
    private final zzju zzKW;

    public zzkf(zzju zzjuVar) {
        this.zzKW = zzjuVar;
    }

    @Override // com.google.ads.mediation.MediationBannerListener
    public void onClick(MediationBannerAdapter<?, ?> mediationBannerAdapter) {
        zzpy.zzbc("Adapter called onClick.");
        if (!zzeh.zzeO().zzkJ()) {
            zzpy.zzbe("onClick must be called on the main UI thread.");
            zzpx.zzXU.post(new Runnable() { // from class: com.google.android.gms.internal.zzkf.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzkf.this.zzKW.onAdClicked();
                    } catch (RemoteException e) {
                        zzpy.zzc("Could not call onAdClicked.", e);
                    }
                }
            });
        } else {
            try {
                this.zzKW.onAdClicked();
            } catch (RemoteException e) {
                zzpy.zzc("Could not call onAdClicked.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationBannerListener
    public void onDismissScreen(MediationBannerAdapter<?, ?> mediationBannerAdapter) {
        zzpy.zzbc("Adapter called onDismissScreen.");
        if (!zzeh.zzeO().zzkJ()) {
            zzpy.zzbe("onDismissScreen must be called on the main UI thread.");
            zzpx.zzXU.post(new Runnable() { // from class: com.google.android.gms.internal.zzkf.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzkf.this.zzKW.onAdClosed();
                    } catch (RemoteException e) {
                        zzpy.zzc("Could not call onAdClosed.", e);
                    }
                }
            });
        } else {
            try {
                this.zzKW.onAdClosed();
            } catch (RemoteException e) {
                zzpy.zzc("Could not call onAdClosed.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationInterstitialListener
    public void onDismissScreen(MediationInterstitialAdapter<?, ?> mediationInterstitialAdapter) {
        zzpy.zzbc("Adapter called onDismissScreen.");
        if (!zzeh.zzeO().zzkJ()) {
            zzpy.zzbe("onDismissScreen must be called on the main UI thread.");
            zzpx.zzXU.post(new Runnable() { // from class: com.google.android.gms.internal.zzkf.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzkf.this.zzKW.onAdClosed();
                    } catch (RemoteException e) {
                        zzpy.zzc("Could not call onAdClosed.", e);
                    }
                }
            });
        } else {
            try {
                this.zzKW.onAdClosed();
            } catch (RemoteException e) {
                zzpy.zzc("Could not call onAdClosed.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationBannerListener
    public void onFailedToReceiveAd(MediationBannerAdapter<?, ?> mediationBannerAdapter, final AdRequest.ErrorCode errorCode) {
        String strValueOf = String.valueOf(errorCode);
        zzpy.zzbc(new StringBuilder(String.valueOf(strValueOf).length() + 47).append("Adapter called onFailedToReceiveAd with error. ").append(strValueOf).toString());
        if (!zzeh.zzeO().zzkJ()) {
            zzpy.zzbe("onFailedToReceiveAd must be called on the main UI thread.");
            zzpx.zzXU.post(new Runnable() { // from class: com.google.android.gms.internal.zzkf.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzkf.this.zzKW.onAdFailedToLoad(zzkg.zza(errorCode));
                    } catch (RemoteException e) {
                        zzpy.zzc("Could not call onAdFailedToLoad.", e);
                    }
                }
            });
        } else {
            try {
                this.zzKW.onAdFailedToLoad(zzkg.zza(errorCode));
            } catch (RemoteException e) {
                zzpy.zzc("Could not call onAdFailedToLoad.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationInterstitialListener
    public void onFailedToReceiveAd(MediationInterstitialAdapter<?, ?> mediationInterstitialAdapter, final AdRequest.ErrorCode errorCode) {
        String strValueOf = String.valueOf(errorCode);
        zzpy.zzbc(new StringBuilder(String.valueOf(strValueOf).length() + 47).append("Adapter called onFailedToReceiveAd with error ").append(strValueOf).append(".").toString());
        if (!zzeh.zzeO().zzkJ()) {
            zzpy.zzbe("onFailedToReceiveAd must be called on the main UI thread.");
            zzpx.zzXU.post(new Runnable() { // from class: com.google.android.gms.internal.zzkf.10
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzkf.this.zzKW.onAdFailedToLoad(zzkg.zza(errorCode));
                    } catch (RemoteException e) {
                        zzpy.zzc("Could not call onAdFailedToLoad.", e);
                    }
                }
            });
        } else {
            try {
                this.zzKW.onAdFailedToLoad(zzkg.zza(errorCode));
            } catch (RemoteException e) {
                zzpy.zzc("Could not call onAdFailedToLoad.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationBannerListener
    public void onLeaveApplication(MediationBannerAdapter<?, ?> mediationBannerAdapter) {
        zzpy.zzbc("Adapter called onLeaveApplication.");
        if (!zzeh.zzeO().zzkJ()) {
            zzpy.zzbe("onLeaveApplication must be called on the main UI thread.");
            zzpx.zzXU.post(new Runnable() { // from class: com.google.android.gms.internal.zzkf.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzkf.this.zzKW.onAdLeftApplication();
                    } catch (RemoteException e) {
                        zzpy.zzc("Could not call onAdLeftApplication.", e);
                    }
                }
            });
        } else {
            try {
                this.zzKW.onAdLeftApplication();
            } catch (RemoteException e) {
                zzpy.zzc("Could not call onAdLeftApplication.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationInterstitialListener
    public void onLeaveApplication(MediationInterstitialAdapter<?, ?> mediationInterstitialAdapter) {
        zzpy.zzbc("Adapter called onLeaveApplication.");
        if (!zzeh.zzeO().zzkJ()) {
            zzpy.zzbe("onLeaveApplication must be called on the main UI thread.");
            zzpx.zzXU.post(new Runnable() { // from class: com.google.android.gms.internal.zzkf.11
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzkf.this.zzKW.onAdLeftApplication();
                    } catch (RemoteException e) {
                        zzpy.zzc("Could not call onAdLeftApplication.", e);
                    }
                }
            });
        } else {
            try {
                this.zzKW.onAdLeftApplication();
            } catch (RemoteException e) {
                zzpy.zzc("Could not call onAdLeftApplication.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationBannerListener
    public void onPresentScreen(MediationBannerAdapter<?, ?> mediationBannerAdapter) {
        zzpy.zzbc("Adapter called onPresentScreen.");
        if (!zzeh.zzeO().zzkJ()) {
            zzpy.zzbe("onPresentScreen must be called on the main UI thread.");
            zzpx.zzXU.post(new Runnable() { // from class: com.google.android.gms.internal.zzkf.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzkf.this.zzKW.onAdOpened();
                    } catch (RemoteException e) {
                        zzpy.zzc("Could not call onAdOpened.", e);
                    }
                }
            });
        } else {
            try {
                this.zzKW.onAdOpened();
            } catch (RemoteException e) {
                zzpy.zzc("Could not call onAdOpened.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationInterstitialListener
    public void onPresentScreen(MediationInterstitialAdapter<?, ?> mediationInterstitialAdapter) {
        zzpy.zzbc("Adapter called onPresentScreen.");
        if (!zzeh.zzeO().zzkJ()) {
            zzpy.zzbe("onPresentScreen must be called on the main UI thread.");
            zzpx.zzXU.post(new Runnable() { // from class: com.google.android.gms.internal.zzkf.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzkf.this.zzKW.onAdOpened();
                    } catch (RemoteException e) {
                        zzpy.zzc("Could not call onAdOpened.", e);
                    }
                }
            });
        } else {
            try {
                this.zzKW.onAdOpened();
            } catch (RemoteException e) {
                zzpy.zzc("Could not call onAdOpened.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationBannerListener
    public void onReceivedAd(MediationBannerAdapter<?, ?> mediationBannerAdapter) {
        zzpy.zzbc("Adapter called onReceivedAd.");
        if (!zzeh.zzeO().zzkJ()) {
            zzpy.zzbe("onReceivedAd must be called on the main UI thread.");
            zzpx.zzXU.post(new Runnable() { // from class: com.google.android.gms.internal.zzkf.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzkf.this.zzKW.onAdLoaded();
                    } catch (RemoteException e) {
                        zzpy.zzc("Could not call onAdLoaded.", e);
                    }
                }
            });
        } else {
            try {
                this.zzKW.onAdLoaded();
            } catch (RemoteException e) {
                zzpy.zzc("Could not call onAdLoaded.", e);
            }
        }
    }

    @Override // com.google.ads.mediation.MediationInterstitialListener
    public void onReceivedAd(MediationInterstitialAdapter<?, ?> mediationInterstitialAdapter) {
        zzpy.zzbc("Adapter called onReceivedAd.");
        if (!zzeh.zzeO().zzkJ()) {
            zzpy.zzbe("onReceivedAd must be called on the main UI thread.");
            zzpx.zzXU.post(new Runnable() { // from class: com.google.android.gms.internal.zzkf.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzkf.this.zzKW.onAdLoaded();
                    } catch (RemoteException e) {
                        zzpy.zzc("Could not call onAdLoaded.", e);
                    }
                }
            });
        } else {
            try {
                this.zzKW.onAdLoaded();
            } catch (RemoteException e) {
                zzpy.zzc("Could not call onAdLoaded.", e);
            }
        }
    }
}
