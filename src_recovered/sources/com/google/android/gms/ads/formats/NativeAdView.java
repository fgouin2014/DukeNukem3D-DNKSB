package com.google.android.gms.ads.formats;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.dynamic.zzd;
import com.google.android.gms.dynamic.zze;
import com.google.android.gms.internal.zzeh;
import com.google.android.gms.internal.zzhb;
import com.google.android.gms.internal.zzpy;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NativeAdView extends FrameLayout {
    private final FrameLayout zzsc;
    private final zzhb zzsd;

    public NativeAdView(Context context) {
        super(context);
        this.zzsc = zzd(context);
        this.zzsd = zzbw();
    }

    public NativeAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.zzsc = zzd(context);
        this.zzsd = zzbw();
    }

    public NativeAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.zzsc = zzd(context);
        this.zzsd = zzbw();
    }

    @TargetApi(21)
    public NativeAdView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.zzsc = zzd(context);
        this.zzsd = zzbw();
    }

    private zzhb zzbw() {
        zzac.zzb(this.zzsc, "createDelegate must be called after mOverlayFrame has been created");
        return zzeh.zzeP().zza(this.zzsc.getContext(), this, this.zzsc);
    }

    private FrameLayout zzd(Context context) {
        FrameLayout frameLayoutZze = zze(context);
        frameLayoutZze.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayoutZze);
        return frameLayoutZze;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        super.bringChildToFront(this.zzsc);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void bringChildToFront(View view) {
        super.bringChildToFront(view);
        if (this.zzsc != view) {
            super.bringChildToFront(this.zzsc);
        }
    }

    public void destroy() {
        try {
            this.zzsd.destroy();
        } catch (RemoteException e) {
            zzpy.zzb("Unable to destroy native ad view", e);
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
        super.addView(this.zzsc);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.zzsc == view) {
            return;
        }
        super.removeView(view);
    }

    public void setNativeAd(NativeAd nativeAd) {
        try {
            this.zzsd.zze((zzd) nativeAd.zzbv());
        } catch (RemoteException e) {
            zzpy.zzb("Unable to call setNativeAd on delegate", e);
        }
    }

    protected void zza(String str, View view) {
        try {
            this.zzsd.zzc(str, zze.zzA(view));
        } catch (RemoteException e) {
            zzpy.zzb("Unable to call setAssetView on delegate", e);
        }
    }

    FrameLayout zze(Context context) {
        return new FrameLayout(context);
    }

    protected View zzt(String str) {
        try {
            zzd zzdVarZzU = this.zzsd.zzU(str);
            if (zzdVarZzU != null) {
                return (View) zze.zzE(zzdVarZzU);
            }
        } catch (RemoteException e) {
            zzpy.zzb("Unable to call getAssetView on delegate", e);
        }
        return null;
    }
}
