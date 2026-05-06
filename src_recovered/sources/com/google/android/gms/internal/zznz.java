package com.google.android.gms.internal;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.reward.RewardedVideoAd;
import com.google.android.gms.ads.reward.RewardedVideoAdListener;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public class zznz implements RewardedVideoAd {
    private final Context mContext;
    private final zznr zzUK;
    private RewardedVideoAdListener zzcI;
    private final Object zzrN = new Object();

    public zznz(Context context, zznr zznrVar) {
        this.zzUK = zznrVar;
        this.mContext = context;
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAd
    public void destroy() {
        destroy(null);
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAd
    public void destroy(Context context) {
        synchronized (this.zzrN) {
            if (this.zzUK == null) {
                return;
            }
            try {
                this.zzUK.zzh(com.google.android.gms.dynamic.zze.zzA(context));
            } catch (RemoteException e) {
                zzpy.zzc("Could not forward destroy to RewardedVideoAd", e);
            }
        }
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAd
    public RewardedVideoAdListener getRewardedVideoAdListener() {
        RewardedVideoAdListener rewardedVideoAdListener;
        synchronized (this.zzrN) {
            rewardedVideoAdListener = this.zzcI;
        }
        return rewardedVideoAdListener;
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAd
    public String getUserId() {
        zzpy.zzbe("RewardedVideoAd.getUserId() is deprecated. Please do not call this method.");
        return null;
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAd
    public boolean isLoaded() {
        boolean zIsLoaded = false;
        synchronized (this.zzrN) {
            if (this.zzUK != null) {
                try {
                    zIsLoaded = this.zzUK.isLoaded();
                } catch (RemoteException e) {
                    zzpy.zzc("Could not forward isLoaded to RewardedVideoAd", e);
                }
            }
        }
        return zIsLoaded;
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAd
    public void loadAd(String str, AdRequest adRequest) {
        synchronized (this.zzrN) {
            if (this.zzUK == null) {
                return;
            }
            try {
                this.zzUK.zza(zzeb.zzey().zza(this.mContext, adRequest.zzbq(), str));
            } catch (RemoteException e) {
                zzpy.zzc("Could not forward loadAd to RewardedVideoAd", e);
            }
        }
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAd
    public void pause() {
        pause(null);
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAd
    public void pause(Context context) {
        synchronized (this.zzrN) {
            if (this.zzUK == null) {
                return;
            }
            try {
                this.zzUK.zzf(com.google.android.gms.dynamic.zze.zzA(context));
            } catch (RemoteException e) {
                zzpy.zzc("Could not forward pause to RewardedVideoAd", e);
            }
        }
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAd
    public void resume() {
        resume(null);
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAd
    public void resume(Context context) {
        synchronized (this.zzrN) {
            if (this.zzUK == null) {
                return;
            }
            try {
                this.zzUK.zzg(com.google.android.gms.dynamic.zze.zzA(context));
            } catch (RemoteException e) {
                zzpy.zzc("Could not forward resume to RewardedVideoAd", e);
            }
        }
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAd
    public void setRewardedVideoAdListener(RewardedVideoAdListener rewardedVideoAdListener) {
        synchronized (this.zzrN) {
            this.zzcI = rewardedVideoAdListener;
            if (this.zzUK != null) {
                try {
                    this.zzUK.zza(new zznw(rewardedVideoAdListener));
                } catch (RemoteException e) {
                    zzpy.zzc("Could not forward setRewardedVideoAdListener to RewardedVideoAd", e);
                }
            }
        }
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAd
    public void setUserId(String str) {
        zzpy.zzbe("RewardedVideoAd.setUserId() is deprecated. Please do not call this method.");
    }

    @Override // com.google.android.gms.ads.reward.RewardedVideoAd
    public void show() {
        synchronized (this.zzrN) {
            if (this.zzUK == null) {
                return;
            }
            try {
                this.zzUK.show();
            } catch (RemoteException e) {
                zzpy.zzc("Could not forward show to RewardedVideoAd", e);
            }
        }
    }
}
